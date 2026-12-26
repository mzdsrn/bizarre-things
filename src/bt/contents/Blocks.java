package bt.contents;

import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import bt.types.*;
import mindustry.Vars;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.entities.bullet.RailBulletType;
import mindustry.gen.Sounds;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;

public class Blocks {
    public static Block ege, fahEge, statusSpreader, friendlyStatusSpreader, copperTower, hiersumere1, hiersumere2, ricsere;

    public static void load(){
        ege = new Ege("ege"){{
            requirements(Category.turret, ItemStack.with(Items.silicon, 80, Items.lead, 100, Items.copper, 120));
            size = 3;
            health = 1200;
            hitStatus = Statuses.seoFyrhto;
            hitEffect = Effects.ege;
            wandrungeEffect = Effects.ege;
            outlineColor = Color.darkGray;
            rotateSpeed = 3;
            consumePower(4);
        }};
        fahEge = new Ege("fah-ege"){{
            requirements(Category.turret, ItemStack.with());
            size = 3;
            health = 1200;
            hitStatus = Statuses.seoFyrhto;
            mainColor = new Color(1, 0, 0, 1);
            maxAngle = 60;
            maxDist = 45 * Vars.tilesize;
            fah = true;
            rotateSpeed = 4;
        }};
        statusSpreader = new StatusSpreader("status-spreader"){{
            range = Vars.tilesize * 10;
            requirements(Category.effect, ItemStack.with());
        }};
        friendlyStatusSpreader = new StatusSpreader("friendly-status-spreader"){{
            range = Vars.tilesize * 15;
            friendly = true;
            requirements(Category.effect, ItemStack.with());
        }};
        copperTower = new PowerTower("copper-tower"){{
            requirements(Category.effect, ItemStack.with(Items.copper, 120, Items.lead, 10));
            laserStroke = 1;
            size = 3;
            consumePower(2f);
            range = 50 * Vars.tilesize;
            damage = 5;
            health = 580;
        }};
        hiersumere1 = new Hiersumere("hiersumere1"){
            {
                requirements(Category.turret, ItemStack.with(Items.copper, 50, Items.lead, 80, Items.silicon, 10, Items.thorium, 10));
                size = 3;
                health = 420;
                spawnTime = 120;
                consumePower(3);
                bulletType = new Hiersumere1BulletType(){{
                    trailColor = Pal.thoriumPink;
                    backColor = Pal.thoriumPink;
                    frontColor = Color.white;
                    trailLength = 18;
                    trailSinScl = 8;
                    trailSinMag = 5;
                    trailWidth = 8;
                    width = 8;
                    height = 9;
                    damage = 95;
                    pierceCap = 5;
                    pierceBuilding = true;
                    lifetime = 120;
                    hitSound = Sounds.explosion;
                    hitEffect = Fx.plasticExplosionFlak;
                }};
            }

            @Override
            public void draw(HiersumereBuild build) {
                if (build.enabled && build.efficiency > 0) {
                    Draw.z(Layer.effect);
                    Draw.color(Pal.thoriumPink);
                    float fraction = build.fraction();
                    Lines.stroke(3 * (1 - fraction));
                    float rad = (16 - Lines.getStroke() / 2) * (1 - fraction);
                    Lines.square(build.x, build.y, rad);
                }
            }
        };
        hiersumere2 = new Hiersumere("hiersumere2"){
            {
                requirements(Category.turret, ItemStack.with(Items.copper, 50, Items.lead, 80, Items.silicon, 10, Items.titanium, 60));
                size = 3;
                health = 420;
                spawnTime = 120;
                consumePower(3);
                bulletType = new Hiersumere2BulletType(){{
                    backColor = Pal.techBlue;
                    frontColor = Color.white;
                    width = 7;
                    height = 7;
                    damage = 95;
                    lifetime = 40;
                    hitSound = Sounds.shootToxopidShotgun;
                    hitEffect = Fx.plasticExplosionFlak;
                    drag = 0.1f;
                    speed = 5;
                    hitEffect = Effects.hiersumere2p;
                    bulletType = new RailBulletType(){{
                        lineEffect = Effects.hiersumere2l;
                        endEffect = Effects.hiersumere2l;
                        pointEffect = Effects.hiersumere2p;
                        damage = 8000;
                        length = Vars.tilesize * 90;
                    }};
                }};
            }

            @Override
            public void draw(HiersumereBuild build) {
                if (build.enabled && build.efficiency > 0) {
                    Draw.z(Layer.effect);
                    Draw.color(Pal.techBlue);
                    float fraction = build.fraction();
                    Lines.stroke(3 * (1 - fraction));
                    float rad = (16 - Lines.getStroke() / 2) * (1 - fraction);
                    Lines.square(build.x, build.y, rad, 360 * fraction);
                }
            }
        };
        ricsere = new Ricsere("ricsere"){{
            requirements(Category.turret, ItemStack.with(Items.copper, 100, Items.lead, 80, Items.silicon, 100, Items.graphite, 80));
            range = Vars.tilesize * 80;
            size = 3;
            health = 500;
        }};
    }
}
