package com.zoanei.capability;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;

public class ManaProvider implements ICapabilitySerializable<NBTBase> {
	
	
	@CapabilityInject(IMana.class)
	public static final Capability<IMana> ENTITY_MANA = null;
	private IMana instance = ENTITY_MANA.getDefaultInstance();

	@Override
	public boolean hasCapability(Capability<?> capability, EnumFacing facing){
		return capability == ENTITY_MANA;
	}
	
	@Override
	public <T> T getCapability(Capability<T> capability, EnumFacing facing){
		return capability == ENTITY_MANA ? ENTITY_MANA.<T>cast(this.instance) : null;

	}

	@Override
	public NBTBase serializeNBT(){
		return ENTITY_MANA.getStorage().writeNBT(ENTITY_MANA, this.instance, null);
	}

	@Override
	public void deserializeNBT(NBTBase nbt){
		ENTITY_MANA.getStorage().readNBT(ENTITY_MANA, this.instance, null, nbt);

	}

	public ManaProvider setPlayer(EntityPlayer player) {
		instance.setPlayer(player);
		return this;
	}
}
