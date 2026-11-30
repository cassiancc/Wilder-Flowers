//? fabric {
package cc.cassian.wilderflowers.fabric.datagen;

import cc.cassian.asphodel.fabric.datagen.MultiversionedBlockTagsProvider;
import cc.cassian.asphodel.fabric.datagen.MultiversionedItemTagsProvider;
import cc.cassian.asphodel.util.CommonUtils;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.tags.WilderFlowersItemTags;
//~ if >26 'FabricDataOutput'->'FabricPackOutput'
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class ItemTagProvider extends MultiversionedItemTagsProvider {
	//~ if >26 'FabricDataOutput'->'FabricPackOutput'
	public ItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		tagBuilder(WilderFlowersItemTags.SPECIAL_SHEARS).addOptional(CommonUtils.id("tiny_flowers", "florists_shears"));
	}
}
//?}