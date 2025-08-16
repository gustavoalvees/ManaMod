package com.zoanei.capability;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;

public interface IMana {
	public int getMana();
	public void setMana(int qtd);
	public void addMana(int qtd);
	public void removeMana(int qtd);
	public void copy(IMana cap);
	public void sync();
	public void readNBT(NBTTagCompound nbt);
	public NBTTagCompound writeNBT(NBTTagCompound nbt);
	public IMana setPlayer(EntityPlayer player);
	public EntityPlayer getPlayer();
	
}
