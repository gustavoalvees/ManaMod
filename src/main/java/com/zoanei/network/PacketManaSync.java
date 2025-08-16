package com.zoanei.network;

import com.zoanei.capability.ManaClient;

import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketManaSync implements IMessage {

    private int mana;

    public PacketManaSync() {}

    public PacketManaSync(int mana) {
        this.mana = mana;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.mana = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.mana);
    }

    public static class Handler implements IMessageHandler<PacketManaSync, IMessage> {

        @Override
        public IMessage onMessage(PacketManaSync message, MessageContext ctx) {
            Minecraft.getMinecraft().addScheduledTask(() -> {
                EntityPlayer player = Minecraft.getMinecraft().player;
                if (player != null) {
                    player.getCapability(com.zoanei.capability.ManaProvider.ENTITY_MANA, null).setMana(message.mana);
                    ManaClient.clientMana = message.mana;
                }
            });
            return null;
        }
    }
}
