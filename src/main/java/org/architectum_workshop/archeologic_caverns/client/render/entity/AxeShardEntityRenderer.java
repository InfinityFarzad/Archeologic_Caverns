package org.architectum_workshop.archeologic_caverns.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.architectum_workshop.archeologic_caverns.client.render.renderstate.entity.AxeShardRenderState;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.entity.AxeShardEntity;
import org.architectum_workshop.archeologic_caverns.common.init.ACItems;
import org.joml.Quaternionf;


public class AxeShardEntityRenderer extends EntityRenderer<AxeShardEntity, AxeShardRenderState> {

    private final ItemModelResolver itemModelResolver;

    public AxeShardEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public void submit(AxeShardRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {

        poseStack.pushPose();
        Quaternionf rot = new Quaternionf();
        poseStack.mulPose(rot.rotateY((float) Math.toRadians(state.YRot - 90.0F)).rotateZ((float) Math.toDegrees(state.XRot)));
        state.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);


    }

    @Override
    public AxeShardRenderState createRenderState() {
        return new AxeShardRenderState();
    }

    @Override
    public void extractRenderState(AxeShardEntity entity, AxeShardRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        ItemStack stack =  new ItemStack(Items.AMETHYST_SHARD);
        stack.set(DataComponents.ITEM_MODEL, ArcheologicCaverns.id("axe_shard"));
        this.itemModelResolver.updateForNonLiving(state.item, stack, ItemDisplayContext.FIXED, entity);
        state.XRot = entity.getXRot();
        state.YRot = entity.getYRot();
    }
}
