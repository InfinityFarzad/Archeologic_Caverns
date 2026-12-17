package org.architectum_workshop.archeologic_caverns.common.entity.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.TagValueOutput;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlockEntities;
import org.architectum_workshop.archeologic_caverns.common.init.ACItems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SculkAltarBlockEntity extends BlockEntity {

    private final NonNullList<ItemStack> items = NonNullList.createWithCapacity(5);
    private int progress = 0;
    private boolean creating = false;

    public SculkAltarBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ACBlockEntities.SCULK_ALTAR_BLOCK_ENTITY, worldPosition, blockState);
    }

    public void tickRitual(Level level, BlockState state, BlockPos pos) {

        if (progress > 0) {
            progress--;
            creating = true;
        } else {
            if (creating) {
                creating = false;
                items.clear();
            }
        }


    }

    public boolean isCrafting() {
        return creating;
    }

    public boolean canAcceptItem() {
        var list = new ArrayList<>(List.of());
        list.addAll(items);


        return list.size() <= 8;
    }

    public void addItem(ItemStack stack) {
         items.addLast(stack);
    }

    public void triggerRitual() {
        if (isValidRitual() && !isCrafting()) {
            this.progress = 80;
            level.playSound(null, this.getBlockPos(), SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS, 0, 0);
        }
    }

    public void takeItem(Player player, ItemStack stack) {
        addItem(stack.copyAndClear());
    }

    public void removeItem(ItemStack itemStack) {
        items.remove(itemStack);
    }

    public void removeItem(int index) {
        items.remove(index);
    }

    private boolean isValidRitual() {
        HashMap<Identifier, List<ItemStack>> list = new HashMap<>();
        list.put(ArcheologicCaverns.id("gay"), List.of(new ItemStack(ACItems.AMBER), new ItemStack(ACItems.ITEM_OF_TRUE_GAYNESS)));
        for (int i = 0; i < list.size(); i++) {
            Identifier key = list.keySet().stream().toList().get(i);
            List<ItemStack> value = list.get(key);
            System.out.println(value);
            System.out.println(items);
            if (items.stream().allMatch((iten) -> iten.getItem().equals((value.get(items.indexOf(iten)).getItem())))) {
                return true;
            }
        }
        return false;
    }

    public ItemStack getItem(int index) {
        return items.get(index);
    }

    public CompoundTag getUpdateTag(final HolderLookup.Provider registries) {
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(this.problemPath(), ArcheologicCaverns.LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, registries);
            ContainerHelper.saveAllItems(output, this.items, true);
            return output.buildResult();
        }
    }
}
