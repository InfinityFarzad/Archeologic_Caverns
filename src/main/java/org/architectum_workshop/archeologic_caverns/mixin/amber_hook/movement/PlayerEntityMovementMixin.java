package org.architectum_workshop.archeologic_caverns.mixin.amber_hook.movement;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.util.AmberHookUtil;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class PlayerEntityMovementMixin {

    @Inject(method = "travel", at = @At("HEAD"), cancellable = true)
    private void archeologic_caverns$cancelMovement(Vec3 input, CallbackInfo ci) {
        Player player = (Player) (Object)this;
        if (player instanceof ServerPlayer serverPlayer) {
            AmberHookUtil.handleMovement(player, serverPlayer.getLastClientInput());
        }
    }

}
