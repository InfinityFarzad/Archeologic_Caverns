package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.UniformFloat;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SequenceFeature;
import net.minecraft.world.level.levelgen.feature.SpeleothemFeature;
import net.minecraft.world.level.levelgen.feature.configurations.ProbabilityFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.ReplaceSphereConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.worldgen.feature.SaltClusterFeature;

import java.util.List;

public interface ACFeatures {

    ResourceKey<Feature> SALT_CLUSTER_KEY = createKey("salt_cluster");
    ResourceKey<Feature> AMBER_COLUMN_KEY = createKey("amber_column");
    ResourceKey<Feature> AMBER_CAVE_DEEPSLATE_BLOB = createKey("amber_cave_deepslate_blob");
    ResourceKey<Feature> AMBER_CAVE_SEEPING_AVENTURINE_BLOB = createKey("amber_cave_seeping_aventurine_blob");


    static void bootstrap(BootstrapContext<Feature> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);


        context.register(SALT_CLUSTER_KEY, new SaltClusterFeature(1.f));
        context.register(AMBER_COLUMN_KEY, new SequenceFeature(PlacementUtils.inlinePlaced(
                new SpeleothemFeature(ACBlocks.AMBER_GLASS.defaultBlockState(), null, blocks.getOrThrow(BlockTags.DRIPSTONE_REPLACEABLE), 0.25f, 0.05f, 0.05f, 0.05f)
        )));

        FeatureUtils.register(context, SALT_CLUSTER_KEY, ACFeatures.SALT_CLUSTER_FEATURE, new ProbabilityFeatureConfiguration(1.f));
        FeatureUtils.register(context, AMBER_COLUMN_KEY, ACFeatures.AMBER_COLUMN_FEATURE, new LargeColumnFeatureConfig(18, UniformInt.of(3, 19), UniformFloat.of(0.4f, 2.0f), 0.33f, UniformFloat.of(0.3f, 0.9f), UniformFloat.of(0.4f, 1.0f), UniformFloat.of(0.0f, 0.3f), 4, 0.6f, ACBlocks.AMBER_BLOCK.defaultBlockState()));
        FeatureUtils.register(context, AMBER_CAVE_DEEPSLATE_BLOB, Feature.REPLACE_BLOBS, new ReplaceSphereConfiguration(ACBlocks.AVENTURINE.defaultBlockState(), Blocks.DEEPSLATE.defaultBlockState(), UniformInt.of(2, 5)));
        FeatureUtils.register(context, AMBER_CAVE_SEEPING_AVENTURINE_BLOB, Feature.REPLACE_BLOBS, new ReplaceSphereConfiguration(ACBlocks.AVENTURINE.defaultBlockState(), ACBlocks.SEEPING_AVENTURINE.defaultBlockState(), UniformInt.of(2, 5)));
    }

    static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, ArcheologicCaverns.id(name));
    }
}
