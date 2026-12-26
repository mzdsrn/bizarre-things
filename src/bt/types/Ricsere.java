package bt.types;

import arc.struct.Seq;
import mindustry.content.Bullets;
import mindustry.entities.bullet.BulletType;
import mindustry.gen.Bullet;
import mindustry.gen.Groups;
import mindustry.world.blocks.defense.turrets.Turret;

public class Ricsere extends Turret {
    public Ricsere(String name) {
        super(name);
        shootCone = 360;
    }

    public void ricsian(RicsereBuild rb, Bullet b) {}

    public class RicsereBuild extends TurretBuild {
        public Seq<Bullet> bullets;

        @Override
        protected void updateShooting() {
            if(reloadCounter >= reload && !charging() && shootWarmup >= minWarmup){
                reloadCounter %= reload;
            }
        }

        @Override
        public void updateTile() {
            super.updateTile();
            if (bullets == null) {
                bullets = new Seq<>();
            }
            bullets.clear();
            if (enabled && canConsume()) {
                Groups.bullet.each(b -> b.team == this.team && b.within(this, range()), b ->{
                    if (b.type instanceof HiersumereBulletType hb && hb.acceptRicsunge(b, this)) {
                        hb.hiersumian(b, this);
                        ricsian(this, b);
                        bullets.add(b);
                    }
                });
            }
        }

        public BulletType peekAmmo() {
            return Bullets.placeholder;
        }

        @Override
        public boolean hasAmmo() {
            return canConsume();
        }
    }
}
