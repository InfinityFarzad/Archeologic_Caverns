package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.ACItems;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ACRecipeGenerator extends FabricRecipeProvider {
    public ACRecipeGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
                    @Override
                    public void buildRecipes() {
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.DRIPSTONE_BRICKS, 4)
                                .define('#', ACBlocks.POLISHED_DRIPSTONE)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_DRIPSTONE, 4)
                                .define('#', Blocks.DRIPSTONE_BLOCK)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.DRIPSTONE_TILES, 4)
                                .define('#', ACBlocks.DRIPSTONE_BRICKS)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.POINTED_DRIPSTONE))
                                .save(output);

                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.SALT_BRICKS, 4)
                                .define('#', ACBlocks.POLISHED_SALT)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACBlocks.SALT_BLOCK), has(ACBlocks.SALT_BLOCK))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_SALT, 4)
                                .define('#', ACBlocks.SALT_BLOCK)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACBlocks.SALT_BLOCK), has(ACBlocks.SALT_BLOCK))
                                .save(output);

                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_AVENTURINE, 4)
                                .define('#', ACBlocks.AVENTURINE)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACBlocks.AVENTURINE), has(ACBlocks.AVENTURINE))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AVENTURINE_BRICKS, 4)
                                .define('#', ACBlocks.POLISHED_AVENTURINE)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACBlocks.AVENTURINE), has(ACBlocks.AVENTURINE))
                                .save(output);

                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_BRICKS, 4)
                                .define('#', ACBlocks.POLISHED_CALCITE)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.POLISHED_CALCITE, 4)
                                .define('#', Blocks.CALCITE)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_TILES, 4)
                                .define('#', ACBlocks.CALCITE_BRICKS)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                                .save(output);

                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AMBER_GLASS, 1)
                                .define('#', ACItems.AMBER)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACItems.AMBER), has(ACItems.AMBER))
                                .save(output);
                        shaped(RecipeCategory.MISC, ACItems.AMBER, 4)
                                .define('#', ACBlocks.AMBER_GLASS)
                                .pattern("#")
                                .unlockedBy(getHasName(ACBlocks.AMBER_GLASS), has(ACBlocks.AMBER_GLASS))
                                .save(output);
                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.AMBER_BLOCK, 1)
                                .define('#', ACBlocks.AMBER_GLASS)
                                .pattern("##")
                                .pattern("##")
                                .unlockedBy(getHasName(ACItems.AMBER), has(ACItems.AMBER))
                                .save(output);

                        shaped(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CALCITE_PILLAR, 2)
                                .define('#', ACBlocks.POLISHED_CALCITE_SLAB)
                                .pattern("#")
                                .pattern("#")
                                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                                .save(output);

                        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CHISELED_CALCITE, Ingredient.of(ACBlocks.CALCITE_BRICK_SLAB)).unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE)).save(output);
                        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, ACBlocks.CHISELED_DRIPSTONE, Ingredient.of(ACBlocks.DRIPSTONE_BRICK_SLAB)).unlockedBy(getHasName(Items.POINTED_DRIPSTONE), has(Items.POINTED_DRIPSTONE)).save(output);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.CALCITE_LANTERN, 3)
                                .define('#', Blocks.CALCITE)
                                .define('a', Items.AMETHYST_SHARD)
                                .define('c', Items.CHARCOAL)
                                .define('i', Items.IRON_NUGGET)
                                .pattern(" i ")
                                .pattern("aca")
                                .pattern("###")
                                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                                .save(output);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.DEEPSLATE_LANTERN, 3)
                                .define('#', Blocks.COBBLED_DEEPSLATE)
                                .define('a', Items.LAPIS_LAZULI)
                                .define('c', Items.CHARCOAL)
                                .define('i', Items.IRON_NUGGET)
                                .pattern(" i ")
                                .pattern("aca")
                                .pattern("###")
                                .unlockedBy(getHasName(Items.COBBLED_DEEPSLATE), has(Items.COBBLED_DEEPSLATE))
                                .save(output);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.DRIPSTONE_LANTERN, 3)
                                .define('#', Blocks.DRIPSTONE_BLOCK)
                                .define('a', ACItems.AMBER)
                                .define('c', Items.CHARCOAL)
                                .define('i', Items.IRON_NUGGET)
                                .pattern(" i ")
                                .pattern("aca")
                                .pattern("###")
                                .unlockedBy(getHasName(Items.DRIPSTONE_BLOCK), has(Items.DRIPSTONE_BLOCK))
                                .save(output);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.SALT_LANTERN, 3)
                                .define('#', ACBlocks.SALT_BLOCK)
                                .define('a', Items.GLOWSTONE_DUST)
                                .define('c', Items.CHARCOAL)
                                .define('i', Items.IRON_NUGGET)
                                .pattern(" i ")
                                .pattern("aca")
                                .pattern("###")
                                .unlockedBy(getHasName(ACBlocks.SALT_BLOCK), has(ACBlocks.SALT_BLOCK))
                                .save(output);


                        generateDefaultStoneBlockset(output, this, ACBlocks.AVENTURINE, ACBlocks.AVENTURINE_STAIRS, ACBlocks.AVENTURINE_SLAB, ACBlocks.AVENTURINE_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.POLISHED_AVENTURINE, ACBlocks.POLISHED_AVENTURINE_STAIRS, ACBlocks.POLISHED_AVENTURINE_SLAB, ACBlocks.POLISHED_AVENTURINE_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.AVENTURINE_BRICKS, ACBlocks.AVENTURINE_BRICK_STAIRS, ACBlocks.AVENTURINE_BRICK_SLAB, ACBlocks.AVENTURINE_BRICK_WALL);

                        generateDefaultStoneBlockset(output, this, ACBlocks.SALT_BLOCK, ACBlocks.SALT_STAIRS, ACBlocks.SALT_SLAB, ACBlocks.SALT_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.SALT_BRICKS, ACBlocks.SALT_BRICK_STAIRS, ACBlocks.SALT_BRICK_SLAB, ACBlocks.SALT_BRICK_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.POLISHED_SALT, ACBlocks.POLISHED_SALT_STAIRS, ACBlocks.POLISHED_SALT_SLAB, ACBlocks.POLISHED_SALT_WALL);

                        generateDefaultStoneBlockset(output, this, ACBlocks.POLISHED_CALCITE, ACBlocks.POLISHED_CALCITE_STAIRS, ACBlocks.POLISHED_CALCITE_SLAB, ACBlocks.POLISHED_CALCITE_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.CALCITE_TILES, ACBlocks.CALCITE_TILE_STAIRS, ACBlocks.CALCITE_TILE_SLAB, ACBlocks.CALCITE_TILE_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.CALCITE_BRICKS, ACBlocks.CALCITE_BRICK_STAIRS, ACBlocks.CALCITE_BRICK_SLAB, ACBlocks.CALCITE_BRICK_WALL);

                        generateDefaultStoneBlockset(output, this, ACBlocks.DRIPSTONE_BRICKS, ACBlocks.DRIPSTONE_BRICK_STAIRS, ACBlocks.DRIPSTONE_BRICK_SLAB, ACBlocks.DRIPSTONE_BRICK_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.POLISHED_DRIPSTONE, ACBlocks.POLISHED_DRIPSTONE_STAIRS, ACBlocks.POLISHED_DRIPSTONE_SLAB, ACBlocks.POLISHED_DRIPSTONE_WALL);
                        generateDefaultStoneBlockset(output, this, ACBlocks.DRIPSTONE_TILES, ACBlocks.DRIPSTONE_TILE_STAIRS, ACBlocks.DRIPSTONE_TILE_SLAB, ACBlocks.DRIPSTONE_TILE_WALL);

                        createStonecutterRecipe(ACBlocks.SALT_BLOCK,
                                ACBlocks.SALT_STAIRS,
                                ACBlocks.SALT_WALL
                        );
                        createStonecutterRecipe(ACBlocks.POLISHED_SALT,
                                ACBlocks.POLISHED_SALT_STAIRS,
                                ACBlocks.POLISHED_SALT_WALL
                        );
                        createStonecutterRecipe(ACBlocks.SALT_BRICKS,
                                ACBlocks.SALT_BRICK_STAIRS,
                                ACBlocks.SALT_BRICK_WALL
                        );

                        createDoubleStonecutterRecipe(ACBlocks.SALT_BLOCK, ACBlocks.SALT_SLAB);
                        createDoubleStonecutterRecipe(ACBlocks.POLISHED_SALT, ACBlocks.POLISHED_SALT_SLAB);
                        createDoubleStonecutterRecipe(ACBlocks.SALT_BRICKS, ACBlocks.SALT_BRICK_SLAB);

                        pressurePlate(ACBlocks.SALT_PRESSURE_PLATE, ACBlocks.SALT_BLOCK);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.BRAZIER)
                                .define('i', Items.IRON_NUGGET)
                                .define('t', Items.TORCH)
                                .pattern("iti")
                                .pattern("i i")
                                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                                .save(output);

                        shaped(RecipeCategory.DECORATIONS, ACBlocks.SOUL_BRAZIER)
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


    private void generateDefaultStoneBlockset(RecipeOutput output, RecipeProvider provider, Block base, Block stairs, Block slab, Block wall) {
        provider.wallBuilder(RecipeCategory.BUILDING_BLOCKS, wall, Ingredient.of(base)).unlockedBy(RecipeProvider.getHasName(base), provider.has(base)).save(output);
        provider.stairBuilder(stairs, Ingredient.of(base)).unlockedBy(RecipeProvider.getHasName(base), provider.has(base)).save(output);
        provider.slab(RecipeCategory.BUILDING_BLOCKS, slab, base);
    }

    @Override
    public @NonNull String getName() {
        return "ArcheologicCavernsRecipeGenerator";
    }
}

