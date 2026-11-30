package cc.cassian.wilderflowers;

import cc.cassian.asphodel.Platform;
import cc.cassian.asphodel.events.EventDispatcher;
import cc.cassian.asphodel.util.CommonRegistry;
import cc.cassian.asphodel.util.CommonUtils;
import cc.cassian.asphodel.util.RegistryUtils;
import cc.cassian.wilderflowers.config.ModConfig;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class WilderFlowers {

    public static final String MOD_ID = "wilderflowers";
    public static final String MOD_NAME = "Wilder Flowers";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);
    public static final ModConfig CONFIG = ModConfig.createToml(Platform.INSTANCE.configPath(), "", MOD_ID, ModConfig.class);
    public static final CommonRegistry REGISTRY = RegistryUtils.registrar(MOD_ID);
    public static final EventDispatcher EVENTS = new EventDispatcher(MOD_ID);

    public static void init() {
        LOG.info("Initializing {} on {}", MOD_NAME, Platform.INSTANCE.loader());
        //? if >1.21 {
        BuiltInRegistries.BLOCK.addAlias(id("pink_petals"), id("minecraft","pink_petals"));
        BuiltInRegistries.ITEM.addAlias(id("pink_petals"), id("minecraft","pink_petals"));
        BuiltInRegistries.BLOCK.addAlias(id("playful_wildflowers"), id("minecraft","pink_petals"));
        BuiltInRegistries.ITEM.addAlias(id("playful_wildflowers"), id("minecraft","pink_petals"));
        //?}
        //? if >1.21.5 {
        BuiltInRegistries.BLOCK.addAlias(id("cheery_wildflowers"), id("minecraft","wildflowers"));
        BuiltInRegistries.ITEM.addAlias(id("cheery_wildflowers"), id("minecraft","wildflowers"));
        //?}
        EVENTS.modifyCreativeTabs(CreativeModeTabs.NATURAL_BLOCKS, event->{
            //~ if >26 'PINK_PETALS'->'WILDFLOWERS'
            event.addAfter(Items.WILDFLOWERS.getDefaultInstance(), WilderFlowersBlocks.getWildflowerItems().stream().map(Item::getDefaultInstance).toList());
        });
    }

    public static Identifier id(String s) {
        return CommonUtils.id(MOD_ID, s);
    }

    public static Identifier id(String namespace, String s) {
        return CommonUtils.id(namespace, s);
    }
}
