package cc.cassian.wilderflowers.fabric;

//? fabric {
import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.events.CommonEvents;
import cc.cassian.wilderflowers.items.WildflowerItem;
import cc.cassian.wilderflowers.registry.*;
import cc.cassian.wilderflowers.tags.WilderFlowersBiomeTags;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import static cc.cassian.wilderflowers.WilderFlowers.MOD_ID;

//? if >26 {
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import static net.fabricmc.fabric.api.resource.v1.pack.PackActivationType.DEFAULT_ENABLED;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
//?} else {
/*import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import static net.fabricmc.fabric.api.resource.ResourcePackActivationType.DEFAULT_ENABLED;
*///?}
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        WilderFlowers.init();
        WilderFlowersBlocks.touch();
        WilderFlowersParticleTypes.touch();
        //? if >26 {
        ResourceLoader.registerBuiltinPack
                //?} else {
                /*ResourceManagerHelper.registerBuiltinResourcePack
                 *///?}
        (
                WilderFlowers.id("wildflowers"),
                FabricLoader.getInstance().getModContainer(MOD_ID).orElseThrow(),
                Component.literal("Wilder Flowers"),
                DEFAULT_ENABLED
        );

        // cheery - replaced by vanilla in 1.21.5+
        //? if <1.21.5 {
        /*addFeature(WilderFlowersBiomeTags.CHEERY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.CHEERY_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.MEDIUM_CHEERY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.MEDIUM_CHEERY_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.DENSE_CHEERY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.DENSE_CHEERY_WILDFLOWERS);
        *///?}
        // moody
        addFeature(WilderFlowersBiomeTags.MOODY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.MOODY_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.MEDIUM_MOODY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.MEDIUM_MOODY_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.DENSE_MOODY_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.DENSE_MOODY_WILDFLOWERS);
        // hopeful
        addFeature(WilderFlowersBiomeTags.HOPEFUL_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.HOPEFUL_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.MEDIUM_HOPEFUL_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.MEDIUM_HOPEFUL_WILDFLOWERS);
        addFeature(WilderFlowersBiomeTags.DENSE_HOPEFUL_WILDFLOWERS_BIOMES, WilderFlowersPlacedFeatures.DENSE_HOPEFUL_WILDFLOWERS);
        // clovers
        addFeature(WilderFlowersBiomeTags.CLOVERS_BIOMES, WilderFlowersPlacedFeatures.CLOVERS);
        addFeature(WilderFlowersBiomeTags.MEDIUM_CLOVERS_BIOMES, WilderFlowersPlacedFeatures.MEDIUM_CLOVERS);
        addFeature(WilderFlowersBiomeTags.DENSE_CLOVERS_BIOMES, WilderFlowersPlacedFeatures.DENSE_CLOVERS);

        ServerEntityEvents.ENTITY_LOAD.register((entity, serverLevel) -> {
            CommonEvents.onEntityJoinWorld(entity);
        });
        //? if >26 {
        ItemEvents.USE_ON.register(CommonEvents::placeVanillaWildflower);
        //?}
    }

    static void addFeature(TagKey<Biome> biomeTagKey, ResourceKey<PlacedFeature> placedFeatureResourceKey) {
        BiomeModifications.addFeature(BiomeSelectors.tag(biomeTagKey), GenerationStep.Decoration.VEGETAL_DECORATION, placedFeatureResourceKey);
    }

}
//?}