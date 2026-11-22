package cc.cassian.wilderflowers.mixin;

import cc.cassian.wilderflowers.items.WildflowerItem;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import cc.cassian.wilderflowers.tags.WilderFlowersItemTags;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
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
	public InteractionResult useWildflower(Level level, Player player, InteractionHand hand, Operation<InteractionResult> original) {
		if (player.getItemInHand(hand).is(Items.PINK_PETALS) || player.getItemInHand(hand).is(Items.WILDFLOWERS)) {
			BlockHitResult blockAboveResult = WildflowerItem.getBlockHitResult(level, player);
			return ((BlockItem) (Object) this).useOn(new UseOnContext(player, hand, blockAboveResult));
		} else {
			return original.call(level, player, hand);
		}
	}
}
