package org.architectum_workshop.archeologic_caverns.common.block;

import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.SpeleothemBlock;
import net.minecraft.world.level.block.state.BlockState;

public class AmberSpikeBlock extends SpeleothemBlock {
    public AmberSpikeBlock(BlockState blockToGrowOn, Properties properties) {
        super(blockToGrowOn, properties);
    }



    @Override
    protected @LevelEvent.Value int getStalactiteLandingSound() {
        return 1045;
    }
}
