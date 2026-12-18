package org.architectum_workshop.archeologic_caverns.common.util.id;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public record RegistryItem<T extends Item> (T item, ResourceKey<Item> id) {
}
