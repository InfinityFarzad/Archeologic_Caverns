package org.architectum_workshop.archeologic_caverns.common.util.id;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public record RegistryBlock<T extends Block> (T block, ResourceKey<Block> id) {
}
