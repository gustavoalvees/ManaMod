package com.zoanei.client.gui;

import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaClient;
import com.zoanei.capability.ManaController;
import com.zoanei.capability.ManaProvider;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class HudMana {

    @SubscribeEvent(priority = EventPriority.NORMAL)
	@SideOnly(Side.CLIENT)
	public void onRenderGameOverlayEvent(RenderGameOverlayEvent event) {
		if (!event.isCancelable() && event.getType() == ElementType.EXPERIENCE) {
			Minecraft mc = Minecraft.getMinecraft();
			EntityPlayer player = mc.player;
	        if (player == null) return;
	
	        IMana manaCap = player.getCapability(ManaProvider.ENTITY_MANA, null);
	        
	        if (manaCap == null) return;
	
	        int mana = ManaClient.clientMana;
	        int maxMana = ManaController.MAX_MANA;
	
	        int width = event.getResolution().getScaledWidth();
	        int height = event.getResolution().getScaledHeight();
	
	        String text = "Mana: " + mana + "/" + maxMana;
	        int textWidth = mc.fontRenderer.getStringWidth(text);
	
	        mc.fontRenderer.drawStringWithShadow(text, (width / 2) - (textWidth / 2), height - 10, 0xFFFFFF);
		}
    }
}
