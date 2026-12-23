package org.architectum_workshop.archeologic_caverns.common.block;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.architectum_workshop.archeologic_caverns.common.init.ACTags;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACComponents;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;

import java.util.Map;


public class MeatBlock extends RotatedPillarBlock {
    public static final EnumProperty<Quality> QUALITY = EnumProperty.create("meat_quality", MeatBlock.Quality.class);
    public static final IntegerProperty MEAT_STAGE = IntegerProperty.create("meat_stage", 0, 4);

    public MeatBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(QUALITY, Quality.GOOD).setValue(MEAT_STAGE, 0));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int[] sizes = {16, 14, 12, 8, 4};
        int b = sizes[state.getValue(MEAT_STAGE)];
        VoxelShape baseShape = Block.cube(b, b, 16);
        return Shapes.rotateAllAxis(baseShape).get(state.getValue(AXIS));
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        ItemStack stack = new ItemStack(this.asBlock());
        if (!player.preventsBlockDrops()) {
            if (level instanceof ServerLevel server) {
                stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(QUALITY, state.getValue(QUALITY)).with(MEAT_STAGE, state.getValue(MEAT_STAGE)));
                Vec3 position = Vec3.atBottomCenterOf(pos);
                ItemEntity entity = new ItemEntity(level, position.x, position.y, position.z, stack);
                entity.setDefaultPickUpDelay();
                server.addFreshEntity(entity);
            }
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {

        if (itemStack.is(ACTags.Items.MEAT_CUTTING_TOOL)) {
            int stage = state.getValue(MEAT_STAGE);
            boolean gonnaBreak = stage + 1 > 4;

            if (level instanceof ServerLevel server) {
                Vec3 itemPos = Vec3.atCenterOf(pos);
                ItemEntity entity = new ItemEntity(level, itemPos.x, itemPos.y, itemPos.z, gonnaBreak ? new ItemStack(Items.BONE_MEAL, 3) : new ItemStack(ACItems.MYSTERY_MEAT.item(), 2));

                entity.setDefaultPickUpDelay();
                server.addFreshEntity(entity);
                server.setBlockAndUpdate(pos, gonnaBreak ? Blocks.AIR.defaultBlockState() : state.setValue(MEAT_STAGE, stage + 1));
            }
            level.playSound(null, pos, gonnaBreak ? SoundEvents.BONE_BLOCK_BREAK : SoundEvents.WET_SPONGE_PLACE, SoundSource.BLOCKS);
            player.swing(hand, SwingAnimation.DEFAULT, true);
        }
        return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        ItemStack stack = super.getCloneItemStack(level, pos, state, includeData);
        stack.set(DataComponents.BLOCK_STATE, BlockItemStateProperties.EMPTY.with(MEAT_STAGE, state.getValue(MEAT_STAGE)).with(QUALITY, state.getValue(QUALITY)));
        return stack;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(QUALITY, MEAT_STAGE);
    }

    public enum Quality implements StringRepresentable {
        BAD("bad"),
        GOOD("good"),
        EXCELLENT("excellent");

        private final String id;
        public static final EnumCodec<Quality> CODEC = StringRepresentable.fromEnum(Quality::values);
        Quality(String id) {
            this.id = id;
        }

        @Override
        public String getSerializedName() {
            return this.id;
        }
    }
}
