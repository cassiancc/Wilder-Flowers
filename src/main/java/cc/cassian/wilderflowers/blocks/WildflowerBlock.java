package cc.cassian.wilderflowers.blocks;

public class WildflowerBlock
    //? if >1.21.2 {
    extends net.minecraft.world.level.block.FlowerBedBlock {
    //?} else {
    /*extends PinkPetalsBlock {
    *///?}

    public WildflowerBlock(Properties properties) {
        super(properties
                //? if >=26.3
                , 3
        );
    }

}
