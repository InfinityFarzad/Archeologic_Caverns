package org.architectum_workshop.archeologic_caverns.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;

public record SaltClusterFeature(float range) implements Feature {
    public static final MapCodec<SaltClusterFeature> CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(Codec.floatRange(0.f, 1.f).fieldOf("range").forGetter(SaltClusterFeature::range)).apply(i, SaltClusterFeature::new));

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        boolean placedAny = false;
        int x = random.nextInt(3) - random.nextInt(2);
        int z = random.nextInt(3) - random.nextInt(2);
        int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR, origin.getX() + x, origin.getZ() + z);
        BlockPos pos = new BlockPos(origin.getX() + x, y - 1, origin.getZ() + z);

        if (level.getBlockState(pos).is(ACTags.Blocks.SALT_REPLACEABLE)) {
            this.setBlock(level, pos, ACBlocks.SALT_BLOCK.defaultBlockState());
            for (int i = 12; i > 0; i--) {
                int randX = random.nextInt(2);
                int randZ = random.nextInt(2);
                BlockPos underPos = pos.offset(randX, -1, randZ);
                if (!level.getBlockState(underPos.above()).is(Blocks.WATER)) {
                    this.setBlock(level, underPos, ACBlocks.SALT_BLOCK.defaultBlockState());
                }
            }
            placedAny = true;
        }
        return placedAny;
    }
}
