package bt;

import bt.contents.Blocks;
import bt.contents.Statuses;
import bt.contents.Weathers;
import mindustry.mod.*;

public class JavaMod extends Mod{
    public static final String name = "bizarre-things";

    public JavaMod(){
    }

    @Override
    public void loadContent(){
        Statuses.load();
        Blocks.load();
        Weathers.load();
    }

}
