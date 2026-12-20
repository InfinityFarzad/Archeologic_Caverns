package org.architectum_workshop.archeologic_caverns.common.util;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Arrays;

/*
    MIT License
    property of Powercyphe
 */

public abstract class BiomeTemplate {

    public Biome create(BootstrapContext<Biome> bootstrap) {
        HolderGetter<PlacedFeature> placedFeatures = bootstrap.lookup(Registries.PLACED_FEATURE);
        HolderGetter<WorldCarver> carver = bootstrap.lookup(Registries.CARVER);

        Biome.BiomeBuilder builder = new Biome.BiomeBuilder();
        this.modify(builder);

        BiomeGenerationSettings.Builder generationSettings = new BiomeGenerationSettings.Builder(placedFeatures, carver);
        this.generationSettings(generationSettings);
        builder.generationSettings(generationSettings.build());

        MobSpawnSettings.Builder mobSpawns = new MobSpawnSettings.Builder();
        this.mobSpawns(mobSpawns);
        builder.mobSpawnSettings(mobSpawns.build());

        BiomeSpecialEffects.Builder specialEffects = new BiomeSpecialEffects.Builder();
        this.specialEffects(specialEffects);
        builder.specialEffects(specialEffects.build());

        return builder.build();
    }

    @SafeVarargs
    public final void addFeatures(BiomeGenerationSettings.Builder builder, GenerationStep.Decoration decoration, ResourceKey<PlacedFeature>... features) {
        for (ResourceKey<PlacedFeature> feature : features) {
            builder.addFeature(decoration, feature);
        }
    }

    public abstract void modify(Biome.BiomeBuilder builder);

    public abstract void mobSpawns(MobSpawnSettings.Builder builder);

    public abstract void generationSettings(BiomeGenerationSettings.Builder builder);

    public abstract void specialEffects(BiomeSpecialEffects.Builder builder);
}
