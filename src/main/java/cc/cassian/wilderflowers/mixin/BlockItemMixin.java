package cc.cassian.wilderflowers.mixin;

import cc.cassian.wilderflowers.items.WildflowerItem;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin extends Item {
	@Shadow
	protected abstract boolean canPlace(BlockPlaceContext context, BlockState stateForPlacement);

	public BlockItemMixin(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
		BlockHitResult blockAboveResult = WildflowerItem.getBlockHitResult(level, player);
		return ((BlockItem) (Object) this).useOn(new UseOnContext(player, hand, blockAboveResult));
	}

	@WrapOperation(method = "getPlacementState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;getBlock()Lnet/minecraft/world/level/block/Block;"))
	protected Block getPlacementState(BlockItem instance, Operation<Block> original, BlockPlaceContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos().below());
		if (getPetalBlock() != null && (state.getFluidState().is(FluidTags.WATER) || state.is(WilderFlowersBlockTags.FLOWER_PETALS)))
			return getPetalBlock();
		return original.call(instance);
	}

	@Unique
	private @Nullable Block getPetalBlock() {
		var item = (Item) this;
		if (item.equals(Items.PINK_PETALS))
			return WilderFlowersBlocks.PLAYFUL_WILDFLOWERS.petals().get();
		if (item.equals(Items.WILDFLOWERS))
			return WilderFlowersBlocks.CHEERY_WILDFLOWERS.petals().get();
		return null;
	}

}
