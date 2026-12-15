package org.architectum_workshop.archeologic_caverns.mixin.amber_hook.movement;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class AmberHookMovementMixin {

    @Inject(method = "aiStep", at = @At("HEAD"))
    private void archeologic_caverns$tick_amber_movement(CallbackInfo ci) {

    }

}
