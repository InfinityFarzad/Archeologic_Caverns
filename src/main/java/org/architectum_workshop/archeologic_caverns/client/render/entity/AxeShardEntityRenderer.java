package org.architectum_workshop.archeologic_caverns.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.architectum_workshop.archeologic_caverns.client.render.renderstate.entity.AxeShardRenderState;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.entity.AxeShardEntity;
import org.joml.Matrix4f;
import org.joml.Quaternionf;


public class AxeShardEntityRenderer extends EntityRenderer<AxeShardEntity, AxeShardRenderState> {

    private final ItemModelResolver itemModelResolver;

    public AxeShardEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }


    private void vertex(double x, double y, double z, VertexConsumer vertexConsumer, Matrix4f mat4, AxeShardRenderState state) {
        vertexConsumer.addVertex(mat4, (float)x, (float) y, (float) z).setColor(0xFFFFFFFF).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0).setUv(16, 16).setLight(state.lightCoords);
    }

    @Override
    public void submit(AxeShardRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {


        submitNodeCollector.submitCustomGeometry(poseStack, RenderTypes.debugFilledBox(), (pose, vertexConsumer) -> {
            Vec3 entityPos = new Vec3(state.x, state.y, state.z);
            Vec3 cameraPos = camera.pos;
            Matrix4f mat4 = pose.pose().rotate(new Quaternionf(0, -camera.orientation.y, 0, camera.orientation.w)).translate(cameraPos.scale(-1).toVector3f());

            for (int i = 0; i < state.points.size(); i++) {
                Vec3 a = state.points.get(i);
                Vec3 b = state.points.get(Math.min(state.points.size() - 1, i+1));


                vertex(a.x - 0.5, a.y, a.z + 0.5, vertexConsumer, mat4, state);
                vertex(a.x + 0.5, a.y, a.z + 0.5, vertexConsumer, mat4, state);
                vertex(b.x + 0.5, b.y, b.z - 0.5, vertexConsumer, mat4, state);
                vertex(b.x - 0.5, b.y, b.z - 0.5, vertexConsumer, mat4, state);
            }

        });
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
    public boolean shouldRender(AxeShardEntity entity, Frustum culler, double camX, double camY, double camZ) {
        return true;
    }

    @Override
    public void extractRenderState(AxeShardEntity entity, AxeShardRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        ItemStack stack =  new ItemStack(Items.AMETHYST_SHARD);
        stack.set(DataComponents.ITEM_MODEL, ArcheologicCaverns.id("axe_shard"));
        this.itemModelResolver.updateForNonLiving(state.item, stack, ItemDisplayContext.FIXED, entity);
        state.XRot = entity.getXRot();
        state.YRot = entity.getYRot();
        state.points = entity.getPoints();
    }
}
