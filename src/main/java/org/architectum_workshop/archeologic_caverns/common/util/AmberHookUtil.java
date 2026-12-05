package org.architectum_workshop.archeologic_caverns.common.util;

import net.minecraft.client.player.ClientInput;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.init.ACAttachments;
import org.architectum_workshop.archeologic_caverns.common.init.ACItems;
import org.architectum_workshop.archeologic_caverns.common.item.AmberHookItem;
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
        return player.isUsingItem() && player.getUseItem().getItem() == ACItems.AMBER_HOOK;
    }

    public static void handleMovement(Player player, Input input) {
        Vec3 playerPos = player.position();
        Vec3 playerVel = player.getDeltaMovement();
        double maxDistance = 0.05;

        double gravity = player.getGravity();
        ClimbPos climbPos;

        if (isUsingAmberHook(player)) {
            climbPos = getCurrentHookPos(player, player.getUsedItemHand());
            double distance = climbPos.hangPos().distanceTo(playerPos);
            float pull = (float) (Math.clamp(distance / maxDistance, -1, 1));
            Vec3 vel = playerVel.add(distance >= maxDistance ? playerVel.multiply(-1, -1, -1) : Vec3.ZERO);
            if (player.level() instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {
                serverPlayer.connection.send(new ClientboundSetEntityMotionPacket(serverPlayer.getId(), vel));
            }
            System.out.printf("\n distance : %s |  pull : %2s", distance, pull);
        }

    }

}
