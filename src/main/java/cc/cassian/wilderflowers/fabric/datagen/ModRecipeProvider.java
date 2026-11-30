//? fabric {
package cc.cassian.wilderflowers.fabric.datagen;


import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WildflowerSupplier;
//~ if >26 'FabricDataOutput'->'FabricPackOutput'
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
//~ if >26.1 'criterion' -> 'triggers' {
import net.minecraft.advancements.triggers.PlayerTrigger;
//~}
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
//? if >26.1 {
import net.minecraft.tags.BlockItemTags;
//?}
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import static net.minecraft.data.recipes.ShapedRecipeBuilder.shaped;
import static net.minecraft.data.recipes.ShapelessRecipeBuilder.shapeless;

@SuppressWarnings("all")
public class ModRecipeProvider extends FabricRecipeProvider {


	//~ if >26 'FabricDataOutput'->'FabricPackOutput'
	public ModRecipeProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
	}

	//? if >26.2 {
	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> bootstrapContext, BootstrapContext<Advancement> bootstrapContext1) {
		return new RecipeProvider(bootstrapContext, bootstrapContext1) {
			//?} else if >26 {

			/*@Override
			protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
				return new RecipeProvider(registries, output) {
			*///?}
			@Override
			public void buildRecipes(
					//? if <26
					//RecipeOutput output
			) {
				for (WildflowerSupplier wildflower : WilderFlowersBlocks.WILDFLOWERS) {
					if (wildflower.garland().isPresent()) {
						shaped(RecipeCategory.DECORATIONS, wildflower.garland().get(), 3).define('#', wildflower.flowerBed()).pattern("###").unlockedBy(getHasName(wildflower.flowerBed()), has(wildflower.flowerBed())).save(output);
					}
				}
				//~ if <26.2 'Items.DYE.pink()'->'Items.PINK_DYE'
				dyeFromWildflowers(Items.DYE.pink(), WilderFlowersBlocks.HOPEFUL_WILDFLOWERS.flowerBed(), output);
				//~ if <26.2 'Items.DYE.purple()'->'Items.PURPLE_DYE'
				dyeFromWildflowers(Items.DYE.purple(), WilderFlowersBlocks.MOODY_WILDFLOWERS.flowerBed(), output);
				//~ if <26.2 'Items.DYE.yellow()'->'Items.YELLOW_DYE'
				dyeFromWildflowers(Items.DYE.yellow(), WilderFlowersBlocks.CHEERY_WILDFLOWERS.flowerBed(), output);
			}

	private void dyeFromWildflowers(Item dye, Block flower, RecipeOutput output) {
		shapeless(RecipeCategory.MISC, dye).requires(flower).unlockedBy(getHasName(flower), has(flower)).save(output, "%s_from_%s".formatted(dye.asphodel$identifier().getPath(), flower.asphodel$identifier().getPath()));
	}
	//? if >26 {
		};
	}
	//?}

	@Override
	public String getName() {
		return "Recipes";
	}
}
//?}