package org.architectum_workshop.archeologic_caverns.common.util;

import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACAttachments;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;
import org.architectum_workshop.archeologic_caverns.common.util.datatype.ClimbPos;

public class AmberHookUtil {

    public static ClimbPos getCurrentHookPos(Player player, InteractionHand hand) {
        if (hand == null || player == null) {
            return null;
        }

        return hand == InteractionHand.OFF_HAND ? player.getAttached(ACAttachments.OFFHAND_HOOK_POS) : player.getAttached(ACAttachments.MAIN_HOOK_POS);
    }

    public static void storeHookPos(Player player, InteractionHand hand, ClimbPos pos) {
        player.setAttached(hand == InteractionHand.MAIN_HAND ? ACAttachments.MAIN_HOOK_POS : ACAttachments.OFFHAND_HOOK_POS, pos);
    }

    public static boolean isUsingAmberHook(Player player) {
        return player.isUsingItem() && player.getUseItem().getItem() == ACItems.AMBER_HOOK.item();
    }

    public static void handleMovement(Player player, Input input) {
        ClimbPos climbPos;
        Vec3 playerPos = player.position();
        Vec3 playerVel = player.getDeltaMovement();
        Vec3 playerLook = player.getViewVector(1.0f);
        Vec3 finalVel;
        double maxDistance = 0.05;
        double gravity = player.getGravity();
        int w = input.forward() ? 1 : 0;

        if (isUsingAmberHook(player)) {
            climbPos = getCurrentHookPos(player, player.getUsedItemHand());
            double distance = playerPos.distanceTo(climbPos.hangPos());
            double disProgress = 1-distance/maxDistance;

            if (playerPos.add(playerLook).distanceTo(climbPos.hangPos()) > maxDistance) {
                finalVel = Vec3.ZERO.add(0, gravity * disProgress, 0);
            } else {
                finalVel = playerLook.scale(w).scale(disProgress);
            }
            finalVel = Vec3.ZERO;
            if (player.level() instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
                serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(serverPlayer.getId(), finalVel));
            }
        }

    }

}
