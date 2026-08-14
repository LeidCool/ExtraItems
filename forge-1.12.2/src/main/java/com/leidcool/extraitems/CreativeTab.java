package com.leidcool.extraitems;

import com.leidcool.extraitems.common.block.ModBlocks;
import com.leidcool.extraitems.common.item.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class CreativeTab extends CreativeTabs {
    public static final CreativeTab INSTANCE = new CreativeTab();

    public CreativeTab() {
        super(ExtraItems.MOD_ID);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public ItemStack createIcon() {
        return new ItemStack(ModItems.infinite_matter);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void displayAllRelevantItems(NonNullList<ItemStack> list) {
        add(list, ModItems.demon_catalyst);
        add(list, ModItems.heavenly_catalyst);
        add(list, ModItems.neutron_star);
        add(list, ModItems.catalyst_light);
        add(list, ModItems.catalyst_night);
        add(list, ModItems.SINGULARITY);

        add(list, ModItems.natural_matter);
        add(list, ModItems.heavenly_matter);
        add(list, ModItems.cosmic_matter);
        add(list, ModItems.infinite_matter);

        add(list, ModItems.adv_core);
        add(list, ModItems.hyb_core);
        add(list, ModItems.ult_core);
        add(list, ModItems.qua_core);
        add(list, ModItems.spe_core);
        add(list, ModItems.pro_core);
        add(list, ModItems.sin_core);
        add(list, ModItems.adm_core);
        add(list, ModItems.pho_core);
        add(list, ModItems.neu_core);
        add(list, ModItems.bar_core);
        add(list, ModItems.adr_core);
        add(list, ModItems.gra_core);
        add(list, ModItems.kvr_core);
        add(list, ModItems.original_core);
        add(list, ModItems.proto_core);
        add(list, ModItems.fission_core);
        add(list, ModItems.plasma_core);
        add(list, ModItems.hyperphysical_core);

        add(list, ModItems.mineral_myriaril);
        add(list, ModItems.mineral_adamantit);
        add(list, ModItems.improved_component);
        add(list, ModItems.advanced_component);
        add(list, ModItems.perfect_component);
        add(list, ModItems.mythical_component);
        add(list, ModItems.ultima_processor);
        add(list, ModItems.precious_module);
        add(list, ModItems.precious_chip);
        add(list, ModItems.bottle_dragon_essence);
        add(list, ModItems.bottle_dragon);

        add(list, ModItems.draconium_circuite);
        add(list, ModItems.awakened_circuite);
        add(list, ModItems.haos_circuite);
        add(list, ModItems.draconium_iridium);
        add(list, ModItems.awakened_iridium);
        add(list, ModItems.haos_iridium);
        add(list, ModItems.draconium_irid_plate);
        add(list, ModItems.awakened_irid_plate);
        add(list, ModItems.haos_irid_plate);

        add(list, ModItems.interplanetary_uranium);
        add(list, ModItems.fire_crystal);
        add(list, ModItems.ice_crystal);
        add(list, ModItems.fire_orb);
        add(list, ModItems.ice_orb);
        add(list, ModItems.midgard_petal);
        add(list, ModItems.asgardian_petal);
        add(list, ModItems.helheim_petal);
        add(list, ModItems.helheim_coob);
        add(list, ModItems.asgard_coob);
        add(list, ModItems.midgard_coob);

        add(list, ModItems.rune_infinity);
        add(list, ModItems.rune_thaum0);
        add(list, ModItems.rune_thaum1);
        add(list, ModItems.rune_thaum2);
        add(list, ModItems.stew_ingot);
        add(list, ModItems.poseidon_ingot);
        add(list, ModItems.gefest_ingot);
        add(list, ModItems.primal_singularity);
        add(list, ModItems.amorph_singularity);
        add(list, ModItems.chaos_dust);
        add(list, ModItems.infinity_drop);
        add(list, ModItems.red_comb_heart);
        add(list, ModItems.bee_drop);

        add(list, Item.getItemFromBlock(ModBlocks.midgard_wood));
        add(list, Item.getItemFromBlock(ModBlocks.asgard_wood));
        add(list, Item.getItemFromBlock(ModBlocks.helheim_wood));
    }

    @SideOnly(Side.CLIENT)
    private void add(NonNullList<ItemStack> list, Item item) {
        if (item != null) {
            item.getSubItems(this, list);
        }
    }
}
