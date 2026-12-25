package org.architectum_workshop.archeologic_caverns.common.init.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;

public interface ACCreativeTabs {
    ResourceKey<CreativeModeTab> GENERAL_CREATIVE_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ArcheologicCaverns.id("ac_general"));
    ResourceKey<CreativeModeTab> BLOCKSET_CREATIVE_TAB_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ArcheologicCaverns.id("ac_blocksets"));


    CreativeModeTab GENERAL_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("creative_tab.archeologic_caverns.items_tab"))
            .displayItems((_, output) -> {
                output.accept(ACItems.ITEM_OF_TRUE_GAYNESS.item());
                output.accept(ACItems.CLEAVER.item());
                output.accept(ACBlocks.AMBER_GLASS.getBlock());
                output.accept(ACBlocks.AMBER_BLOCK.getBlock());
                output.accept(ACItems.AMBER.item());
                output.accept(ACBlocks.AMBER_SPIKE.getBlock());
                output.accept(ACItems.SHINEWICH.item());
                output.accept(ACBlocks.FROZEN_MEAT_BLOCK.getBlock());
                output.accept(ACBlocks.MEAT_BLOCK.getBlock());
                output.accept(ACItems.MYSTERY_MEAT.item());
                output.accept(ACBlocks.BRAZIER.getBlock());
                output.accept(ACBlocks.SOUL_BRAZIER.getBlock());
                output.accept(ACBlocks.ALTAR.getBlock());
                output.accept(ACBlocks.ASH_BLOCK.getBlock());
                output.accept(ACBlocks.ASH.getBlock());
                output.accept(ACItems.CUPRIC_STEW.item());
                output.accept(ACItems.PLATE_OF_NAILS.item());


            })
            .icon(() -> new ItemStack(ACItems.AMBER.item()))
            .build();

    CreativeModeTab BLOCKSET_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("creative_tab.archeologic_caverns.blocks_tab"))
            .displayItems((_, output) -> {
                output.accept(ACBlocks.DRIPSTONE_BRICKS.getBlock());
                output.accept(ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlock());
                output.accept(ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock());
                output.accept(ACBlocks.DRIPSTONE_BRICK_WALL.getBlock());

                output.accept(ACBlocks.POLISHED_DRIPSTONE.getBlock());
                output.accept(ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlock());
                output.accept(ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlock());
                output.accept(ACBlocks.POLISHED_DRIPSTONE_WALL.getBlock());

                output.accept(ACBlocks.DRIPSTONE_TILES.getBlock());
                output.accept(ACBlocks.DRIPSTONE_TILE_STAIRS.getBlock());
                output.accept(ACBlocks.DRIPSTONE_TILE_SLAB.getBlock());
                output.accept(ACBlocks.DRIPSTONE_TILE_WALL.getBlock());

                output.accept(ACBlocks.CHISELED_DRIPSTONE.getBlock());
                output.accept(ACBlocks.DRIPSTONE_PILLAR.getBlock());
                output.accept(ACBlocks.DRIPSTONE_LANTERN.getBlock());
                output.accept(Blocks.DRIPSTONE_BLOCK);
                output.accept(Items.POINTED_DRIPSTONE);

                output.accept(ACBlocks.CALCITE_BRICKS.getBlock());
                output.accept(ACBlocks.CALCITE_BRICK_STAIRS.getBlock());
                output.accept(ACBlocks.CALCITE_BRICK_SLAB.getBlock());
                output.accept(ACBlocks.CALCITE_BRICK_WALL.getBlock());

                output.accept(ACBlocks.POLISHED_CALCITE.getBlock());
                output.accept(ACBlocks.POLISHED_CALCITE_STAIRS.getBlock());
                output.accept(ACBlocks.POLISHED_CALCITE_SLAB.getBlock());
                output.accept(ACBlocks.POLISHED_CALCITE_WALL.getBlock());

                output.accept(ACBlocks.CALCITE_TILES.getBlock());
                output.accept(ACBlocks.CALCITE_TILE_STAIRS.getBlock());
                output.accept(ACBlocks.CALCITE_TILE_SLAB.getBlock());
                output.accept(ACBlocks.CALCITE_TILE_WALL.getBlock());

                output.accept(ACBlocks.CHISELED_CALCITE.getBlock());
                output.accept(ACBlocks.CALCITE_PILLAR.getBlock());
                output.accept(ACBlocks.CALCITE_LANTERN.getBlock());
                output.accept(Blocks.CALCITE);

                output.accept(Blocks.DEEPSLATE_BRICKS);
                output.accept(Blocks.DEEPSLATE_BRICK_STAIRS);
                output.accept(Blocks.DEEPSLATE_BRICK_SLAB);
                output.accept(Blocks.DEEPSLATE_BRICK_WALL);

                output.accept(Blocks.POLISHED_DEEPSLATE);
                output.accept(Blocks.POLISHED_DEEPSLATE_STAIRS);
                output.accept(Blocks.POLISHED_DEEPSLATE_SLAB);
                output.accept(Blocks.POLISHED_DEEPSLATE_WALL);

                output.accept(Blocks.DEEPSLATE_TILES);
                output.accept(Blocks.DEEPSLATE_TILE_STAIRS);
                output.accept(Blocks.DEEPSLATE_TILE_SLAB);
                output.accept(Blocks.DEEPSLATE_TILE_WALL);

                output.accept(Blocks.COBBLED_DEEPSLATE);
                output.accept(Blocks.COBBLED_DEEPSLATE_STAIRS);
                output.accept(Blocks.COBBLED_DEEPSLATE_SLAB);
                output.accept(Blocks.COBBLED_DEEPSLATE_WALL);

                output.accept(Blocks.CHISELED_DEEPSLATE);
                output.accept(ACBlocks.DEEPSLATE_PILLAR.getBlock());
                output.accept(ACBlocks.DEEPSLATE_LANTERN.getBlock());
                output.accept(Blocks.DEEPSLATE);
                output.accept(ACBlocks.WEATHERED_DEEPSLATE.getBlock());

                output.accept(ACBlocks.AVENTURINE.getBlock());
                output.accept(ACBlocks.SEEPING_AVENTURINE.getBlock());
                output.accept(ACBlocks.AVENTURINE_STAIRS.getBlock());
                output.accept(ACBlocks.AVENTURINE_SLAB.getBlock());
                output.accept(ACBlocks.AVENTURINE_WALL.getBlock());
                output.accept(ACBlocks.POLISHED_AVENTURINE.getBlock());
                output.accept(ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlock());
                output.accept(ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock());
                output.accept(ACBlocks.POLISHED_AVENTURINE_WALL.getBlock());
                output.accept(ACBlocks.AVENTURINE_BRICKS.getBlock());
                output.accept(ACBlocks.AVENTURINE_BRICK_STAIRS.getBlock());
                output.accept(ACBlocks.AVENTURINE_BRICK_SLAB.getBlock());
                output.accept(ACBlocks.AVENTURINE_BRICK_WALL.getBlock());
                output.accept(ACBlocks.AVENTURINE_LANTERN.getBlock());


                output.accept(ACBlocks.SALT_BLOCK.getBlock());
                output.accept(ACBlocks.SALT_STAIRS.getBlock());
                output.accept(ACBlocks.SALT_SLAB.getBlock());
                output.accept(ACBlocks.SALT_WALL.getBlock());

                output.accept(ACBlocks.POLISHED_SALT.getBlock());
                output.accept(ACBlocks.POLISHED_SALT_STAIRS.getBlock());
                output.accept(ACBlocks.POLISHED_SALT_SLAB.getBlock());
                output.accept(ACBlocks.POLISHED_SALT_WALL.getBlock());

                output.accept(ACBlocks.SALT_BRICKS.getBlock());
                output.accept(ACBlocks.SALT_BRICK_STAIRS.getBlock());
                output.accept(ACBlocks.SALT_BRICK_SLAB.getBlock());
                output.accept(ACBlocks.SALT_BRICK_WALL.getBlock());
                output.accept(ACBlocks.SALT_LANTERN.getBlock());

                output.accept(ACBlocks.SALT_PRESSURE_PLATE.getBlock());
                output.accept(ACBlocks.POTENT_SALT.getBlock());



            })
            .icon(() -> new ItemStack(ACBlocks.CHISELED_DRIPSTONE.getBlock()))
            .build();

    static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, GENERAL_CREATIVE_TAB_KEY, GENERAL_CREATIVE_TAB);
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BLOCKSET_CREATIVE_TAB_KEY, BLOCKSET_CREATIVE_TAB);
    }

}
