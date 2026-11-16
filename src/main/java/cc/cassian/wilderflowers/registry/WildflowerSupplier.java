package cc.cassian.wilderflowers.registry;

import cc.cassian.asphodel.util.ItemLikeEntry;
import cc.cassian.wilderflowers.blocks.FlowerGarlandBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;
import java.util.function.Supplier;

public record WildflowerSupplier(String blockID, Block flowerbed,
                                 Optional<FlowerGarlandBlock> garland, Block pottedBlock) {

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
