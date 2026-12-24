package org.architectum_workshop.archeologic_caverns.common.worldgen.feature;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public record GravelPileFeature(IntProvider xy, IntProvider layers) implements Feature {

    public static final MapCodec<GravelPileFeature> CODEC = RecordCodecBuilder.mapCodec((i -> i.group(IntProviders.codec(2, 5).fieldOf("xy").forGetter(GravelPileFeature::xy), IntProviders.codec(1, 50).fieldOf("layers").forGetter(GravelPileFeature::layers)).apply(i, GravelPileFeature::new)));

    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        BlockState gravel = Blocks.GRAVEL.defaultBlockState();

        int xOffset = xy.sample(random);
        int zOffset = xy.sample(random);
        List<BlockPos> posList = new java.util.ArrayList<>(List.of());


        for (int i = 0; i < xOffset; i++) {
            for (int k = 0; k < zOffset; k++) {
                BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(origin.getX() + i, origin.getY(), origin.getZ() + k);
                if (level.getBlockState(pos).isAir()) {
                    while (level.getBlockState(pos.below()).isAir()) {
                        pos.move(Direction.DOWN);
                    }
                    setBlock(level, pos, gravel);
                    posList.add(pos);
                }


                for (int f = 4; f > 0; f--) {
                    Vec3 offset = new Vec3((double) xOffset / random.nextInt(2, 3) * (random.nextBoolean() ? 1 : -1), 0, (double) zOffset / random.nextInt(2, 3) * (random.nextBoolean() ? 1 : -1));
                    BlockPos.MutableBlockPos g = pos.offset((int) offset.x, 0, (int) offset.z).mutable();
                    while (level.getBlockState(g.below()).isAir()) {
                        g.move(Direction.DOWN);
                    }
                    setBlock(level, g, gravel);
                    posList.add(g);
                }
             }
        }

        List<BlockPos> toAdd = new java.util.ArrayList<>(List.of());
        for (BlockPos pos : posList) {
            if (checkForPlacement(pos, level)) {
                BlockPos.MutableBlockPos pos1 = pos.above().mutable();
                while (level.getBlockState(pos1.below()).isAir()) {
                    pos1.move(Direction.DOWN);
                }
                setBlock(level, pos, gravel);
                toAdd.add(pos1.immutable());
            }
        }

        posList.addAll(toAdd);

        for (BlockPos pos : posList) {
            if (random.nextFloat() > 0.95f) {
                setBlock(level, pos, Blocks.SUSPICIOUS_GRAVEL.defaultBlockState());
                BrushableBlockEntity brusaaa = (BrushableBlockEntity) level.getBlockEntity(pos);
                // temporary loot table
                if (brusaaa != null) {
                    brusaaa.setLootTable(BuiltInLootTables.TRIAL_CHAMBERS_REWARD_COMMON, random.nextInt());
                }
            }
        }

        return true;
    }


    private boolean checkForPlacement(BlockPos pos, LevelAccessor level) {
        int j = 0;
        for (Direction direction : Direction.Plane.HORIZONTAL.stream().toList()) {
            if (level.getBlockState(pos.offset(direction.getStep())).is(Blocks.GRAVEL)) {
                j++;
            }
        }

        return j > 2;
    }
}
