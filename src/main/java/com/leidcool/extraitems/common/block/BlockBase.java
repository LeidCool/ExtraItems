package com.leidcool.extraitems.common.block;

import com.leidcool.extraitems.CreativeTab;
import com.leidcool.extraitems.ExtraItems;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockBase extends Block {

    public BlockBase(String id, Material material, float hardness, SoundType soundType) {
        super(material);
        setRegistryName(ExtraItems.MOD_ID, id);
        setTranslationKey(ExtraItems.MOD_ID + "." + id);
        setHardness(hardness);
        setCreativeTab(CreativeTab.INSTANCE);
        setSoundType(soundType);
    }
}
