package bt.contents;

import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.graphics.g2d.Lines;
import arc.math.Mathf;
import arc.math.Rand;
import arc.util.Time;
import mindustry.Vars;
import mindustry.entities.Units;
import mindustry.entities.units.StatusEntry;
import mindustry.gen.Unit;
import mindustry.type.StatusEffect;

public class Statuses {
    public static StatusEffect seoFyrhto, nith;
    public static void load(){
        seoFyrhto = new StatusEffect("seo-fyrhto"){{
            damage = 5;
            damageMultiplier = 0.5f;
            speedMultiplier = 0.5f;
            buildSpeedMultiplier = 0.8f;
            reloadMultiplier = 0.6f;
            alwaysUnlocked = true;
        }};
        nith = new StatusEffect("nith"){
            {
                damage = 15;
                damageMultiplier = 1.2f;
                alwaysUnlocked = true;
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
                Draw.color(0, 0, 0, 1);
                Lines.stroke(Mathf.sinDeg(Time.time));
                Lines.rect(unit.x, unit.y, width - Lines.getStroke() / 2, height - Lines.getStroke() / 2);
                rand.setSeed(unit.id);
                float random = rand.random(unit.hitSize - 3, unit.hitSize + 8);
                float random2 = rand.random(-unit.hitSize - 8, unit.hitSize + 8);
                Fill.rect(unit.x + random2, unit.y + random2, random, random);
            }
        };
    }
}
