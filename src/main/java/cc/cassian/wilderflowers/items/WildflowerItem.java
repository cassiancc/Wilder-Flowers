package cc.cassian.wilderflowers.items;

import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public class WildflowerItem extends BlockItem {
	private final @Nullable FlowerPetalsBlock petals;

	public WildflowerItem(Block block, @Nullable FlowerPetalsBlock petals, Properties properties) {
		super(block, properties);
		this.petals = petals;
	}

	@Override
	public InteractionResult useOn(final UseOnContext context) {
		if (canPlaceWildflower(context)) {
			return super.useOn(context);
		}
		return InteractionResult.PASS;
	}

	public static boolean canPlaceWildflower(UseOnContext context) {
		return context.getLevel().getBlockState(context.getClickedPos()).is(WilderFlowersBlockTags.WILDFLOWERS) || context.getLevel().getBlockState(context.getClickedPos()).is(WilderFlowersBlockTags.FLOWER_PETALS);
	}

	@Override
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		BlockHitResult blockAboveResult = getBlockHitResult(level, player);
		return super.useOn(new UseOnContext(player, hand, blockAboveResult));
	}

	public static BlockHitResult getBlockHitResult(Level level, Player player) {
		BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
		return hitResult.withPosition(hitResult.getBlockPos().above());
	}

	@Override
	protected @Nullable BlockState getPlacementState(final BlockPlaceContext context) {
		Block block;
		Level level = context.getLevel();
		BlockPos pos = context.getClickedPos();
		BlockState state = level.getBlockState(pos.below());
		if (getPetalBlock() != null && (state.getFluidState().is(FluidTags.WATER) || state.is(WilderFlowersBlockTags.FLOWER_PETALS))) {
			block = getPetalBlock();
		} else {
			block = getBlock();
		}
		BlockState stateForPlacement = block.getStateForPlacement(context);
		return stateForPlacement != null && this.canPlace(context, stateForPlacement) ? stateForPlacement : null;
	}

	private @Nullable FlowerPetalsBlock getPetalBlock() {
		return this.petals;
	}
}
