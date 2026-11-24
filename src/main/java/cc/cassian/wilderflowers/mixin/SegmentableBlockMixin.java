package cc.cassian.wilderflowers.mixin;

import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SegmentableBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;

@Mixin(SegmentableBlock.class)
public interface SegmentableBlockMixin {

	@WrapOperation(method = "getStateForPlacement", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"))
	default boolean getPlacementState(BlockState instance, Object o, Operation<Boolean> original) {
		var match = original.call(instance, o);
		if (match) return true;
		var petals = WilderFlowersBlocks.getPetals(instance.getBlock());
		return petals != null && o instanceof Block block && Objects.equals(petals, WilderFlowersBlocks.getPetals(block));
	}

}
