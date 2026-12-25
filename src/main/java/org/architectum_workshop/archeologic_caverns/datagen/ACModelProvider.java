package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;

public class ACModelProvider extends FabricModelProvider {
    public ACModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.family(ACBlocks.POLISHED_DRIPSTONE.getBlock()).slab(ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlock()).stairs(ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlock()).wall(ACBlocks.POLISHED_DRIPSTONE_WALL.getBlock());
        blockModelGenerators.family(ACBlocks.DRIPSTONE_BRICKS.getBlock()).wall(ACBlocks.DRIPSTONE_BRICK_WALL.getBlock()).slab(ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock()).stairs(ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlock());
        blockModelGenerators.family(ACBlocks.DRIPSTONE_TILES.getBlock()).wall(ACBlocks.DRIPSTONE_TILE_WALL.getBlock()).slab(ACBlocks.DRIPSTONE_TILE_SLAB.getBlock()).stairs(ACBlocks.DRIPSTONE_TILE_STAIRS.getBlock());

        blockModelGenerators.family(ACBlocks.AVENTURINE.getBlock()).slab(ACBlocks.AVENTURINE_SLAB.getBlock()).stairs(ACBlocks.AVENTURINE_STAIRS.getBlock()).wall(ACBlocks.AVENTURINE_WALL.getBlock());
        blockModelGenerators.family(ACBlocks.POLISHED_AVENTURINE.getBlock()).slab(ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock()).stairs(ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlock()).wall(ACBlocks.POLISHED_AVENTURINE_WALL.getBlock());
        blockModelGenerators.family(ACBlocks.AVENTURINE_BRICKS.getBlock()).wall(ACBlocks.AVENTURINE_BRICK_WALL.getBlock()).slab(ACBlocks.AVENTURINE_BRICK_SLAB.getBlock()).stairs(ACBlocks.AVENTURINE_BRICK_STAIRS.getBlock());

        blockModelGenerators.family(ACBlocks.POLISHED_CALCITE.getBlock()).slab(ACBlocks.POLISHED_CALCITE_SLAB.getBlock()).stairs(ACBlocks.POLISHED_CALCITE_STAIRS.getBlock()).wall(ACBlocks.POLISHED_CALCITE_WALL.getBlock());
        blockModelGenerators.family(ACBlocks.CALCITE_BRICKS.getBlock()).wall(ACBlocks.CALCITE_BRICK_WALL.getBlock()).slab(ACBlocks.CALCITE_BRICK_SLAB.getBlock()).stairs(ACBlocks.CALCITE_BRICK_STAIRS.getBlock());
        blockModelGenerators.family(ACBlocks.CALCITE_TILES.getBlock()).wall(ACBlocks.CALCITE_TILE_WALL.getBlock()).slab(ACBlocks.CALCITE_TILE_SLAB.getBlock()).stairs(ACBlocks.CALCITE_TILE_STAIRS.getBlock());

        blockModelGenerators.createTrivialBlock(ACBlocks.CHISELED_DRIPSTONE.getBlock(), TexturedModel.COLUMN);
        blockModelGenerators.createTrivialBlock(ACBlocks.CHISELED_CALCITE.getBlock(), TexturedModel.COLUMN);

        blockModelGenerators.family(ACBlocks.SALT_BLOCK.getBlock()).slab(ACBlocks.SALT_SLAB.getBlock()).stairs(ACBlocks.SALT_STAIRS.getBlock()).wall(ACBlocks.SALT_WALL.getBlock()).pressurePlate(ACBlocks.SALT_PRESSURE_PLATE.getBlock());
        blockModelGenerators.family(ACBlocks.SALT_BRICKS.getBlock()).wall(ACBlocks.SALT_BRICK_WALL.getBlock()).slab(ACBlocks.SALT_BRICK_SLAB.getBlock()).stairs(ACBlocks.SALT_BRICK_STAIRS.getBlock());
        blockModelGenerators.family(ACBlocks.POLISHED_SALT.getBlock()).wall(ACBlocks.POLISHED_SALT_WALL.getBlock()).slab(ACBlocks.POLISHED_SALT_SLAB.getBlock()).stairs(ACBlocks.POLISHED_SALT_STAIRS.getBlock());
        blockModelGenerators.createTrivialCube(ACBlocks.POTENT_SALT.getBlock());
        blockModelGenerators.createTrivialCube(ACBlocks.AMBER_GLASS.getBlock());
        blockModelGenerators.createTrivialCube(ACBlocks.SEEPING_AVENTURINE.getBlock());
        blockModelGenerators.createSpeleothem(ACBlocks.AMBER_SPIKE.getBlock());
        blockModelGenerators.createAxisAlignedPillarBlock(ACBlocks.FROZEN_MEAT_BLOCK.getBlock(), TexturedModel.COLUMN);

        //createAsh(blockModelGenerators);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(ACBlocks.CALCITE_LANTERN.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACBlocks.DEEPSLATE_LANTERN.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACBlocks.DRIPSTONE_LANTERN.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACBlocks.SALT_LANTERN.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACBlocks.AVENTURINE_LANTERN.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(ACItems.AMBER.item(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACItems.ITEM_OF_TRUE_GAYNESS.item(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACBlocks.AMBER_SPIKE.getItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ACItems.MYSTERY_MEAT.item(), ModelTemplates.FLAT_ITEM);
    }

}
