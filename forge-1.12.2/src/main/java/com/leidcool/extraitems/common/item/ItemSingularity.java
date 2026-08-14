package com.leidcool.extraitems.common.item;

import com.leidcool.extraitems.common.item.base.ItemBase;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;

public class ItemSingularity extends ItemBase {
    public static final List<String> types = new ArrayList<String>();
    public static final List<Integer> bColors = new ArrayList<Integer>();
    public static final List<Integer> fColors = new ArrayList<Integer>();

    public ItemSingularity() {
        super("singularity");
        setHasSubtypes(true);
        setMaxDamage(0);
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        int i = MathHelper.clamp(stack.getMetadata(), 0, Math.max(0, types.size() - 1));
        if (types.isEmpty()) {
            return "item.singularity";
        }
        return "item.singularity_" + types.get(i);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (isInCreativeTab(tab)) {
            for (int i = 0; i < types.size(); i++) {
                items.add(new ItemStack(this, 1, i));
            }
        }
    }

    public void registerSingularity(String type, int fColor, int bColor) {
        types.add(type);
        bColors.add(bColor);
        fColors.add(fColor);
    }
}
