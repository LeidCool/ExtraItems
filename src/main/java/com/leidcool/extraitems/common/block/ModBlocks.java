package com.leidcool.extraitems.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class ModBlocks {
    public static Block midgard_wood;
    public static Block asgard_wood;
    public static Block helheim_wood;

    public static void init() {
        midgard_wood = new BlockBase("midgard_wood", Material.WOOD, 2.0F, SoundType.WOOD);
        asgard_wood = new BlockBase("asgard_wood", Material.WOOD, 2.0F, SoundType.WOOD);
        helheim_wood = new BlockBase("helheim_wood", Material.WOOD, 2.0F, SoundType.WOOD);
    }
}
