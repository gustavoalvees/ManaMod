package com.zoanei;

import com.zoanei.capability.CapabilityHandler;
import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaController;
import com.zoanei.capability.ManaRegister;
import com.zoanei.events.killHandler;
import com.zoanei.events.registerHandler;
import com.zoanei.events.tickHandler;
import com.zoanei.network.NetworkHandler;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

@Mod(modid = Main.MODID, name = Main.NAME, version = Main.VERSION)
public class Main {
    public static final String MODID = "zoanei";
    public static final String NAME = "Zoanei Mod Mana";
    public static final String VERSION = "1.0.0";

    @SidedProxy(clientSide = "com.zoanei.ClientProxy", serverSide = "com.zoanei.CommonProxy")
    public static CommonProxy proxy;
    
    
    @SuppressWarnings("deprecation")
	@Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        NetworkHandler.registerMessages(); 
        MinecraftForge.EVENT_BUS.register(new CapabilityHandler());
        CapabilityManager.INSTANCE.register(IMana.class, new ManaRegister(), ManaController.class);
        MinecraftForge.EVENT_BUS.register(new tickHandler());
        MinecraftForge.EVENT_BUS.register(new killHandler());
        MinecraftForge.EVENT_BUS.register(new registerHandler());
        
        CommonProxy proxy = new CommonProxy();
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void serverLoad(FMLServerStartingEvent event) {
        proxy.serverLoad(event);
    }
}
