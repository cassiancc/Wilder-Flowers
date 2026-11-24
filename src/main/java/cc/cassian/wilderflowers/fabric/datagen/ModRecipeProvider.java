//? fabric {
package cc.cassian.wilderflowers.fabric.datagen;


import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WildflowerSupplier;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.fabricmc.fabric.impl.resource.conditions.conditions.AllModsLoadedResourceCondition;
//~ if >26.1 'criterion' -> 'triggers' {
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.triggers.PlayerTrigger;
//~}
//~ if >26.1 'cc.cassian.asphodel.tags' -> 'net.minecraft.tags' {
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockItemTagId;
//~}
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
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
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@SuppressWarnings("all")
public class ModRecipeProvider extends FabricRecipeProvider {


	public ModRecipeProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
		super(packOutput, registriesFuture);
	}

	//? if >26.2 {
	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> bootstrapContext, BootstrapContext<Advancement> bootstrapContext1) {
		return new RecipeProvider(bootstrapContext, bootstrapContext1) {
			//?} else {

			/*@Override
			protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
				return new RecipeProvider(registries, output) {
			*///?}
			@Override
			public void buildRecipes() {
				for (WildflowerSupplier wildflower : WilderFlowersBlocks.WILDFLOWERS) {
					if (wildflower.garland().isPresent()) {
						shaped(RecipeCategory.DECORATIONS, wildflower.garland().get(), 3).define('#', wildflower.flowerBed()).pattern("###").unlockedBy(getHasName(wildflower.flowerBed()), has(wildflower.flowerBed())).save(output);
					}
				}
				Block hopeful = WilderFlowersBlocks.HOPEFUL_WILDFLOWERS.flowerBed();
				//~ if <26.2 'Items.DYE.pink()'->'Items.PINK_DYE'
				shapeless(RecipeCategory.MISC, Items.DYE.pink()).requires(hopeful).unlockedBy(getHasName(hopeful), has(hopeful)).save(output, "pink_dye_from_hopeful_wildflowers");
				Block moody = WilderFlowersBlocks.MOODY_WILDFLOWERS.flowerBed();
				//~ if <26.2 'Items.DYE.purple()'->'Items.PURPLE_DYE'
				shapeless(RecipeCategory.MISC, Items.DYE.purple()).requires(moody).unlockedBy(getHasName(moody), has(moody)).save(output, "purple_dye_from_moody_wildflowers");
			}
		};
	}

	@Override
	public String getName() {
		return "Recipes";
	}
}
//?}