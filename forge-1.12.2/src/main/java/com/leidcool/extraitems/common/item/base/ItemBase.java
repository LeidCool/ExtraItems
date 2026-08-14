package com.leidcool.extraitems.common.item.base;

import com.leidcool.extraitems.CreativeTab;
import com.leidcool.extraitems.ExtraItems;
import net.minecraft.item.Item;

public class ItemBase extends Item {

    public ItemBase(String id) {
        setRegistryName(ExtraItems.MOD_ID, id);
        setTranslationKey(ExtraItems.MOD_ID + "." + id);
        setCreativeTab(CreativeTab.INSTANCE);
    }
}
