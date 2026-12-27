package bt.contents;

import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.Angles;
import arc.math.Interp;
import arc.math.geom.Vec2;
import mindustry.entities.Effect;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;

public class Effects {
    private static final Vec2 tmp = new Vec2();
    public static Effect ege = new Effect(30, ec ->{
        Draw.color(1, 0, 1, 1);
        Draw.z(Layer.effect);
        Fill.circle(ec.x, ec.y, 2 * (1 - ec.fin()));
        ec.x += Angles.trnsx(ec.rotation, 15 * (1 - ec.fin()));
        ec.y += Angles.trnsy(ec.rotation, 15 * (1 - ec.fin()));
    }),
    hiersumere2p = new Effect(10, ec ->{
        Draw.color(Pal.techBlue);
        Fill.arc(ec.x, ec.y, 16 * (1 - ec.fin()), ec.fin(), 360 * (1 - ec.fin()));
    }),
    hiersumere2l = new Effect(30, ec ->{
        Draw.color(Pal.techBlue);
        Fill.rect(ec.x, ec.y, 24 * (1 - ec.fin()), 8 * (1 - ec.fin()), ec.rotation);
        Fill.rect(ec.x, ec.y, 24 * (1 - ec.fin()), 8 * (1 - ec.fin()), ec.rotation + 90);
    }),
    sweordLine = new Effect(30, ec ->{
        Draw.color(ec.color);
        Draw.alpha(ec.color.a);
        Fill.rect(ec.x, ec.y, 12, 3 * (1 - ec.fin()) * Draw.getColorAlpha(), ec.rotation);
        Draw.alpha(1);
    }),
    sweordEffect = new Effect(30, ec ->{
        Draw.color(Pal.surge);
        tmp.trns(ec.rotation, 10);
        Fill.circle(ec.x + Interp.circleIn.apply(0, tmp.x, ec.fin()), ec.y + Interp.circleIn.apply(0, tmp.y, ec.fin()), 3 * (1 - ec.fin()));
    })
    ;
}
