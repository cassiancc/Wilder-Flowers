package cc.cassian.wilderflowers.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NullMarked;

import java.util.function.Supplier;

@NullMarked
public class FlowerPetalsBlock extends WildflowerBlock {
	private final Supplier<Item> itemReference;

	public FlowerPetalsBlock(Properties properties, Supplier<Item> itemReference) {
		super(properties);
		this.itemReference = itemReference;
	}

	@Override
	public Item asItem() {
		return itemReference.get();
	}

	@Override
	protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
		if (super.mayPlaceOn(state, level, pos)) {return true;}
		FluidState fluidState = level.getFluidState(pos);
		FluidState fluidAbove = level.getFluidState(pos.above());
		//? if >26 {
		return (fluidState.is(FluidTags.SUPPORTS_LILY_PAD) || state.is(BlockTags.SUPPORTS_LILY_PAD)) && fluidAbove.is(Fluids.EMPTY);
		//?} else {
		/*return (fluidState.getType() == Fluids.WATER || state.getBlock() instanceof IceBlock) && fluidAbove.getType() == Fluids.EMPTY;
		*///?}
	}
}
