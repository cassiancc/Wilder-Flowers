package cc.cassian.wilderflowers.registry;

//? if fabric
import cc.cassian.wilderflowers.WilderFlowers;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.function.Supplier;

public class WilderFlowersParticleTypes {

    public static final SimpleParticleType CHEERY_PETAL;
    public static final SimpleParticleType PLAYFUL_PETAL;
    public static final SimpleParticleType HOPEFUL_PETAL;
    public static final SimpleParticleType MOODY_PETAL;

    private static SimpleParticleType registerSimpleParticleType(boolean alwaysShow, String name) {
        return WilderFlowers.REGISTRY.register(name,
            //? if fabric {
            FabricParticleTypes.simple(alwaysShow)
            //?} else {
            /*new SimpleParticleType(alwaysShow)
            *///?}
            , BuiltInRegistries.PARTICLE_TYPE
        );
    }

    static {
        CHEERY_PETAL = registerSimpleParticleType(true, "cheery_petal");
        PLAYFUL_PETAL = registerSimpleParticleType(true, "playful_petal");
        HOPEFUL_PETAL = registerSimpleParticleType(true, "hopeful_petal");
        MOODY_PETAL = registerSimpleParticleType(true, "moody_petal");
    }

    public static void touch() {

    }
}
