package org.architectum_workshop.archeologic_caverns.common.item;

import net.akws.chiseled_lib.common.interfaces.item.CustomAttackItem;
import net.akws.chiseled_lib.common.interfaces.item.CustomEffectsItem;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.entity.AxeShardEntity;
import org.architectum_workshop.archeologic_caverns.common.init.ACComponents;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;
import org.architectum_workshop.archeologic_caverns.common.item.impl.ArtifactTooltipImpl;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class AmethystGreataxeItem extends AxeItem implements ArtifactTooltipImpl, CustomEffectsItem, CustomAttackItem {

    public static final float MAX_AMETHYST_AXE_CHARGE = 40;

    public AmethystGreataxeItem(Properties properties, float attackDamage, float attackSpeed) {
        super(new ToolMaterial(BlockTags.INCORRECT_FOR_COPPER_TOOL, 520, 1561, 0.0f, 15, ACTags.Items.AMETHYST_TOOL_REPAIRABLE), attackDamage, attackSpeed, properties.component(ACComponents.GREATAXE_SHATTERED, 0.f).component(ACComponents.GREATAXE_CHARGE, false));
    }

    @Override
    public boolean canDoSweepingAttack(LivingEntity living, ItemStack stack, boolean cooldownPassed, boolean criticalHit, boolean knockbackAttack) {
        return !knockbackAttack && !criticalHit && cooldownPassed;
    }

    private float getCharge(ItemStack stack) {
        return stack.getOrDefault(ACComponents.GREATAXE_SHATTERED, 0.f);
    }

    private boolean canRegenerateAxe(Player player) {
        return player.hasInfiniteMaterials() || player.getInventory().contains(ACTags.Items.AMETHYST_TOOL_REPAIRABLE);
    }

    private void processAmo(Player player, Level level) {
        Inventory playerInv = player.getInventory();
        int slot = -1;
        boolean found = false;

        if (player.hasInfiniteMaterials()) {
            return;
        }

        for (int i = 0; i < Inventory.INVENTORY_SIZE; i++) {
            ItemStack stack = playerInv.getItem(i);
            if (stack.is(ACTags.Items.AMETHYST_TOOL_REPAIRABLE)) {
                found = true;
                slot = i;
            }
        }

        if (found) {
            ItemStack foundStack = playerInv.getItem(slot);
            playerInv.setItem(slot, foundStack.copyWithCount(foundStack.getCount() - 1));
        }

    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (getCharge(stack) <=0) {
            if (canRegenerateAxe(player)) {
                stack.set(ACComponents.GREATAXE_SHATTERED, 0.f);
                stack.set(ACComponents.GREATAXE_CHARGE, true);
                player.getCooldowns().addCooldown(stack, 15);
                if (level instanceof ServerLevel serverLevel) {
                    processAmo(player, level);
                }
            }
            player.playSound(SoundEvents.AMETHYST_BLOCK_PLACE);

        } else {
            stack.set(ACComponents.GREATAXE_SHATTERED, getCharge(stack) - 10.f);
            player.playSound(SoundEvents.AMETHYST_CLUSTER_HIT);
            player.swing(hand);

            if (level instanceof ServerLevel serverLevel) {
                for (int i = 0; i < 3; i++) {
                    AbstractArrow.spawnProjectileFromRotation(AxeShardEntity::new, serverLevel, stack.copy(), player, 0, 4, 2);
                }
            }

        }

        return super.use(level, player, hand);
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        super.inventoryTick(itemStack, level, owner, slot);
        float i = getCharge(itemStack);

        if (i != MAX_AMETHYST_AXE_CHARGE && itemStack.getOrDefault(ACComponents.GREATAXE_CHARGE, false)) {
            itemStack.set(ACComponents.GREATAXE_SHATTERED, Math.clamp(i + 8, 0, MAX_AMETHYST_AXE_CHARGE));
            level.playSound(null, owner.getX(), owner.getY(), owner.getZ(), SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.PLAYERS);
            Vec3 g = AmethystGreataxeItem.getParticleDir(owner);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.AMETHYST_BLOCK.defaultBlockState()), owner.getX(), owner.getY(), owner.getZ(), 2, g.x * 8, 2.5, g.z * 8, 1);
        } else {
            itemStack.set(ACComponents.GREATAXE_CHARGE, false);
        }

    }

    private static Vec3 getParticleDir(Entity living) {
        var random = living.getRandom();
        return new Vec3(random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1));
    }

    @Override
    public List<Integer> getArtifactColour() {
        return List.of(0xfecbe6, 0xb38ef3);
    }
}
