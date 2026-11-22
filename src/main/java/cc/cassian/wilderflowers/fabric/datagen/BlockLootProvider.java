//? fabric {
package cc.cassian.wilderflowers.fabric.datagen;

import cc.cassian.wilderflowers.blocks.FlowerPetalsBlock;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WildflowerSupplier;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

@NullMarked
public class BlockLootProvider extends FabricBlockLootSubProvider {
	public BlockLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	@Override
	public void generate() {
		for (WildflowerSupplier wildflower : WilderFlowersBlocks.WILDFLOWERS) {
			if (wildflower.flower()) {
				if (!isVanilla(wildflower))
					this.add(wildflower.flowerBed(), this.createSegmentedBlockDrops(wildflower.flowerBed()));
				FlowerPetalsBlock petals = wildflower.petals().orElseThrow();
				this.add(petals, this.createSegmentedBlockDrops(petals));
			}
			dropPottedContents(wildflower.pottedBlock());
			wildflower.garland().ifPresent(this::dropSelf);
		}
	}

	private static boolean isVanilla(WildflowerSupplier wildflower) {
		return wildflower.flowerBed().asphodel$identifier().getNamespace().equals(Identifier.DEFAULT_NAMESPACE);
	}
}
//?}