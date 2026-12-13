package bt.contents;

import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.math.Mathf;
import mindustry.entities.Effect;
import mindustry.graphics.Layer;

public class Fx {
    public static Effect ege = new Effect(10, ec ->{
        Draw.color(1, 0, 1, 1);
        Draw.z(Layer.effect);
        Fill.circle(ec.x, ec.y, 2 * (1 - ec.fin()));
        ec.x += Mathf.cosDeg(ec.rotation) * 10 * (1 - ec.fin());
        ec.y += Mathf.sinDeg(ec.rotation) * 10 * (1 - ec.fin());
    });
}
