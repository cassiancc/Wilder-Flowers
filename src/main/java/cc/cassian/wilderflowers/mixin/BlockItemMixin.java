package cc.cassian.wilderflowers.mixin;

import cc.cassian.wilderflowers.events.CommonEvents;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin extends Item {

	public BlockItemMixin(Properties properties) {
		super(properties);
	}

	@WrapOperation(method = "getPlacementState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/BlockItem;getBlock()Lnet/minecraft/world/level/block/Block;"))
	protected Block getPlacementState(BlockItem instance, Operation<Block> original, BlockPlaceContext context) {
		BlockState state = context.getLevel().getBlockState(context.getClickedPos().below());
		Block petals = WilderFlowersBlocks.getPetals(instance);
		if (petals != null && (state.getFluidState().is(FluidTags.WATER) || state.is(WilderFlowersBlockTags.FLOWER_PETALS)))
			return petals;
		return original.call(instance);
	}

	//? if <26 && fabric {
	/*@WrapMethod(method = "useOn")
	protected InteractionResult modifyUseOn(UseOnContext context, Operation<InteractionResult> original) {
		InteractionResult interactionResult = CommonEvents.placeVanillaWildflower(context);
		if (interactionResult != null)
			return interactionResult;
		return original.call(context);
	}
	*///?}

}
