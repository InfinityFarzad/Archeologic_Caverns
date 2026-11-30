package org.architectum_workshop.archeologic_caverns.mixin.amber_hook.movement;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.architectum_workshop.archeologic_caverns.common.util.AmberHookUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class AmberHookJumpPermissionMixin {

    @Inject(method = "onGround", at = @At("HEAD"), cancellable = true)
    private void archeologic_caverns$allowJump(CallbackInfoReturnable<Boolean> cir) {
        Entity entity = (Entity) (Object)this;
        if (entity instanceof Player player && AmberHookUtil.isUsingAmberHook(player)) {
            cir.setReturnValue(true);
        }
    }

}
