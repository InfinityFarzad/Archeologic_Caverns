package org.architectum_workshop.archeologic_caverns.common.worldgen.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.init.ACLootTables;

public record GravelPileFeature(IntProvider xy, IntProvider layers) implements Feature {

    public static final MapCodec<GravelPileFeature> CODEC = RecordCodecBuilder.mapCodec((i -> i.group(IntProviders.codec(2, 5).fieldOf("xy").forGetter(GravelPileFeature::xy), IntProviders.codec(1,5).fieldOf("layers").forGetter(GravelPileFeature::layers)).apply(i, GravelPileFeature::new)));

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        // I am so tired of working on this
        int layer = layers.sample(random);
        for (int vo = 0; vo < layer; vo++) {
            int xo = xy.sample(random);
            int zo = xy.sample(random);
            BlockState gravel = Blocks.GRAVEL.defaultBlockState();
            Vec3 offset = new Vec3(((double) xo / 2) * (random.nextBoolean() ? -1 : 1), 0, ((double) zo / 2) * (random.nextBoolean() ? -1 : 1));
            for (int i = 0; i < xo; i++) {
                for (int k = 0; k < zo; k++) {
                    BlockPos.MutableBlockPos pos = origin.offset(i, 0, k).mutable();
                    if (level.getBlockState(pos.below()).isAir()) {
                        for (int l = 12; l > 0 && level.getBlockState(pos.below()).isAir(); l--) {
                            pos.move(Direction.DOWN);
                        }
                    }
                    if (level.getBlockState(pos.below()).isAir()) {
                        return false;
                    }

                    placeBlock(level, pos, gravel, random);
                    placeBlock(level, pos.offset((int) offset.x, (int) offset.y, (int) offset.z), gravel, random);
                    placeBlock(level, pos.offset((int) -offset.x, (int) offset.y, (int) -offset.z), gravel, random);
                }
            }
        }

        return true;
    }

    private void placeBlock (WorldGenLevel level, BlockPos og, BlockState gravel, RandomSource randomSource) {
        BlockPos.MutableBlockPos pos = og.mutable();
        if (level.getBlockState(pos.below()).isAir()) {
            for (int l = 12; l > 0 && level.getBlockState(pos.below()).isAir(); l--) {
                pos.move(Direction.DOWN);
            }
        }
        if (level.getBlockState(pos.below()).isAir()) {
            return;
        }
        if (randomSource.nextFloat() > 0.9f) {
            setBlock(level, pos, Blocks.SUSPICIOUS_GRAVEL.defaultBlockState());
            BrushableBlockEntity entity = (BrushableBlockEntity) level.getBlockEntity(pos);
            if (entity != null) {
                entity.setLootTable(ACLootTables.ASH_CAVES_ARCHEOLOGY, randomSource.nextInt());
            }
        } else {
            setBlock(level, pos, gravel);
        }
    }

}
