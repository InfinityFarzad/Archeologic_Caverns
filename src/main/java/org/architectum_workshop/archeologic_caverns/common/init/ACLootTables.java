package org.architectum_workshop.archeologic_caverns.common.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;

public interface ACLootTables {

    ResourceKey<LootTable> ASH_CAVES_ARCHEOLOGY = register("archaeology/ash_caves");

    private static ResourceKey<LootTable> register(String name) {
        return ResourceKey.create(Registries.LOOT_TABLE, ArcheologicCaverns.id(name));
    }

    static void init() {}

}
