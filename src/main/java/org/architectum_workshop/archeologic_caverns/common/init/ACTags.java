package org.architectum_workshop.archeologic_caverns.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;

public interface ACTags {

    interface Items {
        TagKey<Item> AMETHYST_TOOL_REPAIRABLE = register("amethyst_tool_repairable");
        TagKey<Item> CLEAVER_STEEL = register("cleaver_steel");
        TagKey<Item> MEAT_CUTTING_TOOL = register("meat_cutting_tool");


        static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, ArcheologicCaverns.id(name));
        }

        static TagKey<Item> registerCompat(String name, String modId) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(modId, name));
        }
    }

    interface Blocks {
        TagKey<Block> SALT_REPLACEABLE = register("salt_replaceable");

        static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, ArcheologicCaverns.id(name));
        }
    }

    static void init() {}
}
