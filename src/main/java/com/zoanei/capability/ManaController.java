package com.zoanei.capability;

import com.zoanei.network.NetworkHandler;
import com.zoanei.network.PacketManaSync;

import net.minecraft.entity.EntityTracker;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.WorldServer;


public class ManaController implements IMana {
	EntityPlayer player;
	int mana = 0;
	
	public static final int MAX_MANA = 100;
	
	public ManaController() {
	}
	
	
	@Override
	public int getMana() {
		return this.mana;
	}
	
	@Override
	public void copy(IMana cap) {
		readNBT(cap.writeNBT(new NBTTagCompound()));
	}

	@Override
	public void sync() {
	    if (player == null || player.world.isRemote) return;

	    PacketManaSync message = new PacketManaSync(this.mana);

	    
	    /*todas entidades que estão vendo o ogador*/
	    EntityTracker tracker = ((WorldServer) player.world).getEntityTracker();
	    for (EntityPlayer entityPlayer : tracker.getTrackingPlayers(player)) {
	        if (entityPlayer instanceof EntityPlayerMP) {
	            NetworkHandler.sendTo(message, (EntityPlayerMP) entityPlayer);
	        }
	    }

	    if (player instanceof EntityPlayerMP) {
	        NetworkHandler.sendTo(message, (EntityPlayerMP) player);
	    }
	}




	@Override
	public void readNBT(NBTTagCompound nbt) {	
		mana = nbt.getInteger("mana");
	}

	public NBTTagCompound writeNBT(NBTTagCompound nbt) {
		nbt.setInteger("mana", mana);
		return nbt;
	}

	@Override
	public IMana setPlayer(EntityPlayer player) {
		this.player = player;
		return this;
	}

	@Override
	public EntityPlayer getPlayer() {
		return this.player;
	}

	@Override
	public void setMana(int qtd) {
		this.mana = MathHelper.clamp(qtd, 0, MAX_MANA);
		sync();
	}

	@Override
	public void addMana(int qtd) {
		this.mana = MathHelper.clamp(this.mana + qtd, 0, MAX_MANA);
		sync();
	}

	@Override
	public void removeMana(int qtd) {
		this.mana = MathHelper.clamp(this.mana - qtd, 0, MAX_MANA);
		sync();
	}

}
