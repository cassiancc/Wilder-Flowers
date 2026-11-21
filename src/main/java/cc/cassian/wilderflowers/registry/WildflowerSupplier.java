package cc.cassian.wilderflowers.registry;

import cc.cassian.wilderflowers.blocks.FlowerGarlandBlock;
import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public record WildflowerSupplier(String blockID, Block flowerbed,
                                 Optional<FlowerGarlandBlock> garland, Block pottedBlock,
                                 Optional<FlowerPetalsBlock> flowerPetalsBlockSupplier) {

    public Block flowerBed() {
        return flowerbed;
    }

    public BlockState defaultBlockState() {
        return flowerbed.defaultBlockState();
    }

    public String getID() {
        return blockID;
    }

    public Block pot() {
        return pottedBlock;
    }

    public Item flowerBedItem() {
        return flowerbed.asItem();
    }

    public Item garlandItem() {
        return garland.get().asItem();
    }
}
