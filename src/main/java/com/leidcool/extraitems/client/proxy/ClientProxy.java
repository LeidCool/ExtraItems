package com.leidcool.extraitems.client.proxy;

import com.leidcool.extraitems.common.item.ModItems;
import com.leidcool.extraitems.common.proxy.CommonProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;


public class ClientProxy extends CommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);

    }


    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        ModItems.registerRender();
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
        super.postInit(event);
    }
}
