package org.architectum_workshop.archeologic_caverns.common.init.block;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.block.*;
import org.architectum_workshop.archeologic_caverns.common.util.id.RegistryBlock;
import org.architectum_workshop.archeologic_caverns.common.util.id.RegistryBlockItem;
import org.architectum_workshop.archeologic_caverns.common.util.id.RegistryItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static net.minecraft.world.level.block.Blocks.DEEPSLATE;
import static net.minecraft.world.level.block.Blocks.GLASS;

public interface ACBlocks {

    List<Block> TRANSLATED_BLOCKS = new ArrayList<>();

    // Dripstone

    RegistryBlockItem POLISHED_DRIPSTONE = register("polished_dripstone", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK), true);
    RegistryBlockItem POLISHED_DRIPSTONE_STAIRS = createStairsBlock("polished_dripstone_stairs", POLISHED_DRIPSTONE.getBlock());
    RegistryBlockItem POLISHED_DRIPSTONE_SLAB = createSlabBlock("polished_dripstone_slab", POLISHED_DRIPSTONE.getBlock());
    RegistryBlockItem POLISHED_DRIPSTONE_WALL = register("polished_dripstone_wall", WallBlock::new, BlockBehaviour.Properties.of(), true);

    RegistryBlockItem DRIPSTONE_BRICKS = register("dripstone_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK), true);
    RegistryBlockItem DRIPSTONE_BRICK_STAIRS = createStairsBlock("dripstone_brick_stairs", DRIPSTONE_BRICKS.getBlock());
    RegistryBlockItem DRIPSTONE_BRICK_SLAB = createSlabBlock("dripstone_brick_slab", DRIPSTONE_BRICKS.getBlock());
    RegistryBlockItem DRIPSTONE_BRICK_WALL = register("dripstone_brick_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(DRIPSTONE_BRICKS.getBlock()), true);

    RegistryBlockItem DRIPSTONE_TILES = register("dripstone_tiles", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK), true);
    RegistryBlockItem DRIPSTONE_TILE_STAIRS = createStairsBlock("dripstone_tile_stairs", DRIPSTONE_TILES.getBlock());
    RegistryBlockItem DRIPSTONE_TILE_SLAB = createSlabBlock("dripstone_tile_slab", DRIPSTONE_TILES.getBlock());
    RegistryBlockItem DRIPSTONE_TILE_WALL = register("dripstone_tile_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(DRIPSTONE_TILES.getBlock()), true);

    RegistryBlockItem SEEPING_AVENTURINE = register("seeping_aventurine", Block::new, BlockBehaviour.Properties.ofFullCopy(DEEPSLATE));

    RegistryBlockItem AVENTURINE = register("aventurine", Block::new, BlockBehaviour.Properties.ofFullCopy(DEEPSLATE));
    RegistryBlockItem AVENTURINE_STAIRS = createStairsBlock("aventurine_stairs", AVENTURINE.getBlock());
    RegistryBlockItem AVENTURINE_SLAB = createSlabBlock("aventurine_slab", AVENTURINE.getBlock());
    RegistryBlockItem AVENTURINE_WALL = register("aventurine_wall", WallBlock::new, BlockBehaviour.Properties.of(), true);

    RegistryBlockItem POLISHED_AVENTURINE = register("polished_aventurine", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK), true);
    RegistryBlockItem POLISHED_AVENTURINE_STAIRS = createStairsBlock("polished_aventurine_stairs", POLISHED_AVENTURINE.getBlock());
    RegistryBlockItem POLISHED_AVENTURINE_SLAB = createSlabBlock("polished_aventurine_slab", POLISHED_AVENTURINE.getBlock());
    RegistryBlockItem POLISHED_AVENTURINE_WALL = register("polished_aventurine_wall", WallBlock::new, BlockBehaviour.Properties.of(), true);

    RegistryBlockItem AVENTURINE_BRICKS = register("aventurine_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(DEEPSLATE), true);
    RegistryBlockItem AVENTURINE_BRICK_STAIRS = createStairsBlock("aventurine_brick_stairs", AVENTURINE_BRICKS.getBlock());
    RegistryBlockItem AVENTURINE_BRICK_SLAB = createSlabBlock("aventurine_brick_slab", AVENTURINE_BRICKS.getBlock());
    RegistryBlockItem AVENTURINE_BRICK_WALL = register("aventurine_brick_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(AVENTURINE_BRICKS.getBlock()), true);


    RegistryBlockItem CHISELED_DRIPSTONE = register("chiseled_dripstone", Block::new, BlockBehaviour.Properties.ofFullCopy(DRIPSTONE_BRICKS.getBlock()), true);
    RegistryBlockItem AMBER_BLOCK = register("amber_block", Block::new, BlockBehaviour.Properties.ofFullCopy(GLASS).lightLevel((_) -> 12), true);
    RegistryBlockItem AMBER_GLASS = register("amber_glass", Block::new, BlockBehaviour.Properties.ofFullCopy(GLASS).lightLevel((_) -> 12), true);
    RegistryBlockItem AMBER_SPIKE = register("amber_spike", (properties) -> new AmberSpikeBlock(AMBER_BLOCK.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(Blocks.POINTED_DRIPSTONE).randomTicks().lightLevel((_) -> 12));

    // Calcite

    RegistryBlockItem POLISHED_CALCITE = register("polished_calcite", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE), true);
    RegistryBlockItem POLISHED_CALCITE_STAIRS = createStairsBlock("polished_calcite_stairs", POLISHED_CALCITE.getBlock());
    RegistryBlockItem POLISHED_CALCITE_SLAB = createSlabBlock("polished_calcite_slab", POLISHED_CALCITE.getBlock());
    RegistryBlockItem POLISHED_CALCITE_WALL = register("polished_calcite_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(POLISHED_CALCITE.getBlock()), true);

    RegistryBlockItem CALCITE_BRICKS = register("calcite_bricks", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE), true);
    RegistryBlockItem CALCITE_BRICK_STAIRS = createStairsBlock("calcite_brick_stairs", CALCITE_BRICKS.getBlock());
    RegistryBlockItem CALCITE_BRICK_SLAB = createSlabBlock("calcite_brick_slab", CALCITE_BRICKS.getBlock());
    RegistryBlockItem CALCITE_BRICK_WALL = register("calcite_brick_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(CALCITE_BRICKS.getBlock()), true);

    RegistryBlockItem CALCITE_TILES = register("calcite_tiles", BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE));
    RegistryBlockItem CALCITE_TILE_STAIRS = createStairsBlock("calcite_tile_stairs", CALCITE_TILES.getBlock());
    RegistryBlockItem CALCITE_TILE_SLAB = createSlabBlock("calcite_tile_slab", CALCITE_TILES.getBlock());
    RegistryBlockItem CALCITE_TILE_WALL = register("calcite_tile_wall", WallBlock::new, BlockBehaviour.Properties.ofFullCopy(CALCITE_TILES.getBlock()), true);

    RegistryBlockItem CHISELED_CALCITE = register("chiseled_calcite", BlockBehaviour.Properties.ofFullCopy(CALCITE_BRICKS.getBlock()));

    VoxelShape CALCITE_LANTERN_SHAPE_STANDING = Shapes.or(Block.column(10.0, 0.0, 8.0), Block.column(6.0, 8.0, 10.0));
    VoxelShape CALCITE_LANTERN_SHAPE_HANGING = CALCITE_LANTERN_SHAPE_STANDING.move(0.0, 0.0625, 0.0).optimize();
    VoxelShape DEEPSLATE_LANTERN_SHAPE_STANDING = Shapes.or(Block.column(6.0, 0.0, 12.0), Block.column(4.0, 12.0, 13.0));
    VoxelShape DEEPSLATE_LANTERN_SHAPE_HANGING = DEEPSLATE_LANTERN_SHAPE_STANDING.move(0.0, 0.0625, 0.0).optimize();
    VoxelShape SALT_LANTERN_SHAPE = Shapes.or(Block.column(8.0, 0.0, 8.0), Block.column(10.0, 7.0, 11.0));
    VoxelShape DRIPSTONE_LANTERN_SHAPE_STANDING = Shapes.or(Block.column(12.0, 0.0, 6.0), Block.column(6.0, 6.0, 8.0));
    VoxelShape DRIPSTONE_LANTERN_SHAPE_HANGING = DRIPSTONE_LANTERN_SHAPE_STANDING.move(0.0, 0.1365, 0.0).optimize();
    VoxelShape AVENTURINE_LANTERN_SHAPE_STANDING = Shapes.or(Block.column(8.0, 3.0, 8.0), Block.column(10.0, 8.0, 11.0), Block.column(10.0, 0.0, 3.0));

    RegistryBlockItem CALCITE_LANTERN = register("calcite_lantern", i -> new ExpandedLanternBlock(i, (state) -> state.getValue(BlockStateProperties.HANGING) ? CALCITE_LANTERN_SHAPE_HANGING : CALCITE_LANTERN_SHAPE_STANDING), BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN));
    RegistryBlockItem DEEPSLATE_LANTERN = register("deepslate_lantern", i -> new ExpandedLanternBlock(i, (state) -> state.getValue(BlockStateProperties.HANGING) ? DEEPSLATE_LANTERN_SHAPE_HANGING : DEEPSLATE_LANTERN_SHAPE_STANDING), BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel((_) -> 6));
    RegistryBlockItem DRIPSTONE_LANTERN = register("dripstone_lantern", i -> new ExpandedLanternBlock(i, (state) -> state.getValue(BlockStateProperties.HANGING) ? DRIPSTONE_LANTERN_SHAPE_HANGING : DRIPSTONE_LANTERN_SHAPE_STANDING), BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN));
    RegistryBlockItem SALT_LANTERN = register("salt_lantern", i -> new ExpandedLanternBlock(i, (_) -> SALT_LANTERN_SHAPE), BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN));
    RegistryBlockItem AVENTURINE_LANTERN = register("aventurine_lantern", i -> new ExpandedLanternBlock(i, (_) -> AVENTURINE_LANTERN_SHAPE_STANDING), BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN));

    RegistryBlockItem CALCITE_PILLAR = register("calcite_pillar", ConnectingPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE));
    RegistryBlockItem DRIPSTONE_PILLAR = register("dripstone_pillar", ConnectingPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK));
    RegistryBlockItem DEEPSLATE_PILLAR = register("deepslate_pillar", ConnectingPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE));

    RegistryBlockItem BRAZIER = register("brazier", BrazierBlock::new, BlockBehaviour.Properties.of().lightLevel(i -> i.getValue(BlockStateProperties.LIT) ? 15 : 0).strength(5).requiresCorrectToolForDrops().sound(SoundType.NETHERITE_BLOCK).noOcclusion());
    RegistryBlockItem SOUL_BRAZIER = register("soul_brazier", g -> new BrazierBlock(g, false), BlockBehaviour.Properties.ofFullCopy(BRAZIER.getBlock()));

    RegistryBlockItem WEATHERED_DEEPSLATE = register("weathered_deepslate", ConnectingPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(DEEPSLATE).forceSolidOn());
    RegistryBlockItem ASH_BLOCK = register("ash_block", Block::new, BlockBehaviour.Properties.of().sound(SoundType.SAND).destroyTime(2));
    RegistryBlockItem ASH = register("ash", AshLayerBlock::new, BlockBehaviour.Properties.of().sound(SoundType.SAND).destroyTime(2));

    //Salt

    RegistryBlockItem SALT_BLOCK = register("salt_block", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.CALCITE));
    RegistryBlockItem SALT_STAIRS = createStairsBlock("salt_stairs", SALT_BLOCK.getBlock());
    RegistryBlockItem SALT_SLAB = createSlabBlock("salt_slab", SALT_BLOCK.getBlock());
    RegistryBlockItem SALT_WALL = createWallBlock("salt_wall", SALT_BLOCK.getBlock());

    RegistryBlockItem SALT_BRICKS = register("salt_bricks", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.CALCITE));
    RegistryBlockItem SALT_BRICK_STAIRS = createStairsBlock("salt_brick_stairs", SALT_BLOCK.getBlock());
    RegistryBlockItem SALT_BRICK_SLAB = createSlabBlock("salt_brick_slab", SALT_BLOCK.getBlock());
    RegistryBlockItem SALT_BRICK_WALL = createWallBlock("salt_brick_wall", SALT_BLOCK.getBlock());

    RegistryBlockItem POLISHED_SALT = register("polished_salt", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.CALCITE));
    RegistryBlockItem POLISHED_SALT_STAIRS = createStairsBlock("polished_salt_stairs", SALT_BLOCK.getBlock());
    RegistryBlockItem POLISHED_SALT_SLAB = createSlabBlock("polished_salt_slab", SALT_BLOCK.getBlock());
    RegistryBlockItem POLISHED_SALT_WALL = createWallBlock("polished_salt_wall", SALT_BLOCK.getBlock());

    RegistryBlockItem POTENT_SALT = register("potent_salt", PotentSaltBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).sound(SoundType.CALCITE));

    RegistryBlockItem SALT_PRESSURE_PLATE = register("salt_pressure_plate", SaltPressurePlateBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE).sound(SoundType.CALCITE));

    RegistryBlockItem MEAT_BLOCK = register("meat_block", MeatBlock::new, BlockBehaviour.Properties.of().noOcclusion().strength(0.3f, 0).sound(SoundType.WET_SPONGE), true);
    RegistryBlockItem FROZEN_MEAT_BLOCK = register("frozen_meat_block", RotatedPillarBlock::new, BlockBehaviour.Properties.ofFullCopy(MEAT_BLOCK.getBlock()).strength(0.5f, 1).sound(SoundType.FROGLIGHT));

    RegistryBlockItem ALTAR = register("altar", SculkAltarBlock::new, BlockBehaviour.Properties.of());
    // October 8, 2026 - 6:08 PM, "are you working on the goon cave mod? -juko_lul"

    /* registry methods */

    private static RegistryBlockItem createWallBlock(String name, Block base) {
        return register(name, WallBlock::new, BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static RegistryBlockItem createSlabBlock(String name, Block base) {
        return register(name, SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static RegistryBlockItem createStairsBlock(String name, Block base) {
        return register(name, properties -> new StairBlock(base.defaultBlockState(), properties), BlockBehaviour.Properties.ofFullCopy(base));
    }

    private static RegistryBlockItem register(String name, BlockBehaviour.Properties properties) {
        return register(name, Block::new, properties, true);
    }

    private static RegistryBlockItem register(String name, BlockBehaviour.Properties properties, boolean shouldRegisterItem) {
        return register(name, Block::new, properties, shouldRegisterItem);
    }

    private static RegistryBlockItem register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        return register(name, blockFactory, properties, true);
    }

    private static RegistryBlockItem register(String name, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties, boolean shouldRegisterItem) {
        ResourceKey<Block> blockKey = keyOfBlock(name);
        Block block = blockFactory.apply(properties.setId(blockKey));
        ResourceKey<Item> itemKey = null;
        BlockItem blockItem = null;
        TRANSLATED_BLOCKS.add(block);

        if (shouldRegisterItem) {
            itemKey = keyOfItem(name);
            blockItem = new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix());
            Registry.register(BuiltInRegistries.ITEM, itemKey, blockItem);
        }
        Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
        return new RegistryBlockItem(new RegistryBlock<>(block, blockKey), shouldRegisterItem ? new RegistryItem<Item>(blockItem, itemKey) : null);
    }

    private static ResourceKey<Block> keyOfBlock(String name) {
        return ResourceKey.create(Registries.BLOCK, ArcheologicCaverns.id(name));
    }

    private static ResourceKey<Item> keyOfItem(String name) {
        return ResourceKey.create(Registries.ITEM, ArcheologicCaverns.id(name));
    }

    static void init() {}
}
