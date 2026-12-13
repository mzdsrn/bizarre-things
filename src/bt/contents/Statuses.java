package bt.contents;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Mathf;
import arc.math.Rand;
import arc.math.geom.Vec2;
import arc.util.Time;
import mindustry.Vars;
import mindustry.entities.Units;
import mindustry.entities.units.StatusEntry;
import mindustry.gen.Groups;
import mindustry.gen.Unit;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.StatusEffect;

public class Statuses {
    public static StatusEffect seoFyrhto, nith, feorr, switheFeorr;
    public static void load(){
        seoFyrhto = new StatusEffect("seo-fyrhto"){{
            damageMultiplier = 0.5f;
            speedMultiplier = 0.5f;
            buildSpeedMultiplier = 0.8f;
            reloadMultiplier = 0.6f;
            color = Color.valueOf("#665c9f");
        }};
        nith = new StatusEffect("nith"){
            {
                damage = 10.5f;
                damageMultiplier = 1.2f;
                color = new Color(0, 0, 0);
            }
            private final float width = 20 * Vars.tilesize;
            private final float height = 20 * Vars.tilesize;
            private final Rand rand = new Rand();
            @Override
            public void update(Unit unit, StatusEntry entry) {
                super.update(unit, entry);
                Units.nearby(unit.x, unit.y, width, height, e ->{
                    if(e == unit) return;
                    e.damageContinuous(damage);
                    e.apply(this, 1200);
                });
            }

            @Override
            public void draw(Unit unit) {
                super.draw(unit);
                Draw.z(Layer.effect);
                Draw.color(0, 0, 0, 1);
                Lines.stroke(Mathf.sinDeg(Time.time));
                Lines.rect(unit.x - width / 2, unit.y - width / 2, width - Lines.getStroke() / 2, height - Lines.getStroke() / 2);
                float random = rand.random(unit.hitSize - 3, unit.hitSize + 8);
                float random2 = rand.random(-unit.hitSize - 8, unit.hitSize + 8);
                Fill.rect(unit.x + random2, unit.y + random2, random, random);
                Units.nearby(unit.x, unit.y, width, height, e ->{
                    if(e == unit) return;
                    Lines.stroke(2);
                    Lines.line(unit.x, unit.y, e.x, e.y);
                });
            }
        };
        feorr = new StatusEffect("feorr"){
            {
                color = Pal.power;
            }
            private final float range = Vars.tilesize * 1.75f;
            private final float force = 2.5f;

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
                color = new Color(Pal.power).mul(1.25f);
            }
            private final float range = Vars.tilesize * 5;
            private final float force = 15;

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
