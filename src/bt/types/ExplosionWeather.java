package bt.types;

import arc.math.Rand;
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
    public float baseShake = 0.1f;
    public float explodingChance = 0.1f;
    public int maxAmount = 3;
    public int minAmount = 1;

    private static final Rand rand = new Rand();

    public ExplosionWeather(String name) {
        super(name);
    }

    @Override
    public void update(WeatherState state) {
        super.update(state);
        rand.setSeed((long) (state.id + state.life + state.x + state.y + Vars.state.tick));
        for(int i = 0; i < maxAmount; i++) {
            if (i < minAmount || rand.chance(explodingChance)) {
                float x = rand.range(Vars.world.width() * Vars.tilesize);
                float y = rand.range(Vars.world.height() * Vars.tilesize);
                Damage.dynamicExplosion(x, y, flammability, explosiveness, power, radius, true, fire, null, explosionFx, baseShake);
            }
            if(i > minAmount && rand.chance(0.005)){
                break;
            }
        }
    }
}
