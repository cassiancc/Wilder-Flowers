package cc.cassian.wilderflowers.registry;

import cc.cassian.asphodel.references.Identifiable;
import cc.cassian.asphodel.util.RegistryUtils;
import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import cc.cassian.wilderflowers.blocks.WildflowerBlock;
import cc.cassian.wilderflowers.blocks.FlowerGarlandBlock;
import cc.cassian.wilderflowers.items.FlowerGarlandItem;
import cc.cassian.wilderflowers.items.WildflowerItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
//? if >=26.4 {
import net.minecraft.world.level.block.sounds.BlockSoundSets;
//?} else {
/*import net.minecraft.world.level.block.SoundType;
*///?}
import net.minecraft.world.level.block.state.BlockBehaviour;
//? if >=26.3
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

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


    /// @param flower whether the block is a flower. Clovers do not get waterlogged variants or garlands.
    /// @param flowerbed An optional flowerbed block to use instead of registering one directly.
    private static WildflowerSupplier registerWildflowerBlock(String id, boolean flower, boolean replaceable, @Nullable Block flowerbed) {
        // Register flower petals (if needed)
        FlowerPetalsBlock flowerPetalsBlockSupplier;
        if (flower) {
            var petalId = id.replace("flowers", "flower_petals");
            Supplier<Item> itemSupplier;
            if (flowerbed == null) {
                itemSupplier = ()-> RegistryUtils.getValue(BuiltInRegistries.ITEM, WilderFlowers.id(id));
            } else {
                itemSupplier = flowerbed::asItem;
            }
            flowerPetalsBlockSupplier = WilderFlowers.REGISTRY.registerBlock(petalId, properties -> new FlowerPetalsBlock(properties, itemSupplier), flowerBedProperties(replaceable));
        } else {
            flowerPetalsBlockSupplier = null;
        }


        // Register flowerbed or use vanilla variant.
        Block flowerBedBlockSupplier;
        if (flowerbed == null) {
            flowerBedBlockSupplier = WilderFlowers.REGISTRY.registerBlock(id, WildflowerBlock::new, flowerBedProperties(replaceable));
            WilderFlowers.REGISTRY.registerItem(id, (p) -> new WildflowerItem(flowerBedBlockSupplier, flowerPetalsBlockSupplier, p), new Item.Properties()
                    //? if >=1.21.2
                    .useBlockDescriptionPrefix()
                    //? if >=26.3
                    .compostable(ContextIntProviders.COMPOSTABLE_LOW)
            );
        } else {
            flowerBedBlockSupplier =  flowerbed;
        }

        // Register flower garland (if needed)
        FlowerGarlandBlock flowerGarlandBlockSupplier;
        if (flower) {
            var garlandId = id.replace("flowers", "flower_garland");
            flowerGarlandBlockSupplier = WilderFlowers.REGISTRY.registerBlock(garlandId, FlowerGarlandBlock::new, flowerBedProperties(replaceable));
            WilderFlowers.REGISTRY.registerItem(garlandId, (p) -> new FlowerGarlandItem(flowerGarlandBlockSupplier, p), new Item.Properties());
        } else {
            flowerGarlandBlockSupplier = null;
        }

        // Register flower pot.
        var flowerPotSupplier = WilderFlowers.REGISTRY.registerBlock("potted_" + id, (p) -> new FlowerPotBlock(flowerBedBlockSupplier, p), BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT));

        // Return wildflower block set.
        WildflowerSupplier wildflowerSupplier = new WildflowerSupplier(id, flowerBedBlockSupplier, Optional.ofNullable(flowerGarlandBlockSupplier), flowerPotSupplier, Optional.ofNullable(flowerPetalsBlockSupplier), flower);
        WilderFlowersBlocks.WILDFLOWERS.add(wildflowerSupplier);
        return wildflowerSupplier;
    }

    private static WildflowerSupplier registerWildflowerBlock(String id) {
        return registerWildflowerBlock(id, true, false, null);
    }

    private static BlockBehaviour.Properties flowerBedProperties(boolean replaceable) {
        //~ if >26.3 'SoundType'-> 'BlockSoundSets'
        var properties = BlockBehaviour.Properties.of().sound(BlockSoundSets.PINK_PETALS)
        //~ if >1.21.9 'noCollission'-> 'noCollision' {
                .noCollision();
        //~}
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

    public static @Nullable Block getPetals(Item item) {
        if (item.equals(Items.PINK_PETALS))
            return PLAYFUL_WILDFLOWERS.petals().orElseThrow();
        //? if >26 {
        else if (item.equals(Items.WILDFLOWERS))
            return CHEERY_WILDFLOWERS.petals().orElseThrow();
        //?}
        else if (item instanceof WildflowerItem wildflowerItem) {
            return wildflowerItem.getPetals();
        }
        return null;
    }

    public static @Nullable Block getPetals(Block block) {
        return getPetals(block.asItem());
    }

	public static Block[] moddedFlowerBedsAndClovers() {
		return new Block[]{
                WilderFlowersBlocks.MOODY_WILDFLOWERS.flowerBed(),
				WilderFlowersBlocks.HOPEFUL_WILDFLOWERS.flowerBed(),
				WilderFlowersBlocks.CLOVERS.flowerBed(),
                //? if <26
                //WilderFlowersBlocks.CHEERY_WILDFLOWERS.flowerBed()
        };
	}

    public static Block[] cutout() {
        var list = new ArrayList<Block>(WilderFlowersBlocks.WILDFLOWERS.size()*4);
        WilderFlowersBlocks.WILDFLOWERS.forEach((wildflowerSupplier -> {
            list.add(wildflowerSupplier.flowerBed());
            wildflowerSupplier.petals().ifPresent(list::add);
            list.add(wildflowerSupplier.pottedBlock());
            wildflowerSupplier.garland().ifPresent(list::add);
        }));
        return list.toArray(new Block[0]);
    }
}
