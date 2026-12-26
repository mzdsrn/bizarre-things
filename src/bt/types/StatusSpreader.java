package bt.types;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import arc.util.Time;
import arc.util.io.Reads;
import arc.util.io.Writes;
import mindustry.Vars;
import mindustry.content.StatusEffects;
import mindustry.ctype.ContentType;
import mindustry.entities.Units;
import mindustry.gen.Building;
import mindustry.graphics.Drawf;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.StatusEffect;
import mindustry.world.Block;
import mindustry.world.blocks.ItemSelection;
import mindustry.world.meta.Stat;

public class StatusSpreader extends Block {
    public float range;
    public TextureRegion effect;
    public boolean friendly;
    public StatusSpreader(String name) {
        super(name);
        update = true;
        solid = true;
        sync = true;
        configurable = true;
        config(StatusEffect.class, (StatusSpreaderBuild b, StatusEffect s) ->{
            if(!configurable) return;
            b.statusEffect = s;
        });
    }

    @Override
    public void load() {
        super.load();
        effect = Core.atlas.find(name + "-effect");
    }

    @Override
    public void drawPlace(int x, int y, int rotation, boolean valid) {
        super.drawPlace(x, y, rotation, valid);
        Drawf.dashCircle(x * Vars.tilesize, y * Vars.tilesize, range, Pal.placing);
    }

    @Override
    public void setStats() {
        super.setStats();
        stats.add(Stat.range, range);
    }

    public class StatusSpreaderBuild extends Building {
        public StatusEffect statusEffect;

        @Override
        public void buildConfiguration(Table table) {
            ItemSelection.buildTable(
                table,
                Vars.content.statusEffects(),
                () -> statusEffect,
                this::configure
            );
        }

        @Override
        public Object config() {
            return statusEffect;
        }

        @Override
        public void update() {
            super.update();
            if(statusEffect == null || statusEffect.name.equals("none")) return;
            Units.nearby(x - range, y - range, range * 2, range * 2, u ->{
                if(!u.within(x, y, range + u.hitSize/2f) || (friendly && u.team == team)) return;
                u.apply(statusEffect, 60);
            });
        }

        @Override
        public void draw() {
            super.draw();
            if(statusEffect != null && !statusEffect.name.equals("none")){
                Color color = statusEffect.color != null ? statusEffect.color : Color.valueOf("#ffffff");
                Draw.color(color);
                Draw.rect(effect, x, y);
                Draw.z(Layer.effect);
                Lines.stroke(1.5f);
                Draw.alpha((Mathf.sinDeg(Time.time / 60) + 1) / 2);
                Lines.circle(x, y, range);
            }
        }

        @Override
        public void write(Writes write) {
            super.write(write);
            write.s(statusEffect == null ? StatusEffects.none.id : statusEffect.id);
        }

        @Override
        public byte version() {
            return 0;
        }

        @Override
        public void read(Reads read, byte revision) {
            super.read(read, revision);
            statusEffect = Vars.content.getByID(ContentType.status, read.s());
        }
    }
}
