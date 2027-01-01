package org.architectum_workshop.archeologic_caverns.common.recipe;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.architectum_workshop.archeologic_caverns.common.init.ACRecipeSerializers;

import java.util.List;

public class MeatCompactingCraftingRecipe extends CustomRecipe {
    public static final MeatCompactingCraftingRecipe INSTANCE = new MeatCompactingCraftingRecipe();

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack bone = ItemStack.EMPTY;

        if (input.items().size() < 2) {
            return false;
        }

        for (ItemStack item : input.items()) {
            if (item.is(Items.BONE) && bone.isEmpty()) {
                bone = item;
            }
            if (item.isEmpty() || !item.is(ConventionalItemTags.RAW_MEAT_FOODS) || (item.is(Items.BONE) && !bone.isEmpty())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {

        var items = input.items();
        List<ItemStack> stackList = items.stream().filter((stack) -> stack.is(ConventionalItemTags.RAW_MEAT_FOODS)).toList();
        // W.I.P
        return null;
    }

    @Override
    public RecipeSerializer<? extends CustomRecipe> getSerializer() {
        return ACRecipeSerializers.MEAT_COMPACTING_CRAFTING_RECIPE_RECIPE_SERIALIZER;
    }
}
