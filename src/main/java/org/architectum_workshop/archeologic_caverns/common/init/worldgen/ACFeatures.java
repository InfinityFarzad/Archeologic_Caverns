package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.EnvironmentScanPlacement;
import net.minecraft.world.level.levelgen.placement.OffsetPlacement;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.worldgen.feature.SaltClusterFeature;


public interface ACFeatures {

    ResourceKey<Feature> SALT_CLUSTER_KEY = createKey("salt_cluster");
    ResourceKey<Feature> AMBER_COLUMN_KEY = createKey("amber_column");
    ResourceKey<Feature> AMBER_CAVE_DEEPSLATE_BLOB = createKey("amber_cave_deepslate_blob");
    ResourceKey<Feature> AMBER_CAVE_SEEPING_AVENTURINE_BLOB = createKey("amber_cave_seeping_aventurine_blob");

    private static void registerFeatureTypes() {
        Registry.register(BuiltInRegistries.FEATURE_TYPE, ResourceKey.create(Registries.FEATURE_TYPE, ArcheologicCaverns.id("salt_cluster")), SaltClusterFeature.CODEC);
    }

    static void bootstrap(BootstrapContext<Feature> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
        HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);


        context.register(SALT_CLUSTER_KEY, new SaltClusterFeature(1.f));
        context.register(AMBER_COLUMN_KEY, new SequenceFeature(HolderSet.direct(
                        PlacementUtils.inlinePlaced(new SpeleothemFeature(ACBlocks.AMBER_GLASS.defaultBlockState(), ACBlocks.AMBER_SPIKE.defaultBlockState(), HolderSet.direct(blocks.getOrThrow(ACBlocks.AVENTURINE.getBlockKey())), 0.2F, 0.7F, 0.5F, 0.5F), new PlacementModifier[]{EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12), OffsetPlacement.vertical(ConstantInt.of(1))}),
                        PlacementUtils.inlinePlaced(new ReplaceBlobsFeature(ACBlocks.AVENTURINE.defaultBlockState(), ACBlocks.SEEPING_AVENTURINE.defaultBlockState(), UniformInt.of(2, 5)))
                ))
        );
        context.register(AMBER_CAVE_DEEPSLATE_BLOB, new ReplaceBlobsFeature(ACBlocks.AVENTURINE.defaultBlockState(), Blocks.DEEPSLATE.defaultBlockState(), UniformInt.of(2, 5)));
        context.register(AMBER_CAVE_SEEPING_AVENTURINE_BLOB, new ReplaceBlobsFeature(ACBlocks.AVENTURINE.defaultBlockState(), ACBlocks.SEEPING_AVENTURINE.defaultBlockState(), UniformInt.of(2, 5)));

    }

    static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, ArcheologicCaverns.id(name));
    }

    static void init() {
        registerFeatureTypes();
    }
}
