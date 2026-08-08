package com.leidcool.extraitems.common.item.base;

import com.leidcool.extraitems.CreativeTab;
import cpw.mods.fml.common.registry.GameRegistry;
import com.leidcool.extraitems.ExtraItems;
import net.minecraft.item.Item;


public class ItemBase extends Item {

    public ItemBase(String id) {
        setUnlocalizedName(id);
        setTextureName(ExtraItems.MOD_ID + ":" + id);
        setCreativeTab(CreativeTab.INSTANCE);

        GameRegistry.registerItem(this, id);
    }
}
