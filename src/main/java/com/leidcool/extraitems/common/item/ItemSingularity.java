package com.leidcool.extraitems.common.item;

import com.leidcool.extraitems.common.item.base.ItemBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fox.spiteful.avaritia.items.ItemResource;
import fox.spiteful.avaritia.items.LudicrousItems;
import fox.spiteful.avaritia.render.IHaloRenderItem;
import com.leidcool.extraitems.ExtraItems;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;

import java.util.ArrayList;
import java.util.List;

public class ItemSingularity extends ItemBase implements IHaloRenderItem {
    public static final List<String> types = new ArrayList<String>();
    public static final List<Integer> bColors = new ArrayList<Integer>();
    public static final List<Integer> fColors = new ArrayList<Integer>();

    public static IIcon background;
    public static IIcon foreground;

    public ItemSingularity() {
        super("singularity");
        setHasSubtypes(true);
        setMaxDamage(0);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(ItemStack stack, int renderPass) {
        return renderPass == 0 ? bColors.get(stack.getItemDamage() % bColors.size()) : fColors.get(stack.getItemDamage() % fColors.size());
    }

    @Override
    public String getUnlocalizedName(ItemStack stack) {
        int i = MathHelper.clamp_int(stack.getItemDamage(), 0, types.size() - 1);
        return "item.singularity_" + types.get(i);
    }

    @Override
    @SuppressWarnings("unchecked")
    public void getSubItems(Item item, CreativeTabs tab, List list) {
        for (int i = 0; i < types.size(); i++) {
            list.add(new ItemStack(item, 1, i));
        }
    }

    @Override
    public void registerIcons(IIconRegister iconRegister) {
        background = iconRegister.registerIcon(ExtraItems.MOD_ID + ":" + "singularity_background");
        foreground = iconRegister.registerIcon(ExtraItems.MOD_ID + ":" + "singularity_foreground");
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(ItemStack stack, int pass) {
        if (pass == 0) return background;
        return foreground;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public boolean requiresMultipleRenderPasses() {
        return true;
    }

    public void registerSingularity(String type, int fColor, int bColor) {
        types.add(type);
        bColors.add(bColor);
        fColors.add(fColor);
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
