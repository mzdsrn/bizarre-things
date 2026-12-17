package bt.types;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.Mathf;
import arc.math.geom.Vec2;
import mindustry.Vars;
import mindustry.entities.Effect;
import mindustry.entities.Units;
import mindustry.entities.bullet.BulletType;
import mindustry.gen.Groups;
import mindustry.graphics.Layer;
import mindustry.type.StatusEffect;
import mindustry.world.blocks.defense.turrets.Turret;
import mindustry.world.meta.Stat;

public class Ege extends Turret {
    public float maxDist = 40 * Vars.tilesize;
    public float maxAngle = 50;
    public float damage = 30, buildingDamageMultiplier = 1;
    public float force = 45;
    public Color mainColor = new Color(1, 0, 1, 1);
    public StatusEffect hitStatus;
    public Effect hitEffect, wandrungeEffect;
    public boolean fah;

    private static final Vec2 tmp = new Vec2();
    private static final BulletType bullet = new BulletType(){{
        speed = 0;
    }};
    private static final Color color = new Color();

    public Ege(String name) {
        super(name);
        shootCone = maxAngle;
        range = maxDist;
    }

    @Override
    public void setStats() {
        super.setStats();
        stats.add(Stat.damage, damage);
    }

    public class EgeBuild extends TurretBuild {
        @Override
        protected void updateShooting() {
            if(charging() || !(shootWarmup >= minWarmup)) {
                return;
            }

            float rotation = this.rotation;

            float x = this.x + Angles.trnsx(rotation - 90, shootX, shootY);
            float y = this.y + Angles.trnsx(rotation - 90, shootX, shootY);

            float halfAngle = maxAngle / 2f;

            float apply = Interp.circleIn.apply(0, halfAngle, warmup());

            Units.nearby(x - maxDist, y - maxDist, maxDist * 2, maxDist * 2, e -> {
                if (!fah && e.team == team) {
                    return;
                }

                if (!e.within(x, y, maxDist + e.hitSize/2f)) {
                    return;
                }

                float diff = Math.abs(Angles.angleDist(rotation, angleTo(e)));

                if (diff > apply) {
                    return;
                }

                e.damageContinuous(damage);

                tmp.set(e.x - x, e.y - y);
                if (tmp.len2() > 0.0001f) {
                    tmp.nor().scl(force);
                    e.impulseNet(tmp);
                }

                if(hitStatus != null){
                    e.apply(hitStatus, 60);
                }
                if(hitEffect != null){
                    hitEffect.at(e.x, e.y, Mathf.random(0f, 360f));
                }
            });

            Groups.bullet.each(e -> {
                if (!fah && e.team == team) {
                    return;
                }

                if (!e.within(x, y, maxDist + e.hitSize/2f)) {
                    return;
                }

                float diff = Math.abs(Angles.angleDist(rotation, angleTo(e)));

                if (diff > apply) {
                    return;
                }

                tmp.set(e.x - x, e.y - y);
                if (tmp.len2() > 0.0001f) {
                    tmp.nor().scl(force * 0.1f);
                    e.vel().add(tmp);
                }
            });

            Vars.indexer.allBuildings(x, y, maxDist * 2, e -> {
                if (e == this || (!fah && e.team == team)) {
                    return;
                }

                if (e.dst(this) > maxDist) {
                    return;
                }

                float diff = Math.abs(Angles.angleDist(rotation, angleTo(e)));

                if (diff > apply) {
                    return;
                }

                e.damageContinuous(damage * buildingDamageMultiplier);
            });
            if(wandrungeEffect != null){
                wandrungeEffect.at(x, y, Mathf.random(0f, 360f));
            }
        }

        @Override
        public void draw() {
            super.draw();
            float rotation = this.rotation;
            float x = this.x + Angles.trnsx(rotation - 90, shootX, shootY);
            float y = this.y + Angles.trnsy(rotation - 90, shootX, shootY);
            if(warmup() > 0.0001f) {
                float halfAngle = maxAngle / 2f;
                color.set(1, 1, 1, 1).lerp(mainColor, warmup());
                Draw.color(color);
                Draw.z(Layer.effect);
                Lines.stroke(Interp.circleIn.apply(0, 1.25f, warmup()));
                float spread = Interp.circleIn.apply(0, halfAngle, warmup());
                Lines.lineAngle(x, y, rotation - spread, maxDist);
                Lines.lineAngle(x, y, rotation + spread, maxDist);
                Draw.color(color.a(Math.min(1, 1 - warmup() + 0.5f)));
                Fill.arc(x, y, maxDist, spread * 2 / 360, rotation - spread);
            }
        }

        @Override
        public boolean hasAmmo() {
            return canConsume();
        }

        @Override
        public float range() {
            return maxDist;
        }

        @Override
        public BulletType peekAmmo() {
            return bullet;
        }
    }
}
