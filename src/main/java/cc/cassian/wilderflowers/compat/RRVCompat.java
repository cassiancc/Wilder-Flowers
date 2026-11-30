//? if >26 {
package cc.cassian.wilderflowers.compat;

import cc.cassian.rrv.api.ReliableRecipeViewerClientPlugin;
import cc.cassian.rrv.api.recipe.ItemView;
import cc.cassian.wilderflowers.registry.WilderFlowersBlocks;
import cc.cassian.wilderflowers.registry.WildflowerSupplier;

public class RRVCompat implements ReliableRecipeViewerClientPlugin {
	@Override
	public void onIntegrationInitialize() {
		for (WildflowerSupplier wildflower : WilderFlowersBlocks.WILDFLOWERS) {
			if (wildflower.flower()) {
				ItemView.addAlias(wildflower.flowerBedItem(), wildflower.petals().orElseThrow().asphodel$identifier().getPath());
			}
		}
	}
}
//?}