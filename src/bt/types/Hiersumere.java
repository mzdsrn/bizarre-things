package bt.types;

import arc.struct.ObjectMap;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.entities.bullet.BulletType;
import mindustry.gen.Building;
import mindustry.graphics.Pal;
import mindustry.ui.Bar;
import mindustry.world.Block;
import mindustry.world.meta.Stat;
import mindustry.world.meta.StatValues;

public class Hiersumere extends Block {
    public float spawnTime;
    public HiersumereBulletType bulletType;

    public Hiersumere(String name) {
        super(name);
        update = true;
    }

    @Override
    public void setStats() {
        super.setStats();
        stats.add(Stat.productionTime, spawnTime);
        stats.add(Stat.ammo, StatValues.ammo(ObjectMap.of(this, bulletType)));
    }

    @Override
    public void setBars() {
        super.setBars();
        addBar("progress", (HiersumereBuild hb) -> new Bar("bar.progress", Pal.placing, hb::fraction));
    }

    public void draw(HiersumereBuild build) {

    }
    public void spawn(HiersumereBuild build) {

    }

    public class HiersumereBuild extends Building {
        public float progress;

        public float fraction() {
            return progress / spawnTime;
        }

        public BulletType bulletType() {
            if (bulletType instanceof BulletType b) {
                return b;
            }
            return null;
        }

        @Override
        public void updateTile() {
            super.updateTile();
            if (enabled && efficiency > 0 && canConsume()) {
                progress += edelta();

                BulletType b = bulletType();

                if (progress >= spawnTime && b != null) {
                    progress = 0;

                    b.create(this, team, x, y, 0);

                    spawn(this);
                }
            }
        }

        @Override
        public void draw() {
            super.draw();
            Hiersumere.this.draw(this);
        }

        @Override
        public byte version() {
            return 0;
        }

        @Override
        public void write(Writes write) {
            super.write(write);
            write.f(progress);
        }

        @Override
        public void read(Reads read, byte revision) {
            super.read(read, revision);
            progress = read.f();
        }
    }
}
