package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Carvers;
import net.minecraft.data.worldgen.placement.CavePlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.attribute.AmbientParticle;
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

import java.util.List;

public interface ACBiomes {
    ResourceKey<Biome> AMBER_CAVES = register("amber_caves");
    ResourceKey<Biome> ASHEN_CAVES = register("ashen_caves");

    BiomeTemplate ASHEN_CAVES_BIOME = new BiomeTemplate() {
        @Override
        public void modify(Biome.BiomeBuilder builder) {
            builder.downfall(0.5f).temperature(0.5f);
            builder.hasPrecipitation(true);
            builder.putAttributes(EnvironmentAttributeMap.builder().set(EnvironmentAttributes.FOG_COLOR, new Vector3f(0, 0, 0)).set(EnvironmentAttributes.FOG_END_DISTANCE, 5f).set(EnvironmentAttributes.FOG_START_DISTANCE, 2f).set(EnvironmentAttributes.AMBIENT_PARTICLES, List.of(new AmbientParticle(ParticleTypes.WHITE_ASH, 0.11f))).build());
        }

        @Override
        public void mobSpawns(MobSpawnSettings.Builder builder) {

        }

        @Override
        public void generationSettings(BiomeGenerationSettings.Builder builder) {
            builder.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND).addCarver(Carvers.CAVE).addCarver(Carvers.CANYON);
            builder.addFeature(GenerationStep.Decoration.LOCAL_MODIFICATIONS, ACPlacedFeatures.GRAVEL_PILE_PLACEMENT);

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
    };

    BiomeTemplate AMBER_CAVES_BIOME = new BiomeTemplate() {
        @Override
        public void modify(Biome.BiomeBuilder builder) {
            builder.downfall(0.5f).temperature(0.5f);
            builder.hasPrecipitation(true);
            builder.putAttributes(EnvironmentAttributeMap.builder().set(EnvironmentAttributes.BLOCK_LIGHT_TINT, new Vector3f(0.81f, 0.32f, 0.03f)));
        }

        @Override
        public void mobSpawns(MobSpawnSettings.Builder builder) {
            BiomeDefaultFeatures.monsters(builder, 100, 10, 0, 100, false);
            BiomeDefaultFeatures.caveSpawns(builder);
        }

        @Override
        public void generationSettings(BiomeGenerationSettings.Builder builder) {
            builder.addCarver(Carvers.CAVE_EXTRA_UNDERGROUND).addCarver(Carvers.CANYON).addCarver(Carvers.CAVE);
            builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, CavePlacements.GLOW_LICHEN);
            BiomeDefaultFeatures.addDefaultOres(builder);
            addFeatures(builder, GenerationStep.Decoration.RAW_GENERATION, ACPlacedFeatures.AMBER_SPIKE_PLACEMENT, ACPlacedFeatures.AMBER_COLUMN_PLACEMENT);
            //addFeatures(builder, GenerationStep.Decoration.UNDERGROUND_DECORATION, ACPlacedFeatures.AMBER_SPIKE_PLACEMENT, ACPlacedFeatures.AMBER_COLUMN_PLACEMENT);
            addFeatures(builder, GenerationStep.Decoration.TOP_LAYER_MODIFICATION, ACPlacedFeatures.AMBER_CAVE_DEEPSLATE_BLOB_PLACEMENT, ACPlacedFeatures.AMBER_CAVE_SEEPING_AVENTURINE_BLOB_PLACEMENT);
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
        context.register(ASHEN_CAVES, ASHEN_CAVES_BIOME.create(context));
    }

    static ResourceKey<Biome> register(String name) {
        return ResourceKey.create(Registries.BIOME, ArcheologicCaverns.id(name));
    }

    static void init() {}
}
