package com.leidcool.extraitems.client;

import com.leidcool.extraitems.ExtraItems;
import com.leidcool.extraitems.common.block.ModBlocks;
import com.leidcool.extraitems.common.item.ItemSingularity;
import com.leidcool.extraitems.common.item.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = ExtraItems.MOD_ID, value = Side.CLIENT)
public class ClientRegistryHandler {

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        registerItemModel(ModItems.demon_catalyst);
        registerItemModel(ModItems.heavenly_catalyst);
        registerItemModel(ModItems.neutron_star);
        registerItemModel(ModItems.catalyst_light);
        registerItemModel(ModItems.catalyst_night);

        if (ModItems.SINGULARITY != null) {
            for (int i = 0; i < ItemSingularity.types.size(); i++) {
                ModelLoader.setCustomModelResourceLocation(
                        ModItems.SINGULARITY,
                        i,
                        new ModelResourceLocation(ExtraItems.MOD_ID + ":singularity", "inventory")
                );
            }
        }

        registerItemModel(ModItems.natural_matter);
        registerItemModel(ModItems.heavenly_matter);
        registerItemModel(ModItems.cosmic_matter);
        registerItemModel(ModItems.infinite_matter);
        registerItemModel(ModItems.adv_core);
        registerItemModel(ModItems.hyb_core);
        registerItemModel(ModItems.ult_core);
        registerItemModel(ModItems.qua_core);
        registerItemModel(ModItems.spe_core);
        registerItemModel(ModItems.pro_core);
        registerItemModel(ModItems.sin_core);
        registerItemModel(ModItems.adm_core);
        registerItemModel(ModItems.pho_core);
        registerItemModel(ModItems.neu_core);
        registerItemModel(ModItems.bar_core);
        registerItemModel(ModItems.adr_core);
        registerItemModel(ModItems.gra_core);
        registerItemModel(ModItems.kvr_core);
        registerItemModel(ModItems.original_core);
        registerItemModel(ModItems.proto_core);
        registerItemModel(ModItems.fission_core);
        registerItemModel(ModItems.plasma_core);
        registerItemModel(ModItems.hyperphysical_core);
        registerItemModel(ModItems.mineral_myriaril);
        registerItemModel(ModItems.mineral_adamantit);
        registerItemModel(ModItems.improved_component);
        registerItemModel(ModItems.advanced_component);
        registerItemModel(ModItems.perfect_component);
        registerItemModel(ModItems.mythical_component);
        registerItemModel(ModItems.ultima_processor);
        registerItemModel(ModItems.precious_module);
        registerItemModel(ModItems.precious_chip);
        registerItemModel(ModItems.bottle_dragon_essence);
        registerItemModel(ModItems.bottle_dragon);
        registerItemModel(ModItems.draconium_circuite);
        registerItemModel(ModItems.awakened_circuite);
        registerItemModel(ModItems.haos_circuite);
        registerItemModel(ModItems.draconium_iridium);
        registerItemModel(ModItems.awakened_iridium);
        registerItemModel(ModItems.haos_iridium);
        registerItemModel(ModItems.draconium_irid_plate);
        registerItemModel(ModItems.awakened_irid_plate);
        registerItemModel(ModItems.haos_irid_plate);
        registerItemModel(ModItems.interplanetary_uranium);
        registerItemModel(ModItems.fire_crystal);
        registerItemModel(ModItems.ice_crystal);
        registerItemModel(ModItems.fire_orb);
        registerItemModel(ModItems.ice_orb);
        registerItemModel(ModItems.midgard_petal);
        registerItemModel(ModItems.asgardian_petal);
        registerItemModel(ModItems.helheim_petal);
        registerItemModel(ModItems.helheim_coob);
        registerItemModel(ModItems.asgard_coob);
        registerItemModel(ModItems.midgard_coob);
        registerItemModel(ModItems.rune_infinity);
        registerItemModel(ModItems.rune_thaum0);
        registerItemModel(ModItems.rune_thaum1);
        registerItemModel(ModItems.rune_thaum2);
        registerItemModel(ModItems.stew_ingot);
        registerItemModel(ModItems.poseidon_ingot);
        registerItemModel(ModItems.gefest_ingot);
        registerItemModel(ModItems.primal_singularity);
        registerItemModel(ModItems.amorph_singularity);
        registerItemModel(ModItems.chaos_dust);
        registerItemModel(ModItems.infinity_drop);
        registerItemModel(ModItems.red_comb_heart);
        registerItemModel(ModItems.bee_drop);

        registerItemModel(Item.getItemFromBlock(ModBlocks.midgard_wood));
        registerItemModel(Item.getItemFromBlock(ModBlocks.asgard_wood));
        registerItemModel(Item.getItemFromBlock(ModBlocks.helheim_wood));
    }

    private static void registerItemModel(Item item) {
        if (item != null && item.getRegistryName() != null) {
            ModelLoader.setCustomModelResourceLocation(
                    item,
                    0,
                    new ModelResourceLocation(item.getRegistryName(), "inventory")
            );
        }
    }
}
