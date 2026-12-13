package bt.contents;

import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.Angles;
import arc.math.Mathf;
import mindustry.entities.Effect;
import mindustry.graphics.Layer;

public class Fx {
    public static Effect ege = new Effect(30, ec ->{
        Draw.color(1, 0, 1, 1);
        Draw.z(Layer.effect);
        Fill.circle(ec.x, ec.y, 2 * (1 - ec.fin()));
        ec.x += Angles.trnsx(ec.rotation, 15 * (1 - ec.fin()));
        ec.y += Angles.trnsy(ec.rotation, 15 * (1 - ec.fin()));
    });
}
