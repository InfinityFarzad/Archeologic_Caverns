package org.architectum_workshop.archeologic_caverns.mixin.cleaver;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProvider;
import org.architectum_workshop.archeologic_caverns.common.item.CleaverItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantedCountIncreaseFunction.class)
public abstract class CleaverItemDropBonusMixin {

    @Shadow
    protected abstract boolean hasLimit();

    @Shadow
    @Final
    private int limit;

    @Shadow
    @Final
    private Holder<ContextFloatProvider> count;

    @Inject(method = "run", at = @At("RETURN"))
    private void archeologic_caverns$overrideLootTables(ItemStack itemStack, LootContext context, CallbackInfoReturnable<ItemStack> cir) {
        Entity entity = context.getOptional(LootContextParams.ATTACKING_ENTITY);
        if (entity instanceof LivingEntity livingEntity) {
            if (livingEntity.getWeaponItem().getItem() instanceof CleaverItem) {
                itemStack.grow((int) (this.count.value().getFloat(context) * 3));
                if (hasLimit()) {
                    itemStack.limitSize(limit);
                }
            }
        }
    }


}
