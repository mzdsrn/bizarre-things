package bt;

import bt.contents.Blocks;
import bt.contents.Statuses;
import mindustry.mod.*;

public class JavaMod extends Mod{

    public JavaMod(){
    }

    @Override
    public void loadContent(){
        Statuses.load();
        Blocks.load();
    }

}
