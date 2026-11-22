package cc.cassian.wilderflowers.registry;

import cc.cassian.wilderflowers.blocks.FlowerGarlandBlock;
import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public record WildflowerSupplier(String blockID, Block flowerBed,
                                 Optional<FlowerGarlandBlock> garland, Block pottedBlock,
                                 Optional<FlowerPetalsBlock> petals, boolean flower) {

    public BlockState defaultBlockState() {
        return flowerBed.defaultBlockState();
    }

    public String getID() {
        return blockID;
    }

    public Block pot() {
        return pottedBlock;
    }

    public Item flowerBedItem() {
        return flowerBed.asItem();
    }

    public Item garlandItem() {
        return garland.get().asItem();
    }
}
