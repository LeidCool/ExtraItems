package com.leidcool.extraitems;

import com.leidcool.extraitems.common.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = ExtraItems.MOD_ID, name = ExtraItems.MOD_NAME, version = ExtraItems.MOD_VERSION, dependencies = ExtraItems.MOD_DEPENDENCIES)
public class ExtraItems {
    public static final String MOD_ID = "extraitems";
    public static final String MOD_NAME = "ExtraItems";
    public static final String MOD_VERSION = "1.0.0";
    public static final String MOD_DEPENDENCIES = "required-after:avaritia;";

    @Mod.Instance(MOD_ID)
    public static ExtraItems instance;

    @SidedProxy(
            clientSide = "com.leidcool.extraitems.client.proxy.ClientProxy",
            serverSide = "com.leidcool.extraitems.common.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
