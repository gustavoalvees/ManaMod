package com.zoanei.capability;

import com.zoanei.Main;
import com.zoanei.network.NetworkHandler;
import com.zoanei.network.PacketManaSync;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;

public class CapabilityHandler {

    public static final ResourceLocation ENTITY_MANA = new ResourceLocation(Main.MODID, "mana");

    @SubscribeEvent
    public void attachCapabilityToEntity(AttachCapabilitiesEvent<Entity> event) {
        if (!(event.getObject() instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) event.getObject();
        event.addCapability(ENTITY_MANA, new ManaProvider().setPlayer(player));
    }

    @SubscribeEvent
    public void onPlayerClone(PlayerEvent.Clone event) {
        EntityPlayer newPlayer = event.getEntityPlayer();
        EntityPlayer oldPlayer = event.getOriginal();

        IMana oldMana = oldPlayer.getCapability(ManaProvider.ENTITY_MANA, null);
        IMana newMana = newPlayer.getCapability(ManaProvider.ENTITY_MANA, null);

        if (oldMana != null && newMana != null) {
            newMana.copy(oldMana);
            newMana.setMana(oldMana.getMana());

            if (!newPlayer.world.isRemote && newPlayer instanceof EntityPlayerMP) {
                NetworkHandler.sendTo(new PacketManaSync(newMana.getMana()), (EntityPlayerMP) newPlayer);
            }
        }
    }

    // Sincroniza a mana quando o jogador entra no servidor
    @SubscribeEvent
    public void onPlayerLogin(PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP) event.player;
            IMana mana = player.getCapability(ManaProvider.ENTITY_MANA, null);
            if (mana != null) {
                NetworkHandler.sendTo(new PacketManaSync(mana.getMana()), player);
            }
        }
    }

    // Sincroniza a mana quando o jogador troca de dimensão
    @SubscribeEvent
    public void onPlayerChangeDimension(PlayerChangedDimensionEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP) event.player;
            IMana mana = player.getCapability(ManaProvider.ENTITY_MANA, null);
            if (mana != null) {
                NetworkHandler.sendTo(new PacketManaSync(mana.getMana()), player);
            }
        }
    }
}
