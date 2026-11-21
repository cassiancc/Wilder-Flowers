package cc.cassian.wilderflowers.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.NullMarked;

import java.util.function.Supplier;

@NullMarked
public class FlowerPetalsBlock extends WildflowerBlock {
	private static final VoxelShape SHAPE = Block.column(14, 0, 1.5);
	private final Supplier<Item> itemReference;

	public FlowerPetalsBlock(Properties properties, Supplier<Item> itemReference) {
		super(properties);
		this.itemReference = itemReference;
	}

	@Override
	protected void entityInside(final BlockState state, final Level level, final BlockPos pos, final Entity entity, final InsideBlockEffectApplier effectApplier, final boolean isPrecise) {
		super.entityInside(state, level, pos, entity, effectApplier, isPrecise);
		if (level instanceof ServerLevel && entity instanceof AbstractBoat) {
			level.destroyBlock(pos.immutable(), true, entity);
		}
	}

	@Override
	public VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
		return SHAPE;
	}

	@Override
	public Item asItem() {
		return itemReference.get();
	}

	@Override
	protected boolean mayPlaceOn(final BlockState state, final BlockGetter level, final BlockPos pos) {
		FluidState fluidState = level.getFluidState(pos);
		FluidState fluidAbove = level.getFluidState(pos.above());
		return (fluidState.is(FluidTags.SUPPORTS_LILY_PAD) || state.is(BlockTags.SUPPORTS_LILY_PAD)) && fluidAbove.is(Fluids.EMPTY);
	}
}
