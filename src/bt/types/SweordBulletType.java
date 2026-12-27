package bt.types;

import arc.graphics.Color;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.geom.Vec2;
import mindustry.Vars;
import mindustry.content.Fx;
import mindustry.entities.Effect;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.gen.Bullet;

public class SweordBulletType extends BasicBulletType {
    public float homingTime = 10;
    public float stopingTime = 3;
    public float rushSpeed = 1;
    public float rotateSpeed = 10;
    public int lineAmount = 30;
    public Effect lineEffect = Fx.none;
    public float lineEffectSpace = 10;
    public float lineEffectStartingSpace = 6;
    public Color lineColor = Color.white;
    public float backRange = Vars.tilesize * 20;
    private static final Vec2 tmp = new Vec2();
    private static final Color tmpColor = new Color();
    public SweordBulletType(String name) {
        super(1, 1, name);
    }
    @Override
    public void update(Bullet b) {
        super.update(b);
        if (b.time > stopingTime) {
            float rotation = b.rotation();
            float target = b.angleTo(b.aimX, b.aimY);
            float homingTime = this.homingTime + stopingTime;
            if (b.time < homingTime && !Angles.within(rotation, target, 1)) {
                b.rotation(Angles.moveToward(rotation, target, rotateSpeed));
                b.vel.setZero();
            } else if(b.time > homingTime + stopingTime) {
                b.vel.add(tmp.set(1, 0).rotate(b.rotation()).setLength(rushSpeed));
                b.rotation(b.vel.angle());
            } else if(b.time > homingTime) {
                drawLine(b);
            }
        }
        if (b.time > homingTime + stopingTime && !b.within(b.aimX, b.aimY, backRange)) {
            float rotation = b.rotation();
            float target = b.angleTo(b.aimX, b.aimY);
            if (!Angles.within(rotation, target, 1)) {
                b.vel.setZero();
            } else {
                drawLine(b);
            }
            b.rotation(Angles.moveToward(rotation, target, rotateSpeed));
        }
    }

    public void drawLine(Bullet b) {
        tmp.trns(b.rotation(), 1);
        float length = lineAmount * lineEffectSpace + lineEffectStartingSpace;
        for (float i = lineEffectStartingSpace; i <= length; i += lineEffectSpace) {
            lineEffect.at(b.x + tmp.x * i, b.y + tmp.y * i, b.rotation(), tmpColor.set(lineColor).a(Interp.circle.apply(1 - (i / length))));
        }
    }
}
