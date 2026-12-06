package org.architectum_workshop.archeologic_caverns.mixin.amber_hook.movement.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import org.architectum_workshop.archeologic_caverns.common.util.AmberHookUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class AmberHookMovementInjectionMixin {

    @Shadow
    public abstract Input getLastSentInput();

    @Shadow
    public ClientInput input;

    @Inject(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/ClientInput;tick()V"))
    private void archeologic_caverns$modifyMovement(CallbackInfo ci) {
        AmberHookUtil.handleMovement(Minecraft.getInstance().player, getLastSentInput());
    }

}
