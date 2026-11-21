package cc.cassian.wilderflowers.tags;

import cc.cassian.wilderflowers.WilderFlowers;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class WilderFlowersBlockTags {
	public static final TagKey<Block> FLOWER_PETALS = blockTag("flower_petals");
	public static final TagKey<Block> WILDFLOWERS = blockTag("wildflowers");

	private static TagKey<Block> blockTag(String name) {
		return TagKey.create(Registries.BLOCK, WilderFlowers.id(name));
	}
}
