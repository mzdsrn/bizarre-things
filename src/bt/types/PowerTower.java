package bt.types;

import arc.Core;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import mindustry.Vars;
import mindustry.entities.Units;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.world.blocks.power.PowerBlock;
import mindustry.world.consumers.ConsumePower;
import mindustry.world.meta.Stat;

public class PowerTower extends PowerBlock {
    public float consumesPowerAmount, range, laserStroke, damage;
    public TextureRegion laserLine, laserStart, laserEnd;
    public PowerTower(String name) {
        super(name);
        consumesPower = true;
    }

    @Override
    public ConsumePower consumePower(float powerPerTick) {
        ConsumePower consumePower = super.consumePower(powerPerTick);
        consumesPowerAmount = consumePower.usage;
        return consumePower;
    }

    @Override
    public void load() {
        super.load();
        laserLine = Core.atlas.find(name + "-laser", "point-laser");
        laserStart = Core.atlas.find(name + "-laser-start", "point-laser-center");
        laserEnd = Core.atlas.find(name + "-laser-end", "point-laser-center");
    }

    @Override
    public void setStats() {
        super.setStats();
        stats.add(Stat.range, range);
        stats.add(Stat.damage, damage);
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid) {
        super.drawPlace(x, y, rotation, valid);
        Drawf.dashCircle(x * Vars.tilesize, y * Vars.tilesize, range, Pal.placing);
    }

    public class PowerTowerBuild extends Building {
        @Override
        public void updateTile() {
            super.updateTile();
            if(power.status > consumesPowerAmount && enabled){
                Vars.indexer.allBuildings(x, y, range, b ->{
                    if(b.team == team && b.block instanceof PowerTower){
                        Units.nearbyEnemies(team,
                            Math.min(x, b.x) - 3,
                            Math.min(y, b.y) - 3,
                            Math.abs(x - b.x) + 6,
                            Math.abs(y - b.y) + 6,
                            e ->{
                                if(dist(e.x, e.y, x, y, b.x, b.y) <= e.hitSize + laserStroke){
                                    e.damageContinuous(damage);
                                }
                            }
                        );
                        float d = b.dst(this);
                        Vars.indexer.allBuildings(x, y, d, e ->{
                            if(b.team == team) return;
                            if(dist(e.x, e.y, x, y, b.x, b.y) <= e.block.size * Vars.tilesize + laserStroke){
                                e.damageContinuous(damage);
                            }
                        });
                        ((PowerTowerBuild) b).beConnected(this);
                        connect((PowerTowerBuild) b);
                    }
                });
            }
        }

        @Override
        public void draw() {
            super.draw();
            if(power.status > consumesPowerAmount && enabled){
                Draw.z(Layer.effect);
                Vars.indexer.allBuildings(x, y, range, b ->{
                    if(b.team == team && b.block == PowerTower.this){
                        Drawf.laser(laserLine, laserStart, laserEnd, x, y, b.x, b.y);
                    }
                });
            }
        }

        public void beConnected(PowerTowerBuild build){
        }
        public void connect(PowerTowerBuild build){
        }
    }

    private static float dist(float px, float py, float ax, float ay, float bx, float by){
        float abx = bx - ax;
        float aby = by - ay;
        float apx = px - ax;
        float apy = py - ay;
        float d = abx * abx + aby * aby;
        if(d == 0){
            return (float) Math.hypot(px - ax, py - ay);
        }
        float t = Mathf.clamp((apx * abx + apy * aby) / d, 0, 1);
        float cx = ax + t * abx;
        float cy = ay + t * aby;
        return (float) Math.hypot(px - cx, py - cy);
    }
}
