package cc.cassian.wilderflowers.mixin;

import cc.cassian.wilderflowers.events.CommonEvents;
import cc.cassian.wilderflowers.items.WildflowerItem;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import cc.cassian.wilderflowers.tags.WilderFlowersItemTags;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
//? if <26 {
/*import net.minecraft.world.InteractionResultHolder;
*///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Item.class)
public abstract class ItemMixin {
	@SuppressWarnings("all")
	@WrapMethod(method = "use")
	//~ if <26 'InteractionResult'->'InteractionResultHolder<ItemStack>'
	public InteractionResult useWildflower(Level level, Player player, InteractionHand hand, Operation<InteractionResult> original) {
		if (player.getItemInHand(hand).is(Items.PINK_PETALS)
				//? if >26
				|| player.getItemInHand(hand).is(Items.WILDFLOWERS)
		) {
			BlockHitResult blockAboveResult = WildflowerItem.getBlockHitResult(level, player);
			UseOnContext context = new UseOnContext(player, hand, blockAboveResult);
			var result = ((BlockItem) (Object) this).useOn(context);
			//? if >26 {
			return result;
			//?} else {
			/*return new InteractionResultHolder<>(result, player.getItemInHand(hand));
			*///?}
		} else {
			return original.call(level, player, hand);
		}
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
