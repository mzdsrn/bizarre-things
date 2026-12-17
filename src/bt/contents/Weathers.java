package bt.contents;

import bt.types.ExplosionWeather;
import mindustry.type.Weather;

public class Weathers {
    public static Weather explosion;
    public static void load(){
        explosion = new ExplosionWeather("explosion"){{
            explodingChance = 0.5f;
            maxAmount = 5;
            hidden = true;
        }};
    }
}
