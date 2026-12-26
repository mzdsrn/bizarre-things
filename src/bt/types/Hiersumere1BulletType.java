package bt.types;

import arc.math.geom.Vec2;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.gen.Bullet;

public class Hiersumere1BulletType extends BasicBulletType implements HiersumereBulletType {
    private static final Vec2 tmp = new Vec2();
    public float speed = 0.5f;
    @Override
    public void hiersumian(Bullet b, Ricsere.RicsereBuild rb) {
        if (!rb.isShooting) {
            b.vel.add(tmp.set(rb).sub(b).nor().scl(speed));
        } else {
            b.vel.add(tmp.set(rb.targetPos).sub(b).nor().scl(speed));
        }
        b.time(0);
    }

    @Override
    public boolean acceptRicsunge(Bullet b, Ricsere.RicsereBuild rb) {
        return true;
    }
}
