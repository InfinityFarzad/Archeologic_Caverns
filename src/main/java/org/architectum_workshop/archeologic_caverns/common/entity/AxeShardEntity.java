package org.architectum_workshop.archeologic_caverns.common.entity;

import net.fabricmc.loader.impl.lib.sat4j.core.Vec;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.common.init.ACDamageTypes;
import org.architectum_workshop.archeologic_caverns.common.init.ACEntities;

import java.util.ArrayList;
import java.util.List;

public class AxeShardEntity extends AbstractArrow {

    private int timeLeft = 60;
    private Entity target = null;
    private ArrayList<Vec3> woah = new ArrayList<>();


    public AxeShardEntity(EntityType<AxeShardEntity> axeShardEntityEntityType, Level level) {
        super(axeShardEntityEntityType, level);
    }

    public AxeShardEntity(ServerLevel level, LivingEntity owner, ItemStack stack) {
        super(ACEntities.AXE_SHARD, owner, level, stack, null);
        this.setXRot(owner.getXRot());
        this.setYRot(owner.getYRot());
        this.setOwner(owner);
    }

    @Override
    public boolean shouldRender(double camX, double camY, double camZ) {
        return true;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        target=hitResult.getEntity();
        onBreak(hitResult.getLocation());
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
        onBreak(hitResult.getLocation());
    }

    private void onBreak(Vec3 pos) {
        spawnBlockBreakParticles(pos, 4);
        this.level().playSound(null, pos.x, pos.y, pos.z, SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.BLOCKS);
        if (target!=null && owner!=null) {
            if (level() instanceof ServerLevel level) {
                Entity entity = this.getOwner();
                target.hurtServer(level, entity.damageSources().source(ACDamageTypes.AXE_SHARD, entity), 0.5f);
            }
        }

        this.discard();
    }

    private void spawnBlockBreakParticles(Vec3 pos, int particleCount) {
        var particle = new BlockParticleOption(ParticleTypes.BLOCK_CRUMBLE, Blocks.AMETHYST_BLOCK.defaultBlockState());

        for (int i = 0; i < particleCount; i++) {
            this.level().addParticle(particle, pos.x, pos.y, pos.z, random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1));
        }
        if (level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(particle, pos.x, pos.y, pos.z, particleCount, random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), random.nextGaussian()/20.0 * (random.nextBoolean() ? 1 : -1), 1);
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (target!=null) {
            this.setDeltaMovement(target.getDeltaMovement());
            this.timeLeft--;

            if (target instanceof LivingEntity living) {
                if (living.isDeadOrDying()) {
                    this.discard();
                }
            }

        }
        updateTrail();
    }

    public ArrayList<Vec3> getPoints() {
        return woah;
    }

    private void updateTrail() {
        woah.add(this.getPosition(1.0f));
        if (woah.size() > 5) {
            woah.removeFirst();
        }
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(Items.AMETHYST_SHARD);
    }

}
