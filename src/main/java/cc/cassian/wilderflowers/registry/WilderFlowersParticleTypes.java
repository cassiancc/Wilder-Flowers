package cc.cassian.wilderflowers.registry;

import cc.cassian.wilderflowers.WilderFlowers;
//? fabric {
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
//?}
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class WilderFlowersParticleTypes {

    public static final SimpleParticleType CHEERY_PETAL = registerSimpleParticleType(true, "cheery_petal");
    public static final SimpleParticleType PLAYFUL_PETAL = registerSimpleParticleType(true, "playful_petal");
    public static final SimpleParticleType HOPEFUL_PETAL = registerSimpleParticleType(true, "hopeful_petal");
    public static final SimpleParticleType MOODY_PETAL = registerSimpleParticleType(true, "moody_petal");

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

	public static void touch() {

    }
}
