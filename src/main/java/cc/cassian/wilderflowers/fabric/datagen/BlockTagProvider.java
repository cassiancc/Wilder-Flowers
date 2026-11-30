//? fabric {
package cc.cassian.wilderflowers.fabric.datagen;

import cc.cassian.asphodel.fabric.datagen.MultiversionedBlockTagsProvider;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.tags.WilderFlowersBlockTags;
//~ if >26 'FabricDataOutput'->'FabricPackOutput'
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class BlockTagProvider extends MultiversionedBlockTagsProvider {
	//~ if >26 'FabricDataOutput'->'FabricPackOutput'
	public BlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {
		//? if >=26.3
		tagBuilder(BlockTags.WASHED_AWAY_BY_FLUIDS).add(WilderFlowersBlocks.CLOVERS.flowerBed()).addOptionalTag(WilderFlowersBlockTags.WILDFLOWERS).addOptionalTag(WilderFlowersBlockTags.FLOWER_PETALS);
	}
}
//?}