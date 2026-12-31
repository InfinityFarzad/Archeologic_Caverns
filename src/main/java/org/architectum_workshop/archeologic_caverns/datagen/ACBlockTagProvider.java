package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;

import java.util.concurrent.CompletableFuture;

public class ACBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {

    public ACBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.WALLS)
                .add(
                        ACBlocks.POLISHED_DRIPSTONE_WALL.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_WALL.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_WALL.getBlockKey()
                ).add(
                        ACBlocks.POLISHED_CALCITE_WALL.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_WALL.getBlockKey(),
                        ACBlocks.CALCITE_TILE_WALL.getBlockKey()
                ).add(
                        ACBlocks.POLISHED_SALT_WALL.getBlockKey(),
                        ACBlocks.SALT_BRICK_WALL.getBlockKey(),
                        ACBlocks.SALT_WALL.getBlockKey()
                ).add(
                        ACBlocks.POLISHED_AVENTURINE_WALL.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_WALL.getBlockKey(),
                        ACBlocks.AVENTURINE_WALL.getBlockKey()
                )
        ;

        builder(BlockTags.SPELEOTHEMS).add(ACBlocks.AMBER_SPIKE.getBlockKey());

        builder(BlockTags.SLABS)
                .add(
                        ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_SLAB.getBlockKey()
                ).add(
                        ACBlocks.POLISHED_CALCITE_SLAB.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.CALCITE_TILE_SLAB.getBlockKey()
                ).add(
                        ACBlocks.SALT_SLAB.getBlockKey(),
                        ACBlocks.SALT_BRICK_SLAB.getBlockKey(),
                        ACBlocks.POLISHED_SALT_SLAB.getBlockKey()
                ).add(
                        ACBlocks.AVENTURINE_SLAB.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE_SLAB.getBlockKey()
                )

        ;

        builder(BlockTags.STAIRS)
                .add(
                        ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_STAIRS.getBlockKey()
                )
                .add(
                        ACBlocks.POLISHED_CALCITE_STAIRS.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.CALCITE_TILE_STAIRS.getBlockKey()
                )
                .add(
                        ACBlocks.SALT_STAIRS.getBlockKey(),
                        ACBlocks.SALT_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_SALT_STAIRS.getBlockKey()
                )
                .add(
                        ACBlocks.AVENTURINE_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_STAIRS.getBlockKey()
                )
        ;

        builder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ACBlocks.ASH.getBlockKey())
                .add(ACBlocks.ASH_BLOCK.getBlockKey());

        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        ACBlocks.WEATHERED_DEEPSLATE.getBlockKey(),
                        ACBlocks.AMBER_SPIKE.getBlockKey(),
                        ACBlocks.POLISHED_DRIPSTONE_WALL.getBlockKey(),
                        ACBlocks.POLISHED_DRIPSTONE.getBlockKey(),
                        ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlockKey(),
                        ACBlocks.POLISHED_CALCITE_WALL.getBlockKey(),
                        ACBlocks.POLISHED_CALCITE.getBlockKey(),
                        ACBlocks.POLISHED_CALCITE_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_CALCITE_SLAB.getBlockKey(),
                        ACBlocks.POLISHED_SALT_WALL.getBlockKey(),
                        ACBlocks.POLISHED_SALT.getBlockKey(),
                        ACBlocks.POLISHED_SALT_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_SALT_SLAB.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE_WALL.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlockKey(),
                        ACBlocks.POLISHED_AVENTURINE_SLAB.getBlockKey()

                )
                .add(
                        ACBlocks.DRIPSTONE_BRICKS.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_WALL.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.CALCITE_BRICKS.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_WALL.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.CALCITE_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.SALT_BRICKS.getBlockKey(),
                        ACBlocks.SALT_BRICK_WALL.getBlockKey(),
                        ACBlocks.SALT_BRICK_SLAB.getBlockKey(),
                        ACBlocks.SALT_BRICK_STAIRS.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICKS.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_WALL.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_SLAB.getBlockKey(),
                        ACBlocks.AVENTURINE_BRICK_STAIRS.getBlockKey()
                ).add(
                        ACBlocks.DRIPSTONE_TILES.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_WALL.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_SLAB.getBlockKey(),
                        ACBlocks.DRIPSTONE_TILE_STAIRS.getBlockKey(),
                        ACBlocks.CALCITE_TILES.getBlockKey(),
                        ACBlocks.CALCITE_TILE_WALL.getBlockKey(),
                        ACBlocks.CALCITE_TILE_SLAB.getBlockKey(),
                        ACBlocks.CALCITE_TILE_STAIRS.getBlockKey()
                )
                .add(
                        ACBlocks.CHISELED_DRIPSTONE.getBlockKey(),
                        ACBlocks.CHISELED_CALCITE.getBlockKey()
                )
                .add(
                        ACBlocks.CALCITE_PILLAR.getBlockKey(),
                        ACBlocks.DRIPSTONE_PILLAR.getBlockKey(),
                        ACBlocks.DEEPSLATE_PILLAR.getBlockKey()
                )
                .add(
                    ACBlocks.DEEPSLATE_LANTERN.getBlockKey(),
                    ACBlocks.CALCITE_LANTERN.getBlockKey(),
                    ACBlocks.DRIPSTONE_LANTERN.getBlockKey(),
                    ACBlocks.SALT_LANTERN.getBlockKey(),
                    ACBlocks.AVENTURINE_LANTERN.getBlockKey()
                )
                .add(
                        ACBlocks.SALT_BLOCK.getBlockKey(),
                        ACBlocks.SALT_STAIRS.getBlockKey(),
                        ACBlocks.SALT_SLAB.getBlockKey(),
                        ACBlocks.SALT_WALL.getBlockKey(),
                        ACBlocks.POTENT_SALT.getBlockKey(),
                        ACBlocks.SALT_PRESSURE_PLATE.getBlockKey()
                )
                .add(
                        ACBlocks.AVENTURINE_SLAB.getBlockKey(),
                        ACBlocks.AVENTURINE_STAIRS.getBlockKey(),
                        ACBlocks.AVENTURINE.getBlockKey(),
                        ACBlocks.SEEPING_AVENTURINE.getBlockKey(),
                        ACBlocks.AVENTURINE_WALL.getBlockKey()
                )
                .add(
                        ACBlocks.SOUL_BRAZIER.getBlockKey(),
                        ACBlocks.BRAZIER.getBlockKey()
                );
        builder(
                ConventionalBlockTags.STONES
        ).add(ACBlocks.AVENTURINE.getBlockKey(), ACBlocks.SEEPING_AVENTURINE.getBlockKey());
        builder(BlockTags.LANTERNS).add(ACBlocks.DEEPSLATE_LANTERN.getBlockKey(), ACBlocks.CALCITE_LANTERN.getBlockKey(), ACBlocks.DRIPSTONE_LANTERN.getBlockKey(), ACBlocks.SALT_LANTERN.getBlockKey(), ACBlocks.AVENTURINE_LANTERN.getBlockKey());
        builder(ACTags.Blocks.SALT_REPLACEABLE).add(BlockItemIds.SAND).add(BlockItemIds.GRAVEL);
    }
}
