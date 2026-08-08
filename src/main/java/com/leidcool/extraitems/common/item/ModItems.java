package com.leidcool.extraitems.common.item;

import com.leidcool.extraitems.client.render.RenderTransparentItem;
import com.leidcool.extraitems.common.item.base.ItemBase;
import com.leidcool.extraitems.common.item.base.ItemBaseWithShadow;
import com.leidcool.extraitems.common.item.base.ItemEternalSingularity;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import fox.spiteful.avaritia.render.CosmicItemRenderer;
import fox.spiteful.avaritia.render.FancyHaloRenderer;
import net.minecraft.item.Item;
import net.minecraftforge.client.MinecraftForgeClient;

public class ModItems {

    public static ItemBaseWithShadow demon_catalyst;
    public static ItemBaseWithShadow heavenly_catalyst;
    public static ItemBaseWithShadow neutron_star;
    public static Item natural_matter;
    public static Item heavenly_matter;
    public static ItemBase cosmic_matter;
    public static ItemBase infinite_matter;
    public static Item adv_core;
    public static Item hyb_core;
    public static Item ult_core;
    public static Item qua_core;
    public static Item spe_core;
    public static Item pro_core;
    public static Item sin_core;
    public static Item adm_core;
    public static Item pho_core;
    public static Item neu_core;
    public static Item bar_core;
    public static Item adr_core;
    public static Item gra_core;
    public static Item kvr_core;
    public static Item original_core;
    public static Item proto_core;
    public static Item fission_core;
    public static Item plasma_core;
    public static Item hyperphysical_core;
    public static Item mineral_myriaril;
    public static Item mineral_adamantit;
    public static Item improved_component;
    public static Item advanced_component;
    public static Item perfect_component;
    public static Item mythical_component;
    public static Item ultima_processor;
    public static Item precious_module;
    public static Item precious_chip;
    public static Item bottle_dragon_essence;
    public static Item bottle_dragon;
    public static Item draconium_circuite;
    public static Item awakened_circuite;
    public static Item haos_circuite;
    public static Item draconium_iridium;
    public static Item awakened_iridium;
    public static Item haos_iridium;
    public static Item draconium_irid_plate;
    public static Item awakened_irid_plate;
    public static Item haos_irid_plate;
    public static Item interplanetary_uranium;
    public static Item fire_crystal;
    public static Item ice_crystal;
    public static Item fire_orb;
    public static Item ice_orb;
    public static Item midgard_petal;
    public static Item asgardian_petal;
    public static Item helheim_petal;
    public static Item helheim_coob;
    public static Item asgard_coob;
    public static Item midgard_coob;
    public static Item rune_infinity;
    public static Item rune_thaum0;
    public static Item rune_thaum1;
    public static Item rune_thaum2;
    public static ItemBaseWithShadow catalyst_light;
    public static ItemBaseWithShadow catalyst_night;
    public static ItemSingularity SINGULARITY;
    public static Item stew_ingot;
    public static Item poseidon_ingot;
    public static Item gefest_ingot;
    public static Item primal_singularity;
    public static Item amorph_singularity;
    public static Item chaos_dust;
    public static Item infinity_drop;
    public static Item red_comb_heart;
    public static Item bee_drop;
    public static Item eternal_singularity;

    public static void register() {

        if (Loader.isModLoaded("Avaritia")) {
            demon_catalyst = new ItemBaseWithShadow("demon_catalyst");
            heavenly_catalyst = new ItemBaseWithShadow("heavenly_catalyst");
            neutron_star = new ItemBaseWithShadow("neutron_star");
            catalyst_light = new ItemBaseWithShadow("catalyst_light");
            catalyst_night = new ItemBaseWithShadow("catalyst_night");
            SINGULARITY = new ItemSingularity();
            eternal_singularity = new ItemEternalSingularity();
            registerSingularities();
        }

        natural_matter = new ItemBase("natural_matter");
        heavenly_matter = new ItemBase("heavenly_matter");
        cosmic_matter = new ItemBase("cosmic_matter");
        infinite_matter = new ItemBase("infinite_matter");

        adv_core = new ItemBase("adv_core");
        hyb_core = new ItemBase("hyb_core");
        ult_core = new ItemBase("ult_core");
        qua_core = new ItemBase("qua_core");
        spe_core = new ItemBase("spe_core");
        pro_core = new ItemBase("pro_core");
        sin_core = new ItemBase("sin_core");
        adm_core = new ItemBase("adm_core");
        pho_core = new ItemBase("pho_core");
        neu_core = new ItemBase("neu_core");
        bar_core = new ItemBase("bar_core");
        adr_core = new ItemBase("adr_core");
        gra_core = new ItemBase("gra_core");
        kvr_core = new ItemBase("kvr_core");
        original_core = new ItemBase("original_core");
        proto_core = new ItemBase("proto_core");
        fission_core = new ItemBase("fission_core");
        plasma_core = new ItemBase("plasma_core");
        hyperphysical_core = new ItemBase("hyperphysical_core");
        mineral_myriaril = new ItemBase("mineral_myriaril");
        mineral_adamantit = new ItemBase("mineral_adamantit");
        improved_component = new ItemBase("improved_component");
        advanced_component = new ItemBase("advanced_component");
        perfect_component = new ItemBase("perfect_component");
        mythical_component = new ItemBase("mythical_component");
        ultima_processor = new ItemBase("ultima_processor");
        precious_module = new ItemBase("precious_module");
        precious_chip = new ItemBase("precious_chip");
        bottle_dragon_essence = new ItemBase("bottle_dragon_essence");
        bottle_dragon = new ItemBase("bottle_dragon");
        draconium_circuite = new ItemBase("draconium_circuite");
        awakened_circuite = new ItemBase("awakened_circuite");
        haos_circuite = new ItemBase("haos_circuite");
        draconium_iridium = new ItemBase("draconium_iridium");
        awakened_iridium = new ItemBase("awakened_iridium");
        haos_iridium = new ItemBase("haos_iridium");
        draconium_irid_plate = new ItemBase("draconium_irid_plate");
        awakened_irid_plate = new ItemBase("awakened_irid_plate");
        haos_irid_plate = new ItemBase("haos_irid_plate");
        interplanetary_uranium = new ItemBase("interplanetary_uranium");
        fire_crystal = new ItemBase("fire_crystal");
        ice_crystal = new ItemBase("ice_crystal");
        fire_orb = new ItemBase("fire_orb");
        ice_orb = new ItemBase("ice_orb");
        midgard_petal = new ItemBase("midgard_petal");
        asgardian_petal = new ItemBase("asgardian_petal");
        helheim_petal = new ItemBase("helheim_petal");
        helheim_coob = new ItemBase("helheim_coob");
        asgard_coob = new ItemBase("asgard_coob");
        midgard_coob = new ItemBase("midgard_coob");
        rune_infinity = new ItemBase("rune_infinity");
        rune_thaum0 = new ItemBase("rune_thaum0");
        rune_thaum1 = new ItemBase("rune_thaum1");
        rune_thaum2 = new ItemBase("rune_thaum2");
        stew_ingot = new ItemBase("stew_ingot");
        poseidon_ingot = new ItemBase("poseidon_ingot");
        gefest_ingot = new ItemBase("gefest_ingot");
        primal_singularity = new ItemBase("primal_singularity");
        amorph_singularity = new ItemBase("amorph_singularity");
        chaos_dust = new ItemBase("chaos_dust");
        infinity_drop = new ItemBase("infinity_drop");
        red_comb_heart = new ItemBase("red_comb_heart");
        bee_drop = new ItemBase("bee_drop");
    }

    private static void registerSingularities() {
        SINGULARITY.registerSingularity("blood", 0x810211, 0x56010b);
        SINGULARITY.registerSingularity("ender", 0x2ccdb1, 0x0b4d42);
        SINGULARITY.registerSingularity("terrastal", 0x61d227, 0x38a600);
        SINGULARITY.registerSingularity("manastal", 0x99dbfd, 0x45a0d9);
        SINGULARITY.registerSingularity("mauftri", 0xffe700, 0xff9e00);
        SINGULARITY.registerSingularity("neutron", 0x3b3b3b, 0x0e0e0e);
        SINGULARITY.registerSingularity("ichorium", 0xd9850b, 0x371202);
        SINGULARITY.registerSingularity("dried_blood", 0xe1e1e1, 0x1b1b1b);
        SINGULARITY.registerSingularity("matter", 0xFC74FD, 0xda66db);
        SINGULARITY.registerSingularity("tenebrae", 0x5b5b5b, 0x4b4b4b);
        SINGULARITY.registerSingularity("netherseed", 0xbe3f4a, 0xa62530);
        SINGULARITY.registerSingularity("snow", 0xeeffff, 0xe6f7f7);
        SINGULARITY.registerSingularity("ice", 0xa7c6fb, 0x99b7e9);
        SINGULARITY.registerSingularity("glowstone", 0xffeb75, 0xe3cf59);
        SINGULARITY.registerSingularity("damaged", 0x934aed, 0x742ccd);
        SINGULARITY.registerSingularity("shadow", 0x555555, 0x484848);
        SINGULARITY.registerSingularity("tern", 0xf9f9f9, 0xf0f0f0);
        SINGULARITY.registerSingularity("pearls", 0x773499, 0x642584);
        SINGULARITY.registerSingularity("legeye", 0x213eff, 0x0020f5);
        SINGULARITY.registerSingularity("icu1", 0x77D2CA, 0x009782);
        SINGULARITY.registerSingularity("icu2", 0x9C849C, 0x6F596F);
        SINGULARITY.registerSingularity("icu3", 0x00D3E2, 0x838C00);
        SINGULARITY.registerSingularity("icu4", 0xC7C7C7, 0x6D6D6D);
        SINGULARITY.registerSingularity("icu5", 0x00A6E2, 0x00678C);
        SINGULARITY.registerSingularity("icu6", 0xD9C2F4, 0x97808D);
        SINGULARITY.registerSingularity("icu7", 0x6ce0fa, 0x45a5dd);
        SINGULARITY.registerSingularity("icu8", 0x474747, 0x323233);
        SINGULARITY.registerSingularity("icu9", 0x409142, 0x245125);
        SINGULARITY.registerSingularity("icu10", 0xFE91C4, 0xF86CAD);
        SINGULARITY.registerSingularity("icu11", 0xC7C7C7, 0xBABABA);
        SINGULARITY.registerSingularity("icu12", 0xE2A7BB, 0xDB93AC);
        SINGULARITY.registerSingularity("icu13", 0x9B9B9B, 0x555555);
        SINGULARITY.registerSingularity("icu14", 0x72451A, 0x3E260F);
        SINGULARITY.registerSingularity("icu15", 0xE2C700, 0x8A7901);
        SINGULARITY.registerSingularity("icu16", 0xF0F0F0, 0xE7E7E7);
        SINGULARITY.registerSingularity("icu17", 0xBC6815, 0x693502);
        SINGULARITY.registerSingularity("coal", 0x363636, 0x2b2b2b);
        SINGULARITY.registerSingularity("mortum", 0x898989, 0x515151);

    }

    @SideOnly(Side.CLIENT)
    public static void registerRender() {
        MinecraftForgeClient.registerItemRenderer(ultima_processor, new RenderTransparentItem());
        MinecraftForgeClient.registerItemRenderer(precious_module, new RenderTransparentItem());
        MinecraftForgeClient.registerItemRenderer(precious_chip, new RenderTransparentItem());
        MinecraftForgeClient.registerItemRenderer(bottle_dragon_essence, new RenderTransparentItem());

        if (Loader.isModLoaded("Avaritia")) {
            MinecraftForgeClient.registerItemRenderer(SINGULARITY, new FancyHaloRenderer());
            MinecraftForgeClient.registerItemRenderer(demon_catalyst, new FancyHaloRenderer());
            MinecraftForgeClient.registerItemRenderer(heavenly_catalyst, new FancyHaloRenderer());
            MinecraftForgeClient.registerItemRenderer(neutron_star, new FancyHaloRenderer());
            MinecraftForgeClient.registerItemRenderer(catalyst_night, new FancyHaloRenderer());
            MinecraftForgeClient.registerItemRenderer(eternal_singularity, new CosmicItemRenderer());
        }
    }

}
