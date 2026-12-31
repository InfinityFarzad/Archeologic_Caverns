package org.architectum_workshop.archeologic_caverns.common.item;

import net.akws.chiseled_lib.common.interfaces.item.CustomAttackItem;
import net.akws.chiseled_lib.common.interfaces.item.CustomEffectsItem;
import net.akws.chiseled_lib.common.payload.EmitterParticlePayload;
import net.akws.chiseled_lib.common.util.NetworkingUtil;
import net.akws.chiseled_lib.common.util.TimerUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.level.Level;
import org.architectum_workshop.archeologic_caverns.client.init.ACParticles;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACAttachments;
import org.architectum_workshop.archeologic_caverns.common.item.impl.ArtifactTooltipImpl;
import org.architectum_workshop.archeologic_caverns.common.util.CleaverUtil;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class CleaverItem extends Item implements CustomAttackItem, CustomEffectsItem, ArtifactTooltipImpl {

    public static final Identifier PLAYER_COMBO_ID = ArcheologicCaverns.id("cleaver_combo_timer");

    public CleaverItem(ToolMaterial material, float attackDamageBaseline, float attackSpeedBaseline, Properties properties) {
        super(properties.durability(1200).axe(material, attackDamageBaseline, attackSpeedBaseline).tool(material, BlockTags.MINEABLE_WITH_AXE, attackDamageBaseline, attackSpeedBaseline, 1.0f).delayedComponent(DataComponents.BLOCK_TRANSFORMER, context -> context.getOrThrow(BlockTransformers.AXE)));
    }
    @Override
    public void onFullAttack(LivingEntity attacker, LivingEntity target, ItemStack stack) {

        if (target.isInvulnerable() || target instanceof ArmorStand) {
            return;
        }
        if (attacker instanceof Player player) {
            int currentCombo = CleaverUtil.getCombo(player);

            if (player.level() instanceof ServerLevel level && !target.isInvulnerableTo(level, player.damageSources().playerAttack(player))) {
                player.setAttached(ACAttachments.PLAYER_COMBO_COUNTER, Math.min(currentCombo + 1, 12));
                TimerUtil.addTimerToPlayer(player, PLAYER_COMBO_ID, (int) CleaverUtil.calculateTimer(player));
                if (currentCombo+1 == 8) {
                    player.playSound(SoundEvents.CREAKING_DEATH);
                }
            }
        }
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        if (owner instanceof Player living) {
            CleaverUtil.modifyDamage(3, living, itemStack);
        }
    }

    @Override
    public boolean canDoSweepingAttack(LivingEntity living, ItemStack stack, boolean cooldownPassed, boolean criticalHit, boolean knockbackAttack) {
        return false;
    }

    @Override
    public ParticleOptions critParticles(Player attacker, ItemStack stack) {
        return ACParticles.BLEEDING_PARTICLE;
    }

    @Override
    public Component getArtifactTooltip(ItemStack stack, Player player) {
        return Component.translatable("tooltip.archeologic_caverns.cleaver_explain").withStyle(ChatFormatting.GRAY);
    }


    @Override
    public boolean hasCustomParticleLogic(ParticleType particleType, ItemStack stack, Player player, Entity target, Level level) {
        return (particleType.equals(ParticleType.CRIT) || particleType.equals(ParticleType.ENCHANTED_CRIT));
    }

    @Override
    public void useCustomParticleLogic(ParticleType particleType, ItemStack stack, Player player, Entity target, Level level) {
        if (particleType.equals(ParticleType.CRIT) || particleType.equals(ParticleType.ENCHANTED_CRIT)) {
            NetworkingUtil.sendPacketToAllNearbyClients(level, new EmitterParticlePayload(target.getId(), critParticles(player, stack)), player.position(), 25);
        }
    }

    @Override
    public List<Integer> getArtifactColour() {
        return List.of(0x963548, 0x5d1c31);
    }
}
