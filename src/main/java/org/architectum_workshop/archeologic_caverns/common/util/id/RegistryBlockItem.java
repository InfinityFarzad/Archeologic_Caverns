package org.architectum_workshop.archeologic_caverns.common.util.id;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public record RegistryBlockItem(RegistryBlock<?> registryBlock, RegistryItem<?> registryItem) {

    public Block getBlock() {
        return registryBlock.block();
    }

    public Item getItem() {
        return registryItem.item();
    }

    public ResourceKey<Block> getBlockKey() {
        return registryBlock.id();
    }

    public ResourceKey<Item> getItemKey() {
        return registryItem.id();
    }

    public BlockState defaultBlockState() {
        return getBlock().defaultBlockState();
    }

}
