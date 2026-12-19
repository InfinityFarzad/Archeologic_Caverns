package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.features.CaveFeatures;
import net.minecraft.data.worldgen.placement.CavePlacements;
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements;
import net.minecraft.data.worldgen.placement.OrePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.util.BiomeTemplate;
import org.joml.Vector3f;

public interface ACBiomes {
    ResourceKey<Biome> AMBER_CAVES = register("amber_caves");

    BiomeTemplate AMBER_CAVES_BIOME = new BiomeTemplate() {
        @Override
        public void modify(Biome.BiomeBuilder builder) {
            builder.downfall(0.5f).temperature(0.5f);
            builder.hasPrecipitation(true);
            builder.putAttributes(EnvironmentAttributeMap.builder().set(EnvironmentAttributes.BLOCK_LIGHT_TINT, new Vector3f(135, 66, 50)));
        }

        @Override
        public void mobSpawns(MobSpawnSettings.Builder builder) {
            BiomeDefaultFeatures.monsters(builder, 100, 10, 0, 100, false);
            BiomeDefaultFeatures.caveSpawns(builder);
        }

        @Override
        public void generationSettings(BiomeGenerationSettings.Builder builder) {
            builder.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND).addCarver(Carvers.CANYON);
            builder.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, ACPlacedFeatures.AMBER_COLUMN_PLACED_FEATURE);
            builder.addFeature(GenerationStep.Decoration.RAW_GENERATION, ACPlacedFeatures.AMBER_CAVE_DEEPSLATE_BLOB);
            builder.addFeature(GenerationStep.Decoration.RAW_GENERATION, ACPlacedFeatures.AMBER_CAVE_SEEPING_AVENTURINE_BLOB);
            builder.addFeature(GenerationStep.Decoration.RAW_GENERATION, CavePlacements.AMETHYST_GEODE);
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, CavePlacements.GLOW_LICHEN);
            BiomeDefaultFeatures.addDefaultOres(builder);
            BiomeDefaultFeatures.addFossilDecoration(builder);
            BiomeDefaultFeatures.addDefaultMushrooms(builder);
            BiomeDefaultFeatures.addDefaultMonsterRoom(builder);
            BiomeDefaultFeatures.addDefaultSprings(builder);
        }

        @Override
        public void specialEffects(BiomeSpecialEffects.Builder builder) {
            builder.waterColor(0x3f76e4);
        }
        // thank you so much power you have saved me hours of pain.
    };


    static void bootstrap(BootstrapContext<Biome> context) {
        context.register(AMBER_CAVES, AMBER_CAVES_BIOME.create(context));
    }

    static ResourceKey<Biome> register(String name) {
        return ResourceKey.create(Registries.BIOME, ArcheologicCaverns.id(name));
    }

    static void init() {}
}
