package com.zoanei.client.commands;

import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaClient;
import com.zoanei.capability.ManaProvider;
import com.zoanei.capability.ManaController;

import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextComponentString;

public class CommandMana extends CommandBase {

    @Override
    public String getName() { return "mana"; }

    @Override
    public String getUsage(ICommandSender sender) {
        return "/mana get [player] | /mana set [player] <valor>";
    }

    @Override
    public void execute(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {

        if (args.length == 0) {
            sender.sendMessage(new TextComponentString(getUsage(sender)));
            return;
        }

        String sub = args[0].toLowerCase();
        EntityPlayerMP target;

        if (args.length >= 2) {
            target = server.getPlayerList().getPlayerByUsername(args[1]);
            if (target == null) {
                sender.sendMessage(new TextComponentString("Jogador não encontrado!"));
                return;
            }
        } else {
            if (!(sender.getCommandSenderEntity() instanceof EntityPlayerMP)) {
                sender.sendMessage(new TextComponentString("Comando apenas para jogadores!"));
                return;
            }
            target = (EntityPlayerMP) sender.getCommandSenderEntity();
        }

        IMana mana = target.getCapability(ManaProvider.ENTITY_MANA, null);
        if (mana == null) {
            sender.sendMessage(new TextComponentString("Erro: Mana não encontrada!"));
            return;
        }

        switch (sub) {
        case "get":
            sender.sendMessage(new TextComponentString(
                target.getName() + " possui mana: " 
                + mana.getMana() + "/" + ManaController.MAX_MANA 
                + " | NO CLIENTE LOCAL: " + ManaClient.clientMana
            ));
            break;


            case "set":
                if (args.length < 3) {
                    sender.sendMessage(new TextComponentString("Uso: /mana set [player] <valor>"));
                    return;
                }
                try {
                    int valor = Integer.parseInt(args[2]);
                    mana.setMana(valor);

                    mana.sync();

                    sender.sendMessage(new TextComponentString(
                            "Mana de " + target.getName() + " alterada para: " + valor));
                } catch (NumberFormatException e) {
                    sender.sendMessage(new TextComponentString("Valor inválido!"));
                }
                break;

            default:
                sender.sendMessage(new TextComponentString(getUsage(sender)));
                break;
        }
    }
}
