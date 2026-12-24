package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;

import java.util.List;

public interface ACPlacedFeatures {

    ResourceKey<PlacedFeature> SALT_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("salt_placement"));
    ResourceKey<PlacedFeature> AMBER_COLUMN_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("amber_column_placement"));
    ResourceKey<PlacedFeature> AMBER_SPIKE_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("amber_spike_placement"));
    ResourceKey<PlacedFeature> AMBER_CAVE_DEEPSLATE_BLOB_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("deepslate_amber_placement"));
    ResourceKey<PlacedFeature> AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("aventurine_seeping_placement"));
    ResourceKey<PlacedFeature> GRAVEL_PILE_PLACEMENT = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("gravel_pile_placement"));

    List<PlacementModifier> SALT_PLACED_FEATURE_MODIFIERS = List.of(InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, CountPlacement.of(3), BiomeFilter.biome());
    List<PlacementModifier> AMBER_COLUMN_PLACED_FEATURE_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(20, 50)),InSquarePlacement.spread(), RarityFilter.onAverageOnceEvery(1), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());
    List<PlacementModifier> AMBER_SPIKE_PLACEMENT_MODIFIERS = List.of(
            CountPlacement.of(UniformInt.of(20, 50)),InSquarePlacement.spread(), RarityFilter.onAverageOnceEvery(1), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome()
    );
    List<PlacementModifier> AMBER_CAVE_DEEPSLATE_BLOB_PLACED_FEATURE_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(40, 80)), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());
    List<PlacementModifier> AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACED_FEATURE_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(10, 50)) , InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());
    List<PlacementModifier> GRAVEL_PILE_PLACEMENT_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(20, 70)), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());

    static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);
        Holder.Reference<Feature> salt = features.getOrThrow(ACFeatures.SALT_CLUSTER_KEY);
        Holder.Reference<Feature> amber_column = features.getOrThrow(ACFeatures.AMBER_COLUMN_KEY);
        Holder.Reference<Feature> amber_spike = features.getOrThrow(ACFeatures.AMBER_SPIKE_KEY);
        Holder.Reference<Feature> amber_cave_deepslate_blob = features.getOrThrow(ACFeatures.AMBER_CAVE_DEEPSLATE_BLOB);
        Holder.Reference<Feature> amber_cave_seeping_aventurine_blob = features.getOrThrow(ACFeatures.AMBER_CAVE_SEEPING_AVENTURINE_BLOB);
        Holder.Reference<Feature> gravel_pile = features.getOrThrow(ACFeatures.GRAVEL_PILE_KEY);

        context.register(SALT_PLACEMENT, new PlacedFeature(salt, SALT_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_COLUMN_PLACEMENT, new PlacedFeature(amber_column, AMBER_COLUMN_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_SPIKE_PLACEMENT, new PlacedFeature(amber_spike, AMBER_SPIKE_PLACEMENT_MODIFIERS));
        context.register(AMBER_CAVE_DEEPSLATE_BLOB_PLACEMENT, new PlacedFeature(amber_cave_deepslate_blob, AMBER_CAVE_DEEPSLATE_BLOB_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACEMENT, new PlacedFeature(amber_cave_seeping_aventurine_blob, AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACED_FEATURE_MODIFIERS));
        context.register(GRAVEL_PILE_PLACEMENT, new PlacedFeature(gravel_pile, GRAVEL_PILE_PLACEMENT_MODIFIERS));
    }
}
