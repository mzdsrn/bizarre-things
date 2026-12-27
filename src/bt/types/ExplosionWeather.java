package bt.types;

import arc.math.Rand;
import arc.util.Log;
import mindustry.Vars;
import mindustry.content.Fx;
import mindustry.entities.Damage;
import mindustry.entities.Effect;
import mindustry.gen.WeatherState;
import mindustry.type.Weather;

public class ExplosionWeather extends Weather {
    public float flammability = 1;
    public float explosiveness = 1;
    public float power;
    public float radius = 5;
    public boolean fire = true;
    public Effect explosionFx = Fx.flakExplosionBig;
    public float baseShake = 3f;
    public double explodingChance = 0.1;
    public int maxAmount = 5;
    public int minAmount = 1;

    private static final Rand rand = new Rand();

    public ExplosionWeather(String name) {
        super(name);
    }

    @Override
    public void update(WeatherState state) {
        rand.setSeed((long) (state.id + state.x() + state.y() + state.opacity()));
        for(int i = 0; i <= maxAmount; i++) {
            if (i < minAmount || rand.chance(explodingChance)) {
                float x = rand.range(Vars.world.width() * Vars.tilesize);
                float y = rand.range(Vars.world.height() * Vars.tilesize);
                state.x(x);
                state.y(y);
                state.opacity(x + y);
                Damage.dynamicExplosion(x, y, flammability, explosiveness, power, radius, true, fire, null, explosionFx, baseShake);
            }
            if(i > minAmount && rand.chance(0.005)){
                break;
            }
        }
    }
}
