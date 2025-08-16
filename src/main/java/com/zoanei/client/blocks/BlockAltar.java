package com.zoanei.client.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;

public class BlockAltar extends Block {

    public BlockAltar() {
        super(Material.ROCK);
        setHardness(3.0f);
        setCreativeTab(CreativeTabs.DECORATIONS);
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityAltar();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
        tooltip.add("Armazena até 500 mana");
        if (worldIn != null && stack.getTagCompound() != null) {
            BlockPos pos = new BlockPos(
                    stack.getTagCompound().getInteger("x"),
                    stack.getTagCompound().getInteger("y"),
                    stack.getTagCompound().getInteger("z")
            );

            if (worldIn.getTileEntity(pos) instanceof TileEntityAltar) {
                TileEntityAltar altar = (TileEntityAltar) worldIn.getTileEntity(pos);
                tooltip.add("Mana: " + altar.getMana() + "/" + TileEntityAltar.MAX_MANA);
            }
        }
    }
}