package cc.cassian.wilderflowers.neoforge;
//? if neoforge {

/*import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.client.WilderFlowersClient;
import cc.cassian.wilderflowers.client.particle.FlowerPetalParticle;
import cc.cassian.wilderflowers.events.FlowerGarlandEvent;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WilderFlowersItemProperties;
import cc.cassian.wilderflowers.registry.WilderFlowersParticleTypes;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

import java.util.List;

import static cc.cassian.wilderflowers.WilderFlowers.MOD_ID;

@EventBusSubscriber(modid = MOD_ID, value= Dist.CLIENT)
public class NeoForgeClientEntrypoint {
    //? if >26 {
    /^@SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.BlockTintSources event){
        event.register(WilderFlowersClient.getColor(), WilderFlowersBlocks.moddedFlowerBedsAndClovers());
    }
    ^///?} else {
    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event){
        event.register((WilderFlowersClient::getColor), WilderFlowersBlocks.moddedFlowerBedsAndClovers());
    }

    @SubscribeEvent
    public static void onModelBake(ModelEvent.RegisterAdditional event) {
        // This should probably be extracted into a handler of some kind
        event.register(WilderFlowersClient.locateModel("block/cheery_wildflowers_potted"));
        event.register(WilderFlowersClient.locateModel("block/moody_wildflowers_potted"));
        event.register(WilderFlowersClient.locateModel("block/playful_wildflowers_potted"));
        event.register(WilderFlowersClient.locateModel("block/hopeful_wildflowers_potted"));
    }

    //?}

    @SubscribeEvent
    public static void registerParticleTypes(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(WilderFlowersParticleTypes.CHEERY_PETAL, FlowerPetalParticle.Provider::new);
        event.registerSpriteSet(WilderFlowersParticleTypes.PLAYFUL_PETAL, FlowerPetalParticle.Provider::new);
        event.registerSpriteSet(WilderFlowersParticleTypes.HOPEFUL_PETAL, FlowerPetalParticle.Provider::new);
        event.registerSpriteSet(WilderFlowersParticleTypes.MOODY_PETAL, FlowerPetalParticle.Provider::new);
    }

    //? if <1.21.2 {
    @SubscribeEvent
    public static void setupClient(FMLClientSetupEvent event) {
        WilderFlowersItemProperties.register();
    }
    //?}

    @SubscribeEvent
    public static void clickTick(ClientTickEvent.Post event) {
        FlowerGarlandEvent.tick(Minecraft.getInstance());
    }
}

*///?}