package org.architectum_workshop.archeologic_caverns.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.ItemIds;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.ItemTags;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;

import java.util.concurrent.CompletableFuture;

public class ACItemTagProvider extends FabricTagsProvider.ItemTagsProvider{

    public ACItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockItemTags.LANTERNS).add(ACBlocks.DEEPSLATE_LANTERN.getItemKey(), ACBlocks.CALCITE_LANTERN.getItemKey(), ACBlocks.DRIPSTONE_LANTERN.getItemKey(), ACBlocks.SALT_LANTERN.getItemKey(), ACBlocks.AVENTURINE_LANTERN.getItemKey());
        builder(ACTags.Items.AMETHYST_TOOL_REPAIRABLE).add(ItemIds.AMETHYST_SHARD);
        builder(ItemTags.AXES).add(ACItems.CLEAVER.id());
    }
}
