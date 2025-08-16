package com.zoanei.events;

import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaProvider;
import com.zoanei.network.NetworkHandler;
import com.zoanei.network.PacketManaSync;

import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class killHandler {

    @SubscribeEvent
    public void onMobKilled(LivingDeathEvent event) {
        if (event.getEntity() instanceof IMob) {
            if (event.getSource().getTrueSource() instanceof EntityPlayerMP) {
                EntityPlayerMP player = (EntityPlayerMP) event.getSource().getTrueSource();
                IMana mana = player.getCapability(ManaProvider.ENTITY_MANA, null);
                if (mana != null) {
                    mana.addMana(5);
                    NetworkHandler.sendTo(new PacketManaSync(mana.getMana()), player);
                }
            }
        }
    }
}