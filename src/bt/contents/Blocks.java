package bt.contents;

import arc.func.Func2;
import mindustry.entities.bullet.BulletType;
import mindustry.graphics.Pal;
import mindustry.world.Block;
import mindustry.world.blocks.defense.turrets.PowerTurret;
import mindustry.world.blocks.defense.turrets.TractorBeamTurret;

public class Blocks {
    public static Block reversedParallax, groundParallax, healEnemies;

    public static void load(){
        reversedParallax = parallax("reversed-parallax", (t, p) ->{
            t.force = -p.force * 2;
            t.damage = p.damage;
            return t;
        });
        groundParallax = parallax("ground-parallax", (t, p) ->{
            t.force = p.force;
            t.damage = p.damage;
            t.targetGround = true;
            return t;
        });
        healEnemies = new PowerTurret("heal-enemies"){{
            consumePower(0.5f);
            size = 2;
            shootType = new BulletType(3, 0){{
                lifetime = 180;
                trailSinScl = 10;
                trailColor = Pal.heal;
                damage = -10;
            }};
        }};
    }

    private static TractorBeamTurret parallax(String name, Func2<TractorBeamTurret, TractorBeamTurret, TractorBeamTurret> setting){
        return setting.get(
            new TractorBeamTurret(name){{
                TractorBeamTurret pty = (TractorBeamTurret) mindustry.content.Blocks.parallax;
                health = pty.health;
                buildTime = pty.health;
                requirements = pty.requirements;
                buildVisibility = pty.buildVisibility;
                size = pty.size;
            }},
            (TractorBeamTurret) mindustry.content.Blocks.parallax
        );
    }
}
