package com.zoanei.events;

import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaController;
import com.zoanei.capability.ManaProvider;
import com.zoanei.network.NetworkHandler;
import com.zoanei.network.PacketManaSync;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class tickHandler {

    private int tickCounter = 0;
    private int MANA_TICK = 1;
    @SubscribeEvent
    public void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            return;
        }

        tickCounter++;
        if (tickCounter < 100) return;
        tickCounter = 0;

        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) return;

        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (player.isDead) continue;

            IMana mana = player.getCapability(ManaProvider.ENTITY_MANA, null);
            if (mana != null && mana.getMana() < ManaController.MAX_MANA) {
                mana.addMana(MANA_TICK);
                NetworkHandler.sendTo(new PacketManaSync(mana.getMana()), player); 
            }
        }
    }
}
