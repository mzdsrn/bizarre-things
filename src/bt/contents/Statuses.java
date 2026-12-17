package bt.contents;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.math.geom.Vec2;
import mindustry.Vars;
import mindustry.entities.units.StatusEntry;
import mindustry.gen.Groups;
import mindustry.gen.Unit;
import mindustry.graphics.Pal;
import mindustry.type.StatusEffect;

public class Statuses {
    public static StatusEffect seoFyrhto, feorr, switheFeorr;
    public static void load(){
        seoFyrhto = new StatusEffect("seo-fyrhto"){{
            damageMultiplier = 0.5f;
            speedMultiplier = 0.5f;
            buildSpeedMultiplier = 0.8f;
            reloadMultiplier = 0.6f;
            color = Color.valueOf("#665c9f");
        }};
        feorr = new StatusEffect("feorr"){
            {
                color = Pal.power;
            }
            private final float range = Vars.tilesize * 1.75f;
            private final float force = 0.55f;

            private final Vec2 tmp = new Vec2();

            @Override
            public void update(Unit unit, StatusEntry entry) {
                super.update(unit, entry);
                Groups.bullet.each(b ->{
                    if (b.dst(unit) < range + unit.hitSize && b.team != unit.team) {
                        b.vel().add(tmp.set(b.x - unit.x, b.y - unit.y).nor().scl(force));
                    }
                });
            }

            @Override
            public void draw(Unit unit) {
                super.draw(unit);
                Draw.color(color);
                Lines.stroke(1);
                Lines.circle(unit.x, unit.y, range + unit.hitSize);
            }
        };
        switheFeorr = new StatusEffect("swithe-feorr"){
            {
                color = Color.valueOf("#ffd881");
            }
            private final float range = Vars.tilesize * 5;
            private final float force = 2;

            private final Vec2 tmp = new Vec2();

            @Override
            public void update(Unit unit, StatusEntry entry) {
                super.update(unit, entry);
                Groups.bullet.each(b ->{
                    if (b.dst(unit) < range + unit.hitSize && b.team != unit.team) {
                        b.vel().add(tmp.set(b.x - unit.x, b.y - unit.y).nor().scl(force));
                    }
                });
            }

            @Override
            public void draw(Unit unit) {
                super.draw(unit);
                Draw.color(color);
                Lines.stroke(1);
                Lines.circle(unit.x, unit.y, range + unit.hitSize);
            }
        };
    }
}
