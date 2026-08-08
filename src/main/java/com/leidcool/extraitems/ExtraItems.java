package com.leidcool.extraitems;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import com.leidcool.extraitems.common.proxy.CommonProxy;

import static com.leidcool.extraitems.ExtraItems.*;

@Mod(modid = MOD_ID, dependencies = MOD_DEPENDENCIES, version = MOD_VERSION, name = MOD_NAME)
public class ExtraItems {
    public static final String MOD_ID = "extraitems";
    public static final String MOD_NAME = "ExtraItems";
    public static final String MOD_VERSION = "1.0.0";
    public static final String MOD_DEPENDENCIES = "required-after:Avaritia;";

    @Mod.Instance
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
