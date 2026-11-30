package cc.cassian.wilderflowers.items;

import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
//? if <26 {
/*import net.minecraft.world.item.ItemStack;
import net.minecraft.world.InteractionResultHolder;
*///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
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
		if (getPetals() == null || canPlaceWildflower(context)) {
			return super.useOn(context);
		}
		return InteractionResult.PASS;
	}

	/// Whether a segment can be added to an existing wildflower.
	public static boolean canPlaceWildflower(UseOnContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos());
		return canPlaceWildflower(state);
	}

	public static boolean canPlaceWildflower(BlockState state) {
		return state.is(BlockTags.FLOWERS) || state.is(WilderFlowersBlockTags.WILDFLOWERS) || state.is(WilderFlowersBlockTags.FLOWER_PETALS);
	}

	@Override
	//~ if >26 'InteractionResultHolder<ItemStack> '->'InteractionResult '
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		if (getPetals() == null) {
			return super.use(level, player, hand);
		} else {
			BlockHitResult blockAboveResult = getBlockHitResult(level, player);
			UseOnContext context = new UseOnContext(player, hand, blockAboveResult);
			//? if >26 {
			return super.useOn(context);
			//?} else {
			/*return new InteractionResultHolder<>(super.useOn(context), player.getItemInHand(hand));
			*///?}
		}
	}

	public static BlockHitResult getBlockHitResult(Level level, Player player) {
		BlockHitResult hitResult = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
		return hitResult.withPosition(hitResult.getBlockPos().above());
	}

	public @Nullable FlowerPetalsBlock getPetals() {
		return this.petals;
	}
}
