package bt.contents;

import arc.graphics.Color;
import bt.types.Ege;
import bt.types.PowerTower;
import bt.types.StatusSpreader;
import mindustry.Vars;
import mindustry.content.Items;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;
import mindustry.world.blocks.defense.turrets.PowerTurret;

public class Blocks {
    public static Block ege, fahEge, statusSpreader, copperTower;

    public static void load(){
        ege = new Ege("ege"){{
            requirements(Category.turret, ItemStack.with());
            size = 3;
            hitStatus = Statuses.seoFyrhto;
            hitEffect = Fx.ege;
            wandrungeEffect = Fx.ege;
            outlineColor = Color.darkGray;
            rotateSpeed = 3;
        }};
        fahEge = new Ege("fah-ege"){{
            requirements(Category.turret, ItemStack.with());
            size = 3;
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
        copperTower = new PowerTower("copper-tower"){{
            requirements(Category.effect, ItemStack.with(Items.copper, 120, Items.lead, 10));
            laserStroke = 1;
            size = 3;
            consumesPowerAmount = 0.5f;
            consumePower(0.5f);
            range = 50 * Vars.tilesize;
            damage = 5;
        }};
    }
}
