package org.architectum_workshop.archeologic_caverns.common.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlockEntities;

public class SculkAltarBlockEntity extends BlockEntity {

    private double worth = 0;
    private ItemStack stack = ItemStack.EMPTY;


    public SculkAltarBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ACBlockEntities.SCULK_ALTAR_BLOCK_ENTITY, worldPosition, blockState);
    }

    public void updateSacrifice() {
        BlockPos pos =  getBlockPos();
        if (this.worth >= 5) {
            this.setWorth(0);
            this.getLevel().playSound(null, pos,SoundEvents.SCULK_SHRIEKER_SHRIEK, SoundSource.BLOCKS);
        }
    }

    public double getWorth() {
        return worth;
    }

    public void setWorth(double worth) {
        this.worth = worth;
        updateSacrifice();
    }

    public void addToWorth(double addon) {
        setWorth(getWorth() + addon);
    }

    public ItemStack getStack() {
        return stack;
    }

    public void setStack(ItemStack stack) {
        this.stack = stack;
    }
}
