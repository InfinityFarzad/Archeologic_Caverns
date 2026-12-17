package org.architectum_workshop.archeologic_caverns.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;

import java.util.List;

public interface ACPlacedFeatures {

    ResourceKey<PlacedFeature> SALT_PLACED_FEATURE = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("salt_placement"));
    ResourceKey<PlacedFeature> AMBER_COLUMN_PLACED_FEATURE = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("amber_placement"));
    ResourceKey<PlacedFeature> AMBER_CAVE_DEEPSLATE_BLOB = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("deepslate_amber_placement"));
    ResourceKey<PlacedFeature> AMBER_CAVE_SEEPING_AVENTURINE_BLOB = ResourceKey.create(Registries.PLACED_FEATURE, ArcheologicCaverns.id("aventurine_seeping_placement"));

    List<PlacementModifier> SALT_PLACED_FEATURE_MODIFIERS = List.of(InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_TOP_SOLID, CountPlacement.of(3), BiomeFilter.biome());
    List<PlacementModifier> AMBER_COLUMN_PLACED_FEATURE_MODIFIERS = List.of(InSquarePlacement.spread(), RarityFilter.onAverageOnceEvery(1), CountPlacement.of(UniformInt.of(20, 50)), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());
    List<PlacementModifier> AMBER_CAVE_DEEPSLATE_BLOB_PLACED_FEATURE_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(40, 80)), InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());
    List<PlacementModifier> AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACED_FEATURE_MODIFIERS = List.of(CountPlacement.of(UniformInt.of(10, 50)) , InSquarePlacement.spread(), PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT, BiomeFilter.biome());


    static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder.Reference<ConfiguredFeature<?, ?>> salt = configuredFeatures.getOrThrow(ACConfiguredFeatures.SALT_CLUSTER_KEY);
        Holder.Reference<ConfiguredFeature<?, ?>> amber_column = configuredFeatures.getOrThrow(ACConfiguredFeatures.AMBER_COLUMN_KEY);
        Holder.Reference<ConfiguredFeature<?, ?>> amber_cave_deepslate_blob = configuredFeatures.getOrThrow(ACConfiguredFeatures.AMBER_CAVE_DEEPSLATE_BLOB);
        Holder.Reference<ConfiguredFeature<?, ?>> amber_cave_seeping_aventurine_blob = configuredFeatures.getOrThrow(ACConfiguredFeatures.AMBER_CAVE_SEEPING_AVENTURINE_BLOB);

        context.register(SALT_PLACED_FEATURE, new PlacedFeature(salt, SALT_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_COLUMN_PLACED_FEATURE, new PlacedFeature(amber_column, AMBER_COLUMN_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_CAVE_DEEPSLATE_BLOB, new PlacedFeature(amber_cave_deepslate_blob, AMBER_CAVE_DEEPSLATE_BLOB_PLACED_FEATURE_MODIFIERS));
        context.register(AMBER_CAVE_SEEPING_AVENTURINE_BLOB, new PlacedFeature(amber_cave_seeping_aventurine_blob, AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACED_FEATURE_MODIFIERS));
    }
}
