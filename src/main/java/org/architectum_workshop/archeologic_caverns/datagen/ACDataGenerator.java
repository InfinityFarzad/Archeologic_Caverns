package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACDamageTypes;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACBiomes;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACFeatures;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACPlacedFeatures;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.CaveSurfaceRules;

import java.util.concurrent.CompletableFuture;

public class ACDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(ACModelProvider::new);
        pack.addProvider(ACBlockTagProvider::new);
        pack.addProvider(ACRecipeGenerator::new);
        pack.addProvider(ACBlockLootTableProvider::new);
        pack.addProvider(ACLootTableProvider::new);
        pack.addProvider(ACItemTagProvider::new);

        pack.addProvider(ACDynamicRegistries::new);
        pack.addProvider(ACLanguageProvider::new);
        pack.addProvider(ACBiomeTags::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.BIOME, ACBiomes::bootstrap);
        registryBuilder.add(Registries.DAMAGE_TYPE, ACDamageTypes::bootstrap);
        registryBuilder.add(Registries.FEATURE, ACFeatures::bootstrap);
        registryBuilder.add(Registries.PLACED_FEATURE, ACPlacedFeatures::bootstrap);
        registryBuilder.add(Registries.MATERIAL_RULE, CaveSurfaceRules::bootstrap);
    }

    public static class ACDynamicRegistries extends FabricDynamicRegistryProvider {
        public ACDynamicRegistries(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        @Override
        protected void configure(HolderLookup.Provider provider, Entries entries) {
            entries.addAll(provider.lookupOrThrow(Registries.BIOME));
            entries.addAll(provider.lookupOrThrow(Registries.DAMAGE_TYPE));
            entries.addAll(provider.lookupOrThrow(Registries.FEATURE));
            entries.addAll(provider.lookupOrThrow(Registries.PLACED_FEATURE));
            entries.addAll(provider.lookupOrThrow(Registries.MATERIAL_RULE));

        }

        @Override
        public String getName() {
            return "Dynamic Registries for ArcheologicCaverns";
        }
    }
}
