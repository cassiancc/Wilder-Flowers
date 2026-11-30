package cc.cassian.wilderflowers.client;

//? if >26 {
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
//?} else {
/*import cc.cassian.wilderflowers.WilderFlowers;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.world.level.BlockAndTintGetter;
*///?}
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class WilderFlowersClient {
    //? if >26 {
    public static List<BlockTintSource> getColor() {
        return List.of(BlockTintSources.constant(-1),BlockTintSources.constant(-1), new BlockTintSource() {
            @Override
            public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
                return BiomeColors.getAverageGrassColor(level, pos);
            }

            @Override
            public int color(BlockState state) {
                return 9551193;
            }
        });
    }
    //?} else {
	/*public static int getColor(BlockState state, BlockAndTintGetter blockAndTintGetter, BlockPos blockPos, int tintIndex) {
		if (tintIndex ==0) return -1;
		if (blockAndTintGetter == null || blockPos == null) {
			return 9551193;
		}
		return BiomeColors.getAverageGrassColor(blockAndTintGetter, blockPos);
	}

	public static ModelResourceLocation locateModel(String s) {
		return new ModelResourceLocation(WilderFlowers.id(s), "standalone");
	}
    *///?}
}
