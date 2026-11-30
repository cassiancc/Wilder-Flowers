package cc.cassian.wilderflowers.fabric;

//? fabric {
import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.client.WilderFlowersClient;
import cc.cassian.wilderflowers.client.particle.FlowerPetalParticle;
import cc.cassian.wilderflowers.events.FlowerGarlandEvent;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WilderFlowersItemProperties;
import cc.cassian.wilderflowers.registry.WilderFlowersParticleTypes;
import net.fabricmc.api.ClientModInitializer;
//? if >26 {
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
//?} else {
/*import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.minecraft.client.renderer.rendertype.RenderType;
*///?}
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;


public class FabricClientEntrypoint implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        WilderFlowers.LOG.info("Initializing {} Client", WilderFlowers.MOD_NAME);

        ClientTickEvents.END_CLIENT_TICK.register((FlowerGarlandEvent::tick));
        //~ if >26 'ParticleFactoryRegistry'->'ParticleProviderRegistry' {
        registerParticleTypes(ParticleProviderRegistry.getInstance());
        //? if >26 {
        BlockColorRegistry.register(WilderFlowersClient.getColor(), WilderFlowersBlocks.moddedFlowerBedsAndClovers());
        //?} else {
        /*ColorProviderRegistry.BLOCK.register(WilderFlowersClient::getColor, WilderFlowersBlocks.moddedFlowerBedsAndClovers());
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(), WilderFlowersBlocks.cutout());
        WilderFlowersItemProperties.register();
        *///?}
    }

    public static void registerParticleTypes(ParticleProviderRegistry event) {
    //~}
        event.register(WilderFlowersParticleTypes.CHEERY_PETAL, FlowerPetalParticle.Provider::new);
        event.register(WilderFlowersParticleTypes.PLAYFUL_PETAL, FlowerPetalParticle.Provider::new);
        event.register(WilderFlowersParticleTypes.HOPEFUL_PETAL, FlowerPetalParticle.Provider::new);
        event.register(WilderFlowersParticleTypes.MOODY_PETAL, FlowerPetalParticle.Provider::new);
    }

}
//?}