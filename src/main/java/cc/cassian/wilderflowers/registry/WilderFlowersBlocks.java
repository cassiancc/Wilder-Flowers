package cc.cassian.wilderflowers.registry;

import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.blocks.FlowerBedBlock;
import cc.cassian.wilderflowers.blocks.FlowerGarlandBlock;
import cc.cassian.wilderflowers.items.FlowerGarlandItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WilderFlowersBlocks {
    public static ArrayList<WildflowerSupplier> WILDFLOWERS = new ArrayList<>();

    public static final WildflowerSupplier HOPEFUL_WILDFLOWERS = registerWildflowerBlock("hopeful_wildflowers");
    public static final WildflowerSupplier CHEERY_WILDFLOWERS = registerWildflowerBlock("cheery_wildflowers", true, false,
            //? if >1.21.5 {
            Blocks.WILDFLOWERS
            //?} else {
            /*null
            *///?}
    );
    public static final WildflowerSupplier MOODY_WILDFLOWERS = registerWildflowerBlock("moody_wildflowers");
    public static final WildflowerSupplier PLAYFUL_WILDFLOWERS = registerWildflowerBlock("playful_wildflowers", true, false, Blocks.PINK_PETALS);
    public static final WildflowerSupplier CLOVERS = registerWildflowerBlock("clovers", false, true, null);


    private static WildflowerSupplier registerWildflowerBlock(String id, boolean generateGarland, boolean replaceable, Block flowerbed) {
        // Register flowerbed or use vanilla variant.
        Block flowerBedBlockSupplier;
        if (flowerbed == null) {
            flowerBedBlockSupplier = WilderFlowers.REGISTRY.registerBlock(id, FlowerBedBlock::new, flowerBedProperties(replaceable));
            WilderFlowers.REGISTRY.registerItem(id, (p) -> new BlockItem(flowerBedBlockSupplier, p), new Item.Properties()
                    //? if >1.21.2
                    .useBlockDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
        } else {
            flowerBedBlockSupplier =  flowerbed;
        }

        // Register flower garland (if needed)
        FlowerGarlandBlock flowerGarlandBlockSupplier;
        if (generateGarland) {
            var garlandId = id.replace("flowers", "flower_garland");
            flowerGarlandBlockSupplier = WilderFlowers.REGISTRY.registerBlock(garlandId, FlowerGarlandBlock::new, flowerBedProperties(replaceable));
            WilderFlowers.REGISTRY.registerItem(garlandId, (p) -> new FlowerGarlandItem(flowerGarlandBlockSupplier, p), new Item.Properties()
                    //? if >1.21.2
                    .useBlockDescriptionPrefix().equippableUnswappable(EquipmentSlot.HEAD)
            );
        } else {
            flowerGarlandBlockSupplier = null;
        }

        // Register flower pot.
        var flowerPotSupplier = WilderFlowers.REGISTRY.registerBlock("potted_" + id, (p) -> new FlowerPotBlock(flowerBedBlockSupplier, p), BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT));

        // Return wildflower block set.
        WildflowerSupplier wildflowerSupplier = new WildflowerSupplier(id, flowerBedBlockSupplier, Optional.ofNullable(flowerGarlandBlockSupplier), flowerPotSupplier);
        WilderFlowersBlocks.WILDFLOWERS.add(wildflowerSupplier);
        return wildflowerSupplier;
    }

    private static WildflowerSupplier registerWildflowerBlock(String id) {
        return registerWildflowerBlock(id, true, false, null);
    }

    private static BlockBehaviour.Properties flowerBedProperties(boolean replaceable) {
        var properties = BlockBehaviour.Properties.of().sound(SoundType.PINK_PETALS)
                //? if >1.21.9 {
                .noCollision()
                //?} else {
                /*.noCollission()
                *///?}
                ;
        if (replaceable) {
            properties = properties.replaceable();
        }
        return properties;
    }

    public static void touch() {

    }

    public static List<Item> getWildflowerItems() {
        ArrayList<Item> list = new ArrayList<>();
        WILDFLOWERS.forEach((wildflowerSupplier -> {
            if (wildflowerSupplier.flowerBedItem().asphodel$identifier().getNamespace().equals("wilderflowers")) {
                list.add(wildflowerSupplier.flowerBedItem());
            }
            if (wildflowerSupplier.garland().isPresent())
                list.add(wildflowerSupplier.garlandItem());
        }));
        return list.reversed();

    }
}
