package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.architectum_workshop.archeologic_caverns.common.init.ACLootTables;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ACLootTableProvider extends SimpleFabricLootTableSubProvider {
    public ACLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, LootContextParamSets.ARCHAEOLOGY);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
        biConsumer.accept(ACLootTables.ASH_CAVES_ARCHEOLOGY, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(ACItems.CLEAVER.item()).setWeight(1).setQuality(20))
                        .add(LootItem.lootTableItem(ACItems.MYSTERY_MEAT.item()).setWeight(15))
                        .add(LootItem.lootTableItem(ACItems.PLATE_OF_NAILS.item()).setWeight(20))
                        .add(LootItem.lootTableItem(ACBlocks.MEAT_BLOCK.getItem()).setWeight(20))
                        .add(LootItem.lootTableItem(ACBlocks.FROZEN_MEAT_BLOCK.getItem()).setWeight(20))
                        .add(LootItem.lootTableItem(Items.FIRE_CHARGE)).add(LootItem.lootTableItem(Items.GUNPOWDER))));
    }
}
