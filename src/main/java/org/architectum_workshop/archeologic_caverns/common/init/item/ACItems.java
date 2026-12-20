package org.architectum_workshop.archeologic_caverns.common.init.item;

import net.akws.chiseled_lib.common.init.ChiseledLibComponents;
import net.akws.chiseled_lib.common.item.component.ItemHighlightComponent;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.UseEffects;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.item.*;
import org.architectum_workshop.archeologic_caverns.common.util.id.RegistryItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public interface ACItems {

    List<Item> TRANSLATED_ITEMS = new ArrayList<>();

    RegistryItem<Item> AMETHYST_GREATAXE = register("amethyst_axe", properties -> new AmethystGreataxeItem(properties, 9, -3.2f), new Item.Properties().rarity(Rarity.UNCOMMON).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xFFb38ef3, true)));
    RegistryItem<Item> CLEAVER = register("cleaver", i -> new CleaverItem(ACToolMaterials.CLEAVER_STEEL, 3, -2.4f, i), new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).enchantable(22).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xd53c6a, true)));
    RegistryItem<Item> DRIPSTONE_DRILL = register("dripstone_drill", DripstoneDrillItem::new, new Item.Properties().component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xa08d71, true)).rarity(Rarity.UNCOMMON).stacksTo(1));
    RegistryItem<Item> ITEM_OF_TRUE_GAYNESS = register("item_of_true_gayness", ItemOfTrueGaynessItem::new, new Item.Properties().rarity(Rarity.UNCOMMON).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xb38df3, true)).component(ChiseledLibComponents.EMISSIVE_COMPONENT, true));
    RegistryItem<Item> AMBER_HOOK = register("amber_hook", AmberHookItem::new, new Item.Properties().stacksTo(1).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xff9132, true)).component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 20.0f)).rarity(Rarity.UNCOMMON));
    RegistryItem<Item> AMBER = register("amber", Item::new, new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_COAL).component(ChiseledLibComponents.EMISSIVE_COMPONENT, true));

    RegistryItem<Item> SHINEWICH = registerCompatItem("shinewich", Item::new, new Item.Properties().food(ACFoods.SHINEWICH, Consumable.builder().sound(Holder.direct(SoundEvents.SCULK_CATALYST_BREAK)).build()).component(ChiseledLibComponents.EMISSIVE_COMPONENT, true), "farmers_delight");
    RegistryItem<Item> PLATE_OF_NAILS = registerCompatItem("plate_of_nails", Item::new, new Item.Properties().stacksTo(16).food(ACFoods.NAILS, Consumable.builder().sound(Holder.direct(SoundEvents.CHAIN_HIT)).build()).usingConvertsTo(Items.BOWL), "farmers_delight");
    RegistryItem<Item> CUPRIC_STEW = registerCompatItem("cupric_stew", Item::new, new Item.Properties().stacksTo(16).food(ACFoods.CUPRIC, Consumable.builder().sound(Holder.direct(SoundEvents.MOSS_PLACE)).build()).usingConvertsTo(Items.BOWL), "farmers_delight");

    static <T extends Item> RegistryItem<T> registerCompatItem(String name, Function<Item.Properties, T> function, Item.Properties properties, String compatModId) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ArcheologicCaverns.id(name));
        T item = function.apply(properties.setId(itemKey));
        if (FabricLoader.getInstance().isModLoaded(compatModId)) {
            Registry.register(BuiltInRegistries.ITEM, itemKey, item);
            TRANSLATED_ITEMS.add(item);
        }
        return new RegistryItem<>(item, itemKey);
    }

    static <T extends Item> RegistryItem<T> register(String name, Function<Item.Properties, T> function, Item.Properties properties) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, ArcheologicCaverns.id(name));
        T item = function.apply(properties.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        TRANSLATED_ITEMS.add(item);

        return new RegistryItem<>(item, itemKey);
    }

    static void init() {}
}
