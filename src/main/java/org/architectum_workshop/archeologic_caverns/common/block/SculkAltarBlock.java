package org.architectum_workshop.archeologic_caverns.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.architectum_workshop.archeologic_caverns.common.entity.block.SculkAltarBlockEntity;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlockEntities;
import org.jspecify.annotations.Nullable;

public class SculkAltarBlock extends BaseEntityBlock {

    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;

    public static final MapCodec<SculkAltarBlock> CODEC = simpleCodec(SculkAltarBlock::new);
    public static final VoxelShape SHAPE = box(0, 0, 0, 16, 6, 16);

    public SculkAltarBlock(Properties properties) {
        super(properties);
        this.registerDefaultState((BlockState)this.defaultBlockState().setValue(FACING, Direction.SOUTH));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE.getFaceShape(state.getValue(FACING));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        SculkAltarBlockEntity entity = (SculkAltarBlockEntity) level.getBlockEntity(pos);

        if (itemStack.is(Items.FLINT_AND_STEEL)) {
            entity.triggerRitual();
            itemStack.hurtWithoutBreaking(1, player);
        } else {
            if (entity.canAcceptItem() && !itemStack.isEmpty()) {
                entity.takeItem(player, itemStack);
            }

        }





        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {

        if (level instanceof ServerLevel serverLevel) {
            return createTickerHelper(type, ACBlockEntities.SCULK_ALTAR_BLOCK_ENTITY, (this::tickBlock));
        }

        return super.getTicker(level, blockState, type);
    }

    private void tickBlock(Level level, BlockPos blockPos, BlockState state, SculkAltarBlockEntity entity) {
        particleTick(level, blockPos, state, entity);
        entity.tickRitual(level, state, blockPos);
    }

    private void particleTick(Level level, BlockPos pos, BlockState state, SculkAltarBlockEntity entity) {
        if (entity.isCrafting()) {
            Vec3 pos2 = pos.getCenter();
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.ASH, pos2.x, pos2.y, pos2.z, 4, 0,0,0, 2);
            }
        }
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new SculkAltarBlockEntity(worldPosition, blockState);
    }
}
