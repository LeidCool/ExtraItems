package com.leidcool.extraitems.client.color;

import com.leidcool.extraitems.common.item.ItemSingularity;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraft.item.ItemStack;

public class SingularityItemColor implements IItemColor {

    @Override
    public int colorMultiplier(ItemStack stack, int tintIndex) {
        if (ItemSingularity.bColors.isEmpty() || ItemSingularity.fColors.isEmpty()) {
            return 0xFFFFFF;
        }
        int meta = stack.getMetadata() % ItemSingularity.bColors.size();
        return tintIndex == 0
                ? ItemSingularity.bColors.get(meta)
                : ItemSingularity.fColors.get(meta % ItemSingularity.fColors.size());
    }
}
