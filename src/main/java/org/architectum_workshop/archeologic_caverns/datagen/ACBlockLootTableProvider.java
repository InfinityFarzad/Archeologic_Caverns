package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.ACItems;

import java.util.concurrent.CompletableFuture;

public class ACBlockLootTableProvider extends FabricBlockLootSubProvider {
    protected ACBlockLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ACBlocks.CALCITE_BRICKS);
        add(ACBlocks.CALCITE_BRICK_SLAB, createSlabItemTable(ACBlocks.CALCITE_BRICK_SLAB));
        dropSelf(ACBlocks.CALCITE_BRICK_STAIRS);
        dropSelf(ACBlocks.CALCITE_BRICK_WALL);
        dropSelf(ACBlocks.CALCITE_PILLAR);
        dropSelf(ACBlocks.DRIPSTONE_BRICKS);
        add(ACBlocks.DRIPSTONE_BRICK_SLAB, createSlabItemTable(ACBlocks.DRIPSTONE_BRICK_SLAB));
        dropSelf(ACBlocks.DRIPSTONE_BRICK_STAIRS);
        dropSelf(ACBlocks.DRIPSTONE_BRICK_WALL);
        dropSelf(ACBlocks.BRAZIER);
        dropSelf(ACBlocks.SOUL_BRAZIER);

        dropSelf(ACBlocks.AVENTURINE);
        dropSelf(ACBlocks.AVENTURINE_WALL);
        dropSelf(ACBlocks.AVENTURINE_STAIRS);
        add(ACBlocks.AVENTURINE_SLAB, createSlabItemTable(ACBlocks.POLISHED_AVENTURINE_SLAB));

        dropSelf(ACBlocks.POLISHED_AVENTURINE);
        dropSelf(ACBlocks.POLISHED_AVENTURINE_WALL);
        dropSelf(ACBlocks.POLISHED_AVENTURINE_STAIRS);
        add(ACBlocks.POLISHED_AVENTURINE_SLAB, createSlabItemTable(ACBlocks.POLISHED_AVENTURINE_SLAB));

        dropSelf(ACBlocks.AVENTURINE_BRICKS);
        add(ACBlocks.AVENTURINE_BRICK_SLAB, createSlabItemTable(ACBlocks.AVENTURINE_BRICK_SLAB));
        dropSelf(ACBlocks.AVENTURINE_BRICK_STAIRS);
        dropSelf(ACBlocks.AVENTURINE_BRICK_WALL);

        dropSelf(ACBlocks.POLISHED_CALCITE);
        dropSelf(ACBlocks.POLISHED_CALCITE_WALL);
        dropSelf(ACBlocks.POLISHED_CALCITE_STAIRS);
        add(ACBlocks.POLISHED_CALCITE_SLAB, createSlabItemTable(ACBlocks.POLISHED_CALCITE_SLAB));

        dropSelf(ACBlocks.CALCITE_TILES);
        dropSelf(ACBlocks.CALCITE_TILE_WALL);
        dropSelf(ACBlocks.CALCITE_TILE_STAIRS);
        add(ACBlocks.CALCITE_TILE_SLAB, createSlabItemTable(ACBlocks.CALCITE_TILE_SLAB));

        dropSelf(ACBlocks.POLISHED_DRIPSTONE);
        dropSelf(ACBlocks.POLISHED_DRIPSTONE_WALL);
        dropSelf(ACBlocks.POLISHED_DRIPSTONE_STAIRS);
        add(ACBlocks.POLISHED_DRIPSTONE_SLAB, createSlabItemTable(ACBlocks.POLISHED_DRIPSTONE_SLAB));

        dropSelf(ACBlocks.DRIPSTONE_TILES);
        dropSelf(ACBlocks.DRIPSTONE_TILE_WALL);
        dropSelf(ACBlocks.DRIPSTONE_TILE_STAIRS);
        add(ACBlocks.DRIPSTONE_TILE_SLAB, createSlabItemTable(ACBlocks.DRIPSTONE_TILE_SLAB));

        dropSelf(ACBlocks.CHISELED_CALCITE);
        dropSelf(ACBlocks.CHISELED_DRIPSTONE);
        dropSelf(ACBlocks.CALCITE_LANTERN);
        dropSelf(ACBlocks.DEEPSLATE_LANTERN);
        dropSelf(ACBlocks.DRIPSTONE_LANTERN);
        dropSelf(ACBlocks.AVENTURINE_LANTERN);

        add(ACBlocks.AMBER_GLASS, createSingleItemTable(ACItems.AMBER, ConstantValue.exactly(4)));
        dropSelf(ACBlocks.AMBER_BLOCK);

        dropSelf(ACBlocks.SALT_BLOCK);
        dropSelf(ACBlocks.SALT_WALL);
        dropSelf(ACBlocks.SALT_STAIRS);
        add(ACBlocks.SALT_SLAB, createSlabItemTable(ACBlocks.SALT_SLAB));

        dropSelf(ACBlocks.POTENT_SALT);
        dropSelf(ACBlocks.SALT_PRESSURE_PLATE);
    }
}
