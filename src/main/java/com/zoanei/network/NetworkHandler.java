package com.zoanei.network;

import com.zoanei.Main;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class NetworkHandler {

    public static final SimpleNetworkWrapper INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel(Main.MODID);
    private static int ID = 0;

    public static void registerMessages() {
        INSTANCE.registerMessage(PacketManaSync.Handler.class, PacketManaSync.class, ID++, Side.CLIENT);
    }

    public static void sendTo(PacketManaSync packet, net.minecraft.entity.player.EntityPlayerMP player) {
        INSTANCE.sendTo(packet, player);
    }
}
