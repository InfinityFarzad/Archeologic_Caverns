package org.architectum_workshop.archeologic_caverns.common.init;

import net.akws.chiseled_lib.common.init.ChiseledLibComponents;
import net.akws.chiseled_lib.common.item.component.ItemHighlightComponent;
import net.fabricmc.fabric.api.registry.FuelValueEvents;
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
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.item.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public interface ACItems {

    List<Item> TRANSLATED_ITEMS = new ArrayList<>();

    Item AMETHYST_GREATAXE = register("amethyst_axe", properties -> new AmethystGreataxeItem(properties, 9, -3.2f), new Item.Properties().rarity(Rarity.UNCOMMON).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xFFb38ef3, true)));
    Item CLEAVER = register("cleaver", i -> new CleaverItem(ACToolMaterials.CLEAVER_STEEL, 3, -2.4f, i), new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON).enchantable(22).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xd53c6a, true)).component(DataComponents.WEAPON, null));
    Item DRIPSTONE_DRILL = register("dripstone_drill", DripstoneDrillItem::new, new Item.Properties().component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xa08d71, true)).rarity(Rarity.UNCOMMON).stacksTo(1));
    Item ITEM_OF_TRUE_GAYNESS = register("item_of_true_gayness", ItemOfTrueGaynessItem::new, new Item.Properties().rarity(Rarity.UNCOMMON).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xb38df3, true)).component(ChiseledLibComponents.EMISSIVE_COMPONENT, true));
    Item AMBER_HOOK = register("amber_hook", AmberHookItem::new, new Item.Properties().stacksTo(1).component(ChiseledLibComponents.ITEM_HIGHLIGHT, new ItemHighlightComponent(0xff9132, true)).component(DataComponents.USE_EFFECTS, new UseEffects(true, false, 20.0f)).rarity(Rarity.UNCOMMON));
    Item AMBER = register("amber", Item::new, new Item.Properties().component(ChiseledLibComponents.EMISSIVE_COMPONENT, true));

    Item SHINEWICH = register("shinewich", Item::new, new Item.Properties().food(ACFoods.SHINEWICH, Consumable.builder().sound(Holder.direct(SoundEvents.SCULK_CATALYST_BREAK)).build()).component(ChiseledLibComponents.EMISSIVE_COMPONENT, true));
    Item PLATE_OF_NAILS = register("plate_of_nails", Item::new, new Item.Properties().stacksTo(16).food(ACFoods.NAILS, Consumable.builder().sound(Holder.direct(SoundEvents.CHAIN_HIT)).build()).usingConvertsTo(Items.BOWL));
    Item CUPRIC_STEW = register("cupric_stew", Item::new, new Item.Properties().stacksTo(16).food(ACFoods.CUPRIC, Consumable.builder().sound(Holder.direct(SoundEvents.MOSS_PLACE)).build()).usingConvertsTo(Items.BOWL));

    static <T extends Item> T register(String name, Function<Item.Properties, T> factory, Item.Properties itemProperties) {
        ResourceKey<Item> resourceKey = ResourceKey.create(Registries.ITEM, ArcheologicCaverns.id(name));
        T item = factory.apply(itemProperties.setId(resourceKey));
        Registry.register(BuiltInRegistries.ITEM, resourceKey, item);
        TRANSLATED_ITEMS.add(item);
        return item;
    }


    static void init() {
        FuelValueEvents.BUILD.register((builder, _) -> {
            builder.add(ACItems.AMBER, 200);
            builder.add(ACBlocks.AMBER_GLASS, 800);
        });
    }
}
