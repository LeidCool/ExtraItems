package com.leidcool.extraitems.common.item.base;

import com.leidcool.extraitems.CreativeTab;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fox.spiteful.avaritia.items.ItemResource;
import fox.spiteful.avaritia.items.LudicrousItems;
import fox.spiteful.avaritia.render.IHaloRenderItem;
import com.leidcool.extraitems.ExtraItems;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;



public class ItemBaseWithShadow extends Item implements IHaloRenderItem {

    public ItemBaseWithShadow(String id) {
        setUnlocalizedName(id);
        setTextureName(ExtraItems.MOD_ID + ":" + id);
        setCreativeTab(CreativeTab.INSTANCE);

        GameRegistry.registerItem(this, id);
    }

    @SideOnly(Side.CLIENT)
    public boolean drawHalo(ItemStack stack) {
        return true;
    }

    @SideOnly(Side.CLIENT)
    public IIcon getHaloTexture(ItemStack stack) {
        return ((ItemResource) LudicrousItems.resource).halo[0];
    }

    @SideOnly(Side.CLIENT)
    public int getHaloSize(ItemStack stack) {
        return 8;
    }

    @SideOnly(Side.CLIENT)
    public boolean drawPulseEffect(ItemStack stack) {
        return false;
    }

    @SideOnly(Side.CLIENT)
    public int getHaloColour(ItemStack stack) {
        return -16777216;
    }
}
