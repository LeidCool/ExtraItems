package com.leidcool.extraitems.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class ModBlocks {
    public static Block midgard_wood;
    public static Block asgard_wood;
    public static Block helheim_wood;

    public static void register() {
        midgard_wood = new BlockBase("midgard_wood", Material.wood, 2.0F, Block.soundTypeWood);
        asgard_wood = new BlockBase("asgard_wood", Material.wood, 2.0F, Block.soundTypeWood);
        helheim_wood = new BlockBase("helheim_wood", Material.wood, 2.0F, Block.soundTypeWood);

    }

}
