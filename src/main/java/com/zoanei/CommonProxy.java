package com.zoanei;

import com.zoanei.client.blocks.BlockAltar;
import com.zoanei.client.blocks.TileEntityAltar;
import com.zoanei.client.commands.CommandMana;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class CommonProxy {
   
    
	public static Block altarBlock;

	public void preInit(FMLPreInitializationEvent event) {
	    altarBlock = new BlockAltar(); 
	}


    public void init(FMLInitializationEvent event) {
    	GameRegistry.registerTileEntity(TileEntityAltar.class, new ResourceLocation(Main.MODID, "altar"));
    }

    public void postInit(FMLPostInitializationEvent event) {}

    public void serverLoad(FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandMana());
    }
}
