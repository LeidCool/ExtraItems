package com.leidcool.extraitems;

import com.leidcool.extraitems.common.block.ModBlocks;
import com.leidcool.extraitems.common.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

@Mod.EventBusSubscriber(modid = ExtraItems.MOD_ID)
public class RegistryHandler {

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        IForgeRegistry<Block> registry = event.getRegistry();
        registry.register(ModBlocks.midgard_wood);
        registry.register(ModBlocks.asgard_wood);
        registry.register(ModBlocks.helheim_wood);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        IForgeRegistry<Item> registry = event.getRegistry();

        registerIfPresent(registry, ModItems.demon_catalyst);
        registerIfPresent(registry, ModItems.heavenly_catalyst);
        registerIfPresent(registry, ModItems.neutron_star);
        registerIfPresent(registry, ModItems.catalyst_light);
        registerIfPresent(registry, ModItems.catalyst_night);
        registerIfPresent(registry, ModItems.SINGULARITY);

        registerIfPresent(registry, ModItems.natural_matter);
        registerIfPresent(registry, ModItems.heavenly_matter);
        registerIfPresent(registry, ModItems.cosmic_matter);
        registerIfPresent(registry, ModItems.infinite_matter);
        registerIfPresent(registry, ModItems.adv_core);
        registerIfPresent(registry, ModItems.hyb_core);
        registerIfPresent(registry, ModItems.ult_core);
        registerIfPresent(registry, ModItems.qua_core);
        registerIfPresent(registry, ModItems.spe_core);
        registerIfPresent(registry, ModItems.pro_core);
        registerIfPresent(registry, ModItems.sin_core);
        registerIfPresent(registry, ModItems.adm_core);
        registerIfPresent(registry, ModItems.pho_core);
        registerIfPresent(registry, ModItems.neu_core);
        registerIfPresent(registry, ModItems.bar_core);
        registerIfPresent(registry, ModItems.adr_core);
        registerIfPresent(registry, ModItems.gra_core);
        registerIfPresent(registry, ModItems.kvr_core);
        registerIfPresent(registry, ModItems.original_core);
        registerIfPresent(registry, ModItems.proto_core);
        registerIfPresent(registry, ModItems.fission_core);
        registerIfPresent(registry, ModItems.plasma_core);
        registerIfPresent(registry, ModItems.hyperphysical_core);
        registerIfPresent(registry, ModItems.mineral_myriaril);
        registerIfPresent(registry, ModItems.mineral_adamantit);
        registerIfPresent(registry, ModItems.improved_component);
        registerIfPresent(registry, ModItems.advanced_component);
        registerIfPresent(registry, ModItems.perfect_component);
        registerIfPresent(registry, ModItems.mythical_component);
        registerIfPresent(registry, ModItems.ultima_processor);
        registerIfPresent(registry, ModItems.precious_module);
        registerIfPresent(registry, ModItems.precious_chip);
        registerIfPresent(registry, ModItems.bottle_dragon_essence);
        registerIfPresent(registry, ModItems.bottle_dragon);
        registerIfPresent(registry, ModItems.draconium_circuite);
        registerIfPresent(registry, ModItems.awakened_circuite);
        registerIfPresent(registry, ModItems.haos_circuite);
        registerIfPresent(registry, ModItems.draconium_iridium);
        registerIfPresent(registry, ModItems.awakened_iridium);
        registerIfPresent(registry, ModItems.haos_iridium);
        registerIfPresent(registry, ModItems.draconium_irid_plate);
        registerIfPresent(registry, ModItems.awakened_irid_plate);
        registerIfPresent(registry, ModItems.haos_irid_plate);
        registerIfPresent(registry, ModItems.interplanetary_uranium);
        registerIfPresent(registry, ModItems.fire_crystal);
        registerIfPresent(registry, ModItems.ice_crystal);
        registerIfPresent(registry, ModItems.fire_orb);
        registerIfPresent(registry, ModItems.ice_orb);
        registerIfPresent(registry, ModItems.midgard_petal);
        registerIfPresent(registry, ModItems.asgardian_petal);
        registerIfPresent(registry, ModItems.helheim_petal);
        registerIfPresent(registry, ModItems.helheim_coob);
        registerIfPresent(registry, ModItems.asgard_coob);
        registerIfPresent(registry, ModItems.midgard_coob);
        registerIfPresent(registry, ModItems.rune_infinity);
        registerIfPresent(registry, ModItems.rune_thaum0);
        registerIfPresent(registry, ModItems.rune_thaum1);
        registerIfPresent(registry, ModItems.rune_thaum2);
        registerIfPresent(registry, ModItems.stew_ingot);
        registerIfPresent(registry, ModItems.poseidon_ingot);
        registerIfPresent(registry, ModItems.gefest_ingot);
        registerIfPresent(registry, ModItems.primal_singularity);
        registerIfPresent(registry, ModItems.amorph_singularity);
        registerIfPresent(registry, ModItems.chaos_dust);
        registerIfPresent(registry, ModItems.infinity_drop);
        registerIfPresent(registry, ModItems.red_comb_heart);
        registerIfPresent(registry, ModItems.bee_drop);

        registerItemBlock(registry, ModBlocks.midgard_wood);
        registerItemBlock(registry, ModBlocks.asgard_wood);
        registerItemBlock(registry, ModBlocks.helheim_wood);
    }

    private static void registerIfPresent(IForgeRegistry<Item> registry, Item item) {
        if (item != null) {
            registry.register(item);
        }
    }

    private static void registerItemBlock(IForgeRegistry<Item> registry, Block block) {
        ItemBlock itemBlock = new ItemBlock(block);
        itemBlock.setRegistryName(block.getRegistryName());
        registry.register(itemBlock);
    }
}

