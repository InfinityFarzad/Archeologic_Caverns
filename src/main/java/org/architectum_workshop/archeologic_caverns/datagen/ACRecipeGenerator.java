package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ACRecipeGenerator extends FabricRecipeProvider {
    public ACRecipeGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.DRIPSTONE_BRICKS.getBlock(), 4)
                        .define('#', ACBlocks.POLISHED_DRIPSTONE.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_DRIPSTONE.getBlock(), 4)
                        .define('#', Blocks.DRIPSTONE_BLOCK)
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.DRIPSTONE_TILES.getBlock(), 4)
                        .define('#', ACBlocks.DRIPSTONE_BRICKS.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.SALT_BRICKS.getBlock(), 4)
                        .define('#', ACBlocks.POLISHED_SALT.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACBlocks.SALT_BLOCK.getBlock()), has(ACBlocks.SALT_BLOCK.getBlock()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_SALT.getBlock(), 4)
                        .define('#', ACBlocks.SALT_BLOCK.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACBlocks.SALT_BLOCK.getBlock()), has(ACBlocks.SALT_BLOCK.getBlock()))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_AVENTURINE.getBlock(), 4)
                        .define('#', ACBlocks.AVENTURINE.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACBlocks.AVENTURINE.getBlock()), has(ACBlocks.AVENTURINE.getBlock()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AVENTURINE_BRICKS.getBlock(), 4)
                        .define('#', ACBlocks.POLISHED_AVENTURINE.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACBlocks.AVENTURINE.getBlock()), has(ACBlocks.AVENTURINE.getBlock()))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_BRICKS.getBlock(), 4)
                        .define('#', ACBlocks.POLISHED_CALCITE.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_CALCITE.getBlock(), 4)
                        .define('#', Blocks.CALCITE)
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_TILES.getBlock(), 4)
                        .define('#', ACBlocks.CALCITE_BRICKS.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AMBER_GLASS.getBlock(), 1)
                        .define('#', ACItems.AMBER.item())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACItems.AMBER.item()), has(ACItems.AMBER.item()))
                        .save(output);
                shaped(RecipeCategory.MISC, ACItems.AMBER.item(), 4)
                        .define('#', ACBlocks.AMBER_GLASS.getBlock())
                        .pattern("#")
                        .unlockedBy(getHasName(ACBlocks.AMBER_GLASS.getBlock()), has(ACBlocks.AMBER_GLASS.getBlock()))
                        .save(output);
                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AMBER_BLOCK.getBlock(), 1)
                        .define('#', ACBlocks.AMBER_GLASS.getBlock())
                        .pattern("##")
                        .pattern("##")
                        .unlockedBy(getHasName(ACItems.AMBER.item()), has(ACItems.AMBER.item()))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_PILLAR.getBlock(), 2)
                        .define('#', ACBlocks.POLISHED_CALCITE_SLAB.getBlock())
                        .pattern("#")
                        .pattern("#")
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CHISELED_CALCITE.getBlock(), Ingredient.of(ACBlocks.CALCITE_BRICK_SLAB.getBlock())).unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE)).save(output);
                chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CHISELED_DRIPSTONE.getBlock(), Ingredient.of(ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock())).unlockedBy(getHasName(Items.POINTED_DRIPSTONE), has(Items.POINTED_DRIPSTONE)).save(output);

                shaped(RecipeCategory.DECORATIONS, ACBlocks.CALCITE_LANTERN.getBlock(), 3)
                        .define('#', Blocks.CALCITE)
                        .define('a', Items.AMETHYST_SHARD)
                        .define('c', Items.CHARCOAL)
                        .define('i', Items.IRON_NUGGET)
                        .pattern(" i ")
                        .pattern("aca")
                        .pattern("###")
                        .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ACBlocks.DEEPSLATE_LANTERN.getBlock(), 3)
                        .define('#', Blocks.COBBLED_DEEPSLATE)
                        .define('a', Items.LAPIS_LAZULI)
                        .define('c', Items.CHARCOAL)
                        .define('i', Items.IRON_NUGGET)
                        .pattern(" i ")
                        .pattern("aca")
                        .pattern("###")
                        .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ACBlocks.DRIPSTONE_LANTERN.getBlock(), 3)
                        .define('#', Blocks.DRIPSTONE_BLOCK)
                        .define('a', ACItems.AMBER.item())
                        .define('c', Items.CHARCOAL)
                        .define('i', Items.IRON_NUGGET)
                        .pattern(" i ")
                        .pattern("aca")
                        .pattern("###")
                        .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.DRIPSTONE_BLOCK))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ACBlocks.SALT_LANTERN.getBlock(), 3)
                        .define('#', ACBlocks.SALT_BLOCK.getBlock())
                        .define('a', Items.GLOWSTONE_DUST)
                        .define('c', Items.CHARCOAL)
                        .define('i', Items.IRON_NUGGET)
                        .pattern(" i ")
                        .pattern("aca")
                        .pattern("###")
                        .unlockedBy(getHasName(ACBlocks.SALT_BLOCK.getBlock()), has(ACBlocks.SALT_BLOCK.getBlock()))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.SEEPING_AVENTURINE.getBlock(), 2)
                        .define('#', ACBlocks.AVENTURINE.getBlock())
                        .define('A', ACItems.AMBER.item())
                        .pattern("#A")
                        .pattern("A#")
                        .unlockedBy(getHasName(ACBlocks.AVENTURINE.getBlock()), has(ACBlocks.AVENTURINE.getBlock()))
                        .save(output);
                shapeless(RecipeCategory.BUILDING_BLOCKS, ACBlocks.ASH_BLOCK.getBlock(), 1)
                        .requires(ACBlocks.ASH.getItem(), 8)
                        .unlockedBy(getHasName(ACBlocks.ASH_BLOCK.getBlock()), has(ACBlocks.ASH_BLOCK.getBlock()))
                        .save(output);

                generateDefaultStoneBlockSet(output, this, ACBlocks.AVENTURINE.getBlock(), ACBlocks.AVENTURINE_STAIRS.getBlock(), ACBlocks.AVENTURINE_SLAB.getBlock(), ACBlocks.AVENTURINE_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.POLISHED_AVENTURINE.getBlock(), ACBlocks.POLISHED_AVENTURINE_STAIRS.getBlock(), ACBlocks.POLISHED_AVENTURINE_SLAB.getBlock(), ACBlocks.POLISHED_AVENTURINE_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.AVENTURINE_BRICKS.getBlock(), ACBlocks.AVENTURINE_BRICK_STAIRS.getBlock(), ACBlocks.AVENTURINE_BRICK_SLAB.getBlock(), ACBlocks.AVENTURINE_BRICK_WALL.getBlock());

                generateDefaultStoneBlockSet(output, this, ACBlocks.SALT_BLOCK.getBlock(), ACBlocks.SALT_STAIRS.getBlock(), ACBlocks.SALT_SLAB.getBlock(), ACBlocks.SALT_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.SALT_BRICKS.getBlock(), ACBlocks.SALT_BRICK_STAIRS.getBlock(), ACBlocks.SALT_BRICK_SLAB.getBlock(), ACBlocks.SALT_BRICK_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.POLISHED_SALT.getBlock(), ACBlocks.POLISHED_SALT_STAIRS.getBlock(), ACBlocks.POLISHED_SALT_SLAB.getBlock(), ACBlocks.POLISHED_SALT_WALL.getBlock());

                generateDefaultStoneBlockSet(output, this, ACBlocks.POLISHED_CALCITE.getBlock(), ACBlocks.POLISHED_CALCITE_STAIRS.getBlock(), ACBlocks.POLISHED_CALCITE_SLAB.getBlock(), ACBlocks.POLISHED_CALCITE_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.CALCITE_TILES.getBlock(), ACBlocks.CALCITE_TILE_STAIRS.getBlock(), ACBlocks.CALCITE_TILE_SLAB.getBlock(), ACBlocks.CALCITE_TILE_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.CALCITE_BRICKS.getBlock(), ACBlocks.CALCITE_BRICK_STAIRS.getBlock(), ACBlocks.CALCITE_BRICK_SLAB.getBlock(), ACBlocks.CALCITE_BRICK_WALL.getBlock());

                generateDefaultStoneBlockSet(output, this, ACBlocks.DRIPSTONE_BRICKS.getBlock(), ACBlocks.DRIPSTONE_BRICK_STAIRS.getBlock(), ACBlocks.DRIPSTONE_BRICK_SLAB.getBlock(), ACBlocks.DRIPSTONE_BRICK_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.POLISHED_DRIPSTONE.getBlock(), ACBlocks.POLISHED_DRIPSTONE_STAIRS.getBlock(), ACBlocks.POLISHED_DRIPSTONE_SLAB.getBlock(), ACBlocks.POLISHED_DRIPSTONE_WALL.getBlock());
                generateDefaultStoneBlockSet(output, this, ACBlocks.DRIPSTONE_TILES.getBlock(), ACBlocks.DRIPSTONE_TILE_STAIRS.getBlock(), ACBlocks.DRIPSTONE_TILE_SLAB.getBlock(), ACBlocks.DRIPSTONE_TILE_WALL.getBlock());

                createStonecutterRecipe(ACBlocks.SALT_BLOCK.getBlock(),
                        ACBlocks.SALT_STAIRS.getBlock(),
                        ACBlocks.SALT_WALL.getBlock()
                );
                createStonecutterRecipe(ACBlocks.POLISHED_SALT.getBlock(),
                        ACBlocks.POLISHED_SALT_STAIRS.getBlock(),
                        ACBlocks.POLISHED_SALT_WALL.getBlock()
                );
                createStonecutterRecipe(ACBlocks.SALT_BRICKS.getBlock(),
                        ACBlocks.SALT_BRICK_STAIRS.getBlock(),
                        ACBlocks.SALT_BRICK_WALL.getBlock()
                );

                createDoubleStonecutterRecipe(ACBlocks.SALT_BLOCK.getBlock(), ACBlocks.SALT_SLAB.getBlock());
                createDoubleStonecutterRecipe(ACBlocks.POLISHED_SALT.getBlock(), ACBlocks.POLISHED_SALT_SLAB.getBlock());
                createDoubleStonecutterRecipe(ACBlocks.SALT_BRICKS.getBlock(), ACBlocks.SALT_BRICK_SLAB.getBlock());

                pressurePlate(ACBlocks.SALT_PRESSURE_PLATE.getBlock(), ACBlocks.SALT_BLOCK.getBlock());

                shaped(RecipeCategory.DECORATIONS, ACBlocks.BRAZIER.getBlock())
                        .define('i', Items.IRON_NUGGET)
                        .define('t', Items.TORCH)
                        .pattern("iti")
                        .pattern("i i")
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output);

                shaped(RecipeCategory.DECORATIONS, ACBlocks.SOUL_BRAZIER.getBlock())
                        .define('i', Items.IRON_NUGGET)
                        .define('t', Items.SOUL_TORCH)
                        .pattern("iti")
                        .pattern("i i")
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output);

            }
            public void createStonecutterRecipe(ItemLike base, ItemLike... results) {
                for (ItemLike result : results) {
                    stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base);
                }
            }
            public void createDoubleStonecutterRecipe(ItemLike base, ItemLike... results) {
                for (ItemLike result : results) {
                    stonecutterResultFromBase(RecipeCategory.BUILDING_BLOCKS, result, base, 2);
                }
            }
        };
    }

    private void generateDefaultStoneBlockSet(RecipeOutput output, RecipeProvider provider, Block base, Block stairs, Block slab, Block wall) {
        provider.wallBuilder(RecipeCategory.BUILDING_BLOCKS, wall, Ingredient.of(base)).unlockedBy(RecipeProvider.getHasName(base), provider.has(base)).save(output);
        provider.stairBuilder(stairs, Ingredient.of(base)).unlockedBy(RecipeProvider.getHasName(base), provider.has(base)).save(output);
        provider.slab(RecipeCategory.BUILDING_BLOCKS, slab, base);
    }

    @Override
    public @NonNull String getName() {
        return "ArcheologicCavernsRecipeGenerator";
    }
}

