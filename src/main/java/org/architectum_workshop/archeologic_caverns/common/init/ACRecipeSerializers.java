package org.architectum_workshop.archeologic_caverns.common.init;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.recipe.MeatCompactingCraftingRecipe;

public interface ACRecipeSerializers {

    RecipeSerializer<MeatCompactingCraftingRecipe> MEAT_COMPACTING_CRAFTING_RECIPE_RECIPE_SERIALIZER = createSerializer("meat_compacting_recipe", new RecipeSerializer<>(MapCodec.unit(MeatCompactingCraftingRecipe.INSTANCE), StreamCodec.unit(MeatCompactingCraftingRecipe.INSTANCE)));

    static <T extends Recipe<?>> RecipeSerializer<T> createSerializer(String id, RecipeSerializer<T> recipeSerializer) {
        Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, ArcheologicCaverns.id(id), recipeSerializer);
        return recipeSerializer;
    }

    static void init() {}
}
