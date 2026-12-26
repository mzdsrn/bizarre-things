package bt.types;

import mindustry.Vars;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.bullet.BulletType;
import mindustry.gen.Bullet;

public class Hiersumere2BulletType extends BasicBulletType implements HiersumereBulletType {
    public BulletType bulletType;
    @Override
    public void hiersumian(Bullet b, Ricsere.RicsereBuild rb) {
        if (rb.isShooting) {
            if(b.within(rb, Vars.tilesize * 12)) {
                hit(b, rb.targetPos.x, rb.targetPos.y);
            }
        }
        b.vel().rotateTo(b.angleTo(rb), b.vel.len());
        if (b.vel().len() <= 0.2f) {
            b.vel().setLength(6);
        }
        b.time(0);
    }

    @Override
    public void hit(Bullet b, float x, float y) {
        super.hit(b, x, y);
        bulletType.create(b, b.x, b.y, b.angleTo(x, y));
        b.remove();
    }

    @Override
    public boolean acceptRicsunge(Bullet b, Ricsere.RicsereBuild rb) {
        return true;
    }
}
