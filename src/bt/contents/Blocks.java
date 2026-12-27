package bt.contents;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Lines;
import arc.math.Mathf;
import bt.JavaMod;
import bt.types.*;
import mindustry.Vars;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.entities.bullet.RailBulletType;
import mindustry.entities.pattern.ShootAlternate;
import mindustry.entities.pattern.ShootHelix;
import mindustry.entities.pattern.ShootPattern;
import mindustry.entities.pattern.ShootSpread;
import mindustry.gen.*;
import mindustry.graphics.Layer;
import mindustry.graphics.Pal;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;
import mindustry.world.blocks.defense.turrets.PowerTurret;

public class Blocks {
    public static Block ege, fahEge, statusSpreader, friendlyStatusSpreader, copperTower, hiersumere1, hiersumere2, ricsere, sweord;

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
                    trailWidth = 10;
                    width = 16;
                    height = 18;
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
                consumePower(5);
                bulletType = new Hiersumere2BulletType(){{
                    backColor = Pal.techBlue;
                    frontColor = Color.white;
                    width = 10;
                    height = 10;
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
                        damage = 1000;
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
            rotateSpeed = 100;
        }};
        sweord = new PowerTurret("sweord"){{
            consumePower(10);
            requirements(Category.turret, ItemStack.with());
            size = 4;
            recoil = 10;
            reload = 30;
            xRand = Vars.tilesize * 4;
            shoot = new ShootPattern(){{
                shots = 5;
            }};
            range = Vars.tilesize * 50;
            shootType = new SweordBulletType(JavaMod.name + "-sweord-bullet"){{
                speed = 5;
                damage = 300;
                pierceCap = 10;
                pierceArmor = true;
                frontColor = Pal.surge;
                backColor = Color.white;
                lightColor = Pal.surge;
                lightOpacity = 0.8f;
                lineAmount = 30;
                lineEffectSpace = 12;
                lineEffectStartingSpace = 6;
                lineEffect = Effects.sweordLine;
                lineColor = Pal.surge;
                width = 32;
                height = 32;
                shrinkX = 0;
                shrinkY = 0;
                lifetime = 240;
                hitEffect = Fx.none;
                despawnEffect = Fx.none;
                ammoUseEffect = Fx.none;
                velocityScaleRandMax = 1.1f;
                velocityScaleRandMin = 0.9f;
                knockback = 5;
            }

                @Override
                public void update(Bullet b) {
                    super.update(b);
                    Effects.sweordEffect.at(b.x, b.y, Mathf.random(360f));
                }

                @Override
                public void hitEntity(Bullet b, Hitboxc entity, float health) {
                    super.hitEntity(b, entity, health);
                    if (entity instanceof Healthc healthc) {
                        healthc.damage(b.damage);
                    }
                }

                @Override
                public float shieldDamage(Bullet b) {
                    return Float.MAX_VALUE;
                }
            };
        }};
    }
}
