package bt.contents;

import arc.graphics.Color;
import bt.types.Ege;
import bt.types.StatusSpreader;
import mindustry.Vars;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.Block;

public class Blocks {
    public static Block ege, fahEge, statusSpreader;

    public static void load(){
        ege = new Ege("ege"){{
            requirements(Category.turret, ItemStack.with());
            size = 3;
            hitStatus = Statuses.seoFyrhto;
            hitEffect = Fx.ege;
            wandrungeEffect = Fx.ege;
        }};
        fahEge = new Ege("fah-ege"){{
            requirements(Category.turret, ItemStack.with());
            size = 3;
            hitStatus = Statuses.seoFyrhto;
            mainColor = new Color(1, 0, 0, 1);
            maxAngle = 60;
            maxDist = 45 * Vars.tilesize;
            fah = true;
        }};
        statusSpreader = new StatusSpreader("status-spreader"){{
            range = Vars.tilesize * 10;
            requirements(Category.effect, ItemStack.with());
        }};
    }
}
