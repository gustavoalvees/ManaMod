package com.zoanei.client.blocks;

import com.zoanei.capability.IMana;
import com.zoanei.capability.ManaProvider;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.BlockPos;

public class TileEntityAltar extends TileEntity implements ITickable {

    private int mana = 0;
    public static final int MAX_MANA = 500;
    private static final int RADIUS = 10;

    @Override
    public void update() {
        if (world.isRemote) return; 
        if (!world.isDaytime()) return;
        if (!world.canSeeSky(pos.up())) return;

        EntityPlayer player = world.getClosestPlayer(pos.getX(), pos.getY(), pos.getZ(), RADIUS, false);
        if (player == null) return;

        IMana manaCap = player.getCapability(ManaProvider.ENTITY_MANA, null);
        if (manaCap != null && manaCap.getMana() > 0 && mana < MAX_MANA) {
            manaCap.removeMana(1);
            mana++;
            markDirty();
            world.notifyBlockUpdate(pos, world.getBlockState(pos), world.getBlockState(pos), 3); 
        }
    }


    public int getMana() {
        return mana;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setInteger("mana", mana);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        mana = compound.getInteger("mana");
    }
}
