package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;

import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public class ACBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected ACBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ACBlocks.CALCITE_BRICKS.getBlock());
        add(ACBlocks.CALCITE_BRICK_SLAB.getBlock(), createSlabItemTable(ACBlocks.CALCITE_BRICK_SLAB.getBlock()));
        dropSelf(ACBlocks.CALCITE_BRICK_STAIRS.getBlock());
        dropSelf(ACBlocks.CALCITE_BRICK_WALL.getBlock());
        dropSelf(ACBlocks.CALCITE_PILLAR.getBlock());
        dropSelf(ACBlocks.DRIPSTONE_BRICKS.getBlock());
        add(ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock(), createSlabItemTable(ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock()));
        dropSelf(ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlock());
        dropSelf(ACBlocks.DRIPSTONE_BRICK_WALL.getBlock());
        dropSelf(ACBlocks.BRAZIER.getBlock());
        dropSelf(ACBlocks.SOUL_BRAZIER.getBlock());
        dropSelf(ACBlocks.AMBER_SPIKE.getBlock());

        dropSelf(ACBlocks.AVENTURINE.getBlock());
        dropSelf(ACBlocks.AVENTURINE_WALL.getBlock());
        dropSelf(ACBlocks.AVENTURINE_STAIRS.getBlock());
        add(ACBlocks.AVENTURINE_SLAB.getBlock(), createSlabItemTable(ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock()));

        dropSelf(ACBlocks.POLISHED_AVENTURINE.getBlock());
        dropSelf(ACBlocks.POLISHED_AVENTURINE_WALL.getBlock());
        dropSelf(ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlock());
        add(ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock(), createSlabItemTable(ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock()));

        dropSelf(ACBlocks.AVENTURINE_BRICKS.getBlock());
        add(ACBlocks.AVENTURINE_BRICK_SLAB.getBlock(), createSlabItemTable(ACBlocks.AVENTURINE_BRICK_SLAB.getBlock()));
        dropSelf(ACBlocks.AVENTURINE_BRICK_STAIRS.getBlock());
        dropSelf(ACBlocks.AVENTURINE_BRICK_WALL.getBlock());

        dropSelf(ACBlocks.POLISHED_CALCITE.getBlock());
        dropSelf(ACBlocks.POLISHED_CALCITE_WALL.getBlock());
        dropSelf(ACBlocks.POLISHED_CALCITE_STAIRS.getBlock());
        add(ACBlocks.POLISHED_CALCITE_SLAB.getBlock(), createSlabItemTable(ACBlocks.POLISHED_CALCITE_SLAB.getBlock()));

        dropSelf(ACBlocks.CALCITE_TILES.getBlock());
        dropSelf(ACBlocks.CALCITE_TILE_WALL.getBlock());
        dropSelf(ACBlocks.CALCITE_TILE_STAIRS.getBlock());
        add(ACBlocks.CALCITE_TILE_SLAB.getBlock(), createSlabItemTable(ACBlocks.CALCITE_TILE_SLAB.getBlock()));

        dropSelf(ACBlocks.POLISHED_DRIPSTONE.getBlock());
        dropSelf(ACBlocks.POLISHED_DRIPSTONE_WALL.getBlock());
        dropSelf(ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlock());
        add(ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlock(), createSlabItemTable(ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlock()));

        dropSelf(ACBlocks.DRIPSTONE_TILES.getBlock());
        dropSelf(ACBlocks.DRIPSTONE_TILE_WALL.getBlock());
        dropSelf(ACBlocks.DRIPSTONE_TILE_STAIRS.getBlock());
        add(ACBlocks.DRIPSTONE_TILE_SLAB.getBlock(), createSlabItemTable(ACBlocks.DRIPSTONE_TILE_SLAB.getBlock()));

        dropSelf(ACBlocks.CHISELED_CALCITE.getBlock());
        dropSelf(ACBlocks.CHISELED_DRIPSTONE.getBlock());
        dropSelf(ACBlocks.CALCITE_LANTERN.getBlock());
        dropSelf(ACBlocks.DEEPSLATE_LANTERN.getBlock());
        dropSelf(ACBlocks.DRIPSTONE_LANTERN.getBlock());
        dropSelf(ACBlocks.AVENTURINE_LANTERN.getBlock());

        add(ACBlocks.AMBER_GLASS.getBlock(), createSingleItemTableWithSilkTouch(ACBlocks.AMBER_GLASS.getBlock(), ACItems.AMBER.item(), ContextIntProviders.exactly(4)));
        dropSelf(ACBlocks.AMBER_BLOCK.getBlock());
        dropSelf(ACBlocks.SEEPING_AVENTURINE.getBlock());

        dropSelf(ACBlocks.FROZEN_MEAT_BLOCK.getBlock());
        dropSelf(ACBlocks.SALT_BLOCK.getBlock());
        dropSelf(ACBlocks.SALT_WALL.getBlock());
        dropSelf(ACBlocks.SALT_STAIRS.getBlock());
        add(ACBlocks.SALT_SLAB.getBlock(), createSlabItemTable(ACBlocks.SALT_SLAB.getBlock()));

        dropSelf(ACBlocks.POTENT_SALT.getBlock());
        dropSelf(ACBlocks.SALT_PRESSURE_PLATE.getBlock());

        dropSelf(ACBlocks.WEATHERED_DEEPSLATE.getBlock());
        add(ACBlocks.ASH.getBlock(), LootTable.lootTable().withPool(LootPool.lootPool().add((LootPoolEntryContainer.Builder<?>) this.applyExplosionDecay(ACBlocks.ASH.getBlock(),
                LootItem.lootTableItem(ACBlocks.ASH.getBlock()).apply(IntStream.rangeClosed(1, 8).boxed().toList(), (value) -> SetItemCountFunction.setCount(ContextIntProviders.exactly(value)).when(MatchBlock.blockMatches(blocks, ACBlocks.ASH.getBlock(), StatePropertiesPredicate.Builder.properties().hasProperty(SnowLayerBlock.LAYERS, value))))))));
        dropSelf(ACBlocks.ASH_BLOCK.getBlock());
    }
}
