package com.zoanei.events;

import com.zoanei.CommonProxy;
import com.zoanei.client.blocks.BlockAltar;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

public class registerHandler {
	
	@SubscribeEvent
	public static void registerBlocks(final RegistryEvent.Register<Block> event) {
	    event.getRegistry().register(CommonProxy.altarBlock); 
	}

	@SubscribeEvent
	public static void registerItemBlocks(final RegistryEvent.Register<Item> event) {
	    ItemBlock itemBlock = new ItemBlock(CommonProxy.altarBlock);
	    itemBlock.setRegistryName(CommonProxy.altarBlock.getRegistryName());
	    event.getRegistry().register(itemBlock);
	}

}
