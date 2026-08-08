package com.leidcool.extraitems.common.block;

import com.leidcool.extraitems.CreativeTab;
import com.leidcool.extraitems.ExtraItems;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;


public class BlockBase extends Block {
    public BlockBase(String id, Material material, float hardness, SoundType soundType) {
        super(material);
        setBlockName(id);
        setBlockTextureName(ExtraItems.MOD_ID + ":" + id);
        setHardness(hardness);
        setCreativeTab(CreativeTab.INSTANCE);
        setStepSound(soundType);
        GameRegistry.registerBlock(this, id);
    }

}
