package org.architectum_workshop.archeologic_caverns.common.worldgen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.util.valueproviders.FloatProviders;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Column;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SpeleothemUtils;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

// none of this code is mine, it was taken from Minecraft's code base and modified, shame me all you want, I just couldn't figure it out, I will replace it later on

public record AmberColumnFeature(HolderSet<Block> replaceableBlocks, int floorToCeilingSearchRange, IntProvider columnRadius, FloatProvider heightScale, float maxColumnRadiusToCaveHeightRatio, FloatProvider stalactiteBluntness, FloatProvider stalagmiteBluntness, FloatProvider windSpeed, int minRadiusForWind, float minBluntnessForWind) implements Feature
{
    public static final MapCodec<AmberColumnFeature> CODEC = RecordCodecBuilder.mapCodec(i -> i.group((
            RegistryCodecs.holderSet(Registries.BLOCK).fieldOf("replaceable_blocks")).forGetter(AmberColumnFeature::replaceableBlocks),
            Codec.intRange(1, 512).optionalFieldOf("floor_to_ceiling_search_range", 30).forGetter(AmberColumnFeature::floorToCeilingSearchRange),
            (IntProviders.codec(1, 16).fieldOf("column_radius")).forGetter(AmberColumnFeature::columnRadius),
            (FloatProviders.codec(0.0f, 20.0f).fieldOf("height_scale")).forGetter(AmberColumnFeature::heightScale),
            (Codec.floatRange(0.1f, 1.0f).fieldOf("max_column_radius_to_cave_height_ratio")).forGetter(AmberColumnFeature::maxColumnRadiusToCaveHeightRatio),
            (FloatProviders.codec(0.1f, 10.0f).fieldOf("stalactite_bluntness")).forGetter(AmberColumnFeature::stalactiteBluntness),
            (FloatProviders.codec(0.1f, 10.0f).fieldOf("stalagmite_bluntness")).forGetter(AmberColumnFeature::stalagmiteBluntness),
            (FloatProviders.codec(0.0f, 2.0f).fieldOf("wind_speed")).forGetter(AmberColumnFeature::windSpeed),
            (Codec.intRange(0, 100).fieldOf("min_radius_for_wind")).forGetter(AmberColumnFeature::minRadiusForWind),
            (Codec.floatRange(0.0f, 5.0f).fieldOf("min_bluntness_for_wind")).forGetter(AmberColumnFeature::minBluntnessForWind)).apply(i, AmberColumnFeature::new));

    public MapCodec<AmberColumnFeature> codec() {
        return CODEC;
    }

    private static boolean isEmptyOrWater(LevelAccessor level, BlockPos pos) {
        return level.isStateAtPosition(pos, SpeleothemUtils::isEmptyOrWater);
    }

    private static boolean isEmptyOrWaterOrLava(LevelAccessor level, BlockPos pos) {
        return level.isStateAtPosition(pos, SpeleothemUtils::isEmptyOrWaterOrLava);
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        Column column;
        if (!isEmptyOrWater(level, origin)) {
            return false;
        }
        Optional<Column> column2 = Column.scan(level, origin, this.floorToCeilingSearchRange, SpeleothemUtils::isEmptyOrWater, state -> SpeleothemUtils.isBaseOrLava(state, ACBlocks.AMBER_BLOCK.getBlock(), this.replaceableBlocks));
        if (column2.isEmpty() || !((column = column2.get()) instanceof Column.Range)) {
            return false;
        }
        Column.Range columnRange = (Column.Range)column;
        if (columnRange.height() < 4) {
            return false;
        }
        int maxColumnRadiusBasedOnColumnHeight = (int)((float)columnRange.height() * this.maxColumnRadiusToCaveHeightRatio);
        int maxColumnRadius = Mth.clamp(maxColumnRadiusBasedOnColumnHeight, this.columnRadius.minInclusive(), this.columnRadius.maxInclusive());
        int radius = Mth.randomBetweenInclusive(random, this.columnRadius.minInclusive(), maxColumnRadius);
        LargeAmber stalactite = makeDripstone(origin.atY(columnRange.ceiling() - 1), false, random, radius, this.stalactiteBluntness, this.heightScale);
        LargeAmber stalagmite = makeDripstone(origin.atY(columnRange.floor() + 1), true, random, radius, this.stalagmiteBluntness, this.heightScale);
        WindOffsetter wind = stalactite.isSuitableForWind(this.minRadiusForWind, this.minBluntnessForWind) && stalagmite.isSuitableForWind(this.minRadiusForWind, this.minBluntnessForWind) ? new WindOffsetter(origin.getY(), random, this.windSpeed, 16 - radius) : WindOffsetter.noWind();
        boolean stalactiteBaseEmbeddedInStone = stalactite.moveBackUntilBaseIsInsideStoneAndShrinkRadiusIfNecessary(level, wind);
        boolean stalagmiteBaseEmbeddedInStone = stalagmite.moveBackUntilBaseIsInsideStoneAndShrinkRadiusIfNecessary(level, wind);
        if (stalactiteBaseEmbeddedInStone) {
            stalactite.placeBlocks(level, random, wind);
        }
        if (stalagmiteBaseEmbeddedInStone) {
            stalagmite.placeBlocks(level, random, wind);
        }
        return true;
    }

    private static LargeAmber makeDripstone(BlockPos root, boolean pointingUp, RandomSource random, int radius, FloatProvider bluntness, FloatProvider heightScale) {
        return new LargeAmber(root, pointingUp, radius, bluntness.sample(random), heightScale.sample(random));
    }

    private static final class LargeAmber {
        private BlockPos root;
        private final boolean pointingUp;
        private int radius;
        private final double bluntness;
        private final double scale;

        private LargeAmber(BlockPos root, boolean pointingUp, int radius, double bluntness, double scale) {
            this.root = root;
            this.pointingUp = pointingUp;
            this.radius = radius;
            this.bluntness = bluntness;
            this.scale = scale;
        }

        private int getHeight() {
            return this.getHeightAtRadius(0.0f);
        }

        private boolean moveBackUntilBaseIsInsideStoneAndShrinkRadiusIfNecessary(WorldGenLevel level, WindOffsetter wind) {
            while (this.radius > 1) {
                BlockPos.MutableBlockPos newRoot = this.root.mutable();
                int maxTries = Math.min(10, this.getHeight());
                for (int i = 0; i < maxTries; ++i) {
                    if (level.getBlockState(newRoot).is(Blocks.LAVA)) {
                        return false;
                    }
                    if (isCircleMostlyEmbeddedInStone(level, wind.offset(newRoot), this.radius)) {
                        this.root = newRoot;
                        return true;
                    }
                    newRoot.move(this.pointingUp ? Direction.DOWN : Direction.UP);
                }
                this.radius /= 2;
            }
            return false;
        }

        private int getHeightAtRadius(float checkRadius) {
            return (int)getSpeleothemHeight(checkRadius, this.radius, this.scale, this.bluntness);
        }

        private static boolean isCircleMostlyEmbeddedInStone(WorldGenLevel level, BlockPos center, int xzRadius) {
            if (isEmptyOrWaterOrLava(level, center)) {
                return false;
            }
            float angleIncrement = 6.0f / (float)xzRadius;
            for (float angle = 0.0f; angle < (float)Math.PI * 2; angle += angleIncrement) {
                int dx = (int)(Mth.cos(angle) * (float)xzRadius);
                if (!isEmptyOrWaterOrLava(level, center.offset(dx, 0, (int)(Mth.sin(angle) * (float)xzRadius)))) continue;
                return false;
            }
            return true;
        }

        private void placeBlocks(WorldGenLevel level, RandomSource random, WindOffsetter wind) {
            for (int dx = -this.radius; dx <= this.radius; ++dx) {
                block1: for (int dz = -this.radius; dz <= this.radius; ++dz) {
                    int height;
                    float currentRadius = Mth.sqrt(dx * dx + dz * dz);
                    if (currentRadius > (float)this.radius || (height = this.getHeightAtRadius(currentRadius)) <= 0) continue;
                    if ((double)random.nextFloat() < 0.2) {
                        height = (int)((float)height * Mth.randomBetween(random, 0.8f, 1.0f));
                    }
                    BlockPos.MutableBlockPos pos = this.root.offset(dx, 0, dz).mutable();
                    boolean hasBeenOutOfStone = false;
                    int maxY = this.pointingUp ? level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, pos.getX(), pos.getZ()) : Integer.MAX_VALUE;
                    for (int i = 0; i < height && pos.getY() < maxY; ++i) {
                        BlockPos windAdjustedPos = wind.offset(pos);
                        if (isEmptyOrWaterOrLava(level, windAdjustedPos)) {
                            hasBeenOutOfStone = true;
                            level.setBlock(windAdjustedPos, ACBlocks.AMBER_GLASS.defaultBlockState(), 2);
                        } else if (hasBeenOutOfStone && level.getBlockState(windAdjustedPos).is(BlockTags.BASE_STONE_OVERWORLD)) continue block1;
                        pos.move(this.pointingUp ? Direction.UP : Direction.DOWN);
                    }
                }
            }
        }

        private boolean isSuitableForWind(int minRadiusForWind, float minBluntnessForWind) {
            return this.radius >= minRadiusForWind && this.bluntness >= (double)minBluntnessForWind;
        }

        private static double getSpeleothemHeight(double xzDistanceFromCenter, double speleothemRadius, double scale, double bluntness) {
            if (xzDistanceFromCenter < bluntness) {
                xzDistanceFromCenter = bluntness;
            }
            double r = xzDistanceFromCenter / speleothemRadius * 0.384;
            double part1 = 0.75 * Math.pow(r, 1.3333333333333333);
            double part2 = Math.pow(r, 0.6666666666666666);
            double part3 = 0.3333333333333333 * Math.log(r);
            double heightRelativeToMaxRadius = scale * (part1 - part2 - part3);
            heightRelativeToMaxRadius = Math.max(heightRelativeToMaxRadius, 0.0);
            return heightRelativeToMaxRadius / 0.384 * speleothemRadius;
        }
    }

    private static final class WindOffsetter {
        private final int originY;
        private final @Nullable Vec3 windSpeed;
        private final int maxOffset;

        private WindOffsetter(int originY, RandomSource random, FloatProvider windSpeedRange, int maxOffset) {
            this.originY = originY;
            this.maxOffset = maxOffset;
            float speed = windSpeedRange.sample(random);
            float direction = Mth.randomBetween(random, 0.0f, (float)Math.PI);
            this.windSpeed = new Vec3(Mth.cos(direction) * speed, 0.0, Mth.sin(direction) * speed);
        }

        private WindOffsetter() {
            this.originY = 0;
            this.windSpeed = null;
            this.maxOffset = 0;
        }

        private static WindOffsetter noWind() {
            return new WindOffsetter();
        }

        private BlockPos offset(BlockPos pos) {
            if (this.windSpeed == null) {
                return pos;
            }
            int dy = this.originY - pos.getY();
            Vec3 totalWindAdjust = this.windSpeed.scale(dy);
            int dx = Mth.clamp(Mth.floor(totalWindAdjust.x), -this.maxOffset, this.maxOffset);
            int dz = Mth.clamp(Mth.floor(totalWindAdjust.z), -this.maxOffset, this.maxOffset);
            return pos.offset(dx, 0, dz);
        }
    }
}
