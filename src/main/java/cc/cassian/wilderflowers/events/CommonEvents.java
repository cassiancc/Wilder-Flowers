package cc.cassian.wilderflowers.events;

import cc.cassian.asphodel.tags.CommonItemTags;
import cc.cassian.wilderflowers.WilderFlowers;
import cc.cassian.wilderflowers.items.WildflowerItem;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.tags.WilderFlowersBiomeTags;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
import cc.cassian.wilderflowers.tags.WilderFlowersItemTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static cc.cassian.wilderflowers.tags.WilderFlowersEntityTypeTags.GARLAND_WEARERS;

@NullMarked
public class CommonEvents {

	public static void onEntityJoinWorld(Entity entity) {
		if (!(entity instanceof Mob mob)) return;
		if (!isGarlandWearer(mob)) return;

		BlockPos pos = entity.blockPosition();
		var level = entity.level();
		var random = mob.getRandom();
		double roll = random.nextDouble();

		Holder<Biome> biome = level.getBiome(pos);

		boolean frequent = roll < WilderFlowers.CONFIG.highGarlandChance && biome.is(WilderFlowersBiomeTags.MORE_GARLANDS);
		boolean infrequent = roll < WilderFlowers.CONFIG.garlandChance && biome.is(WilderFlowersBiomeTags.INFREQUENT_GARLANDS);

		if (!frequent && !infrequent) return;

		List<ItemStack> roulette = new ArrayList<>();

		if (biome.is(WilderFlowersBiomeTags.CHEERY_GARLANDS)) {
			roulette.add(WilderFlowersBlocks.CHEERY_WILDFLOWERS.garlandItem().getDefaultInstance());
		}
		if (biome.is(WilderFlowersBiomeTags.MOODY_GARLANDS)) {
			roulette.add(WilderFlowersBlocks.MOODY_WILDFLOWERS.garlandItem().getDefaultInstance());
		}
		if (biome.is(WilderFlowersBiomeTags.PLAYFUL_GARLANDS)) {
			roulette.add(WilderFlowersBlocks.PLAYFUL_WILDFLOWERS.garlandItem().getDefaultInstance());
		}
		if (biome.is(WilderFlowersBiomeTags.HOPEFUL_GARLANDS)) {
			roulette.add(WilderFlowersBlocks.HOPEFUL_WILDFLOWERS.garlandItem().getDefaultInstance());
		}

		if (roulette.isEmpty()) return;

		ItemStack stack = roulette.get(random.nextInt(roulette.size()));
		mob.setItemSlot(EquipmentSlot.HEAD, stack);
	}

	public static boolean isGarlandWearer(Mob mob) {
		//? if >26 {
		return mob.is(GARLAND_WEARERS);
		//?} else {
		/*return mob.getType().is(GARLAND_WEARERS);
		 *///?}
	}

	public static @Nullable InteractionResult placeVanillaWildflower(UseOnContext context) {
		return placeVanillaWildflower(context.getItemInHand(), context.getLevel().getBlockState(context.getClickedPos()), context.getClickedPos(), context.getLevel(), context.getPlayer(), context.getHand());
	}

	public static @Nullable InteractionResult placeVanillaWildflower(ItemStack itemInHand, BlockState state, BlockPos pos, Level level, Player player, InteractionHand hand) {
		if (itemInHand.is(Items.PINK_PETALS)
				//? if >26
				|| itemInHand.is(Items.WILDFLOWERS)
		) {
			if (WildflowerItem.canPlaceWildflower(state)) return null;
			return InteractionResult.PASS;
		}
		if (itemInHand.is(CommonItemTags.SHEAR_TOOLS) && !itemInHand.is(WilderFlowersItemTags.SPECIAL_SHEARS)) {
			Block petals = WilderFlowersBlocks.getPetals(state.getBlock());
			if (petals != null && state.is(WilderFlowersBlockTags.WILDFLOWERS)) {
				level.setBlockAndUpdate(pos, petals.withPropertiesOf(state));
				level.gameEvent(player, GameEvent.SHEAR, pos);
				//? if >26
				itemInHand.hurtAndBreak(1, player, hand);
				//? if <26
				//itemInHand.hurtAndBreak(1, player, LivingEntity.getSlotForHand(hand));
				return InteractionResult.SUCCESS;
			}
		}
		return null;
	}
}
