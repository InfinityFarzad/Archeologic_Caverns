package org.architectum_workshop.archeologic_caverns.client.render.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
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
        submitNodeCollector.submitCustomGeometry(poseStack, RenderTypes.debugFilledBox(), (pse, vertexConsumer) -> {

            Minecraft mc = Minecraft.getInstance();

            Vec3 entityPos = new Vec3(state.x, state.y, state.z).subtract(mc.player.position());
            vertex(entityPos.add(-0.5, 0, 0), vertexConsumer, state);
            vertex(entityPos.add(0.5,0.,0.), vertexConsumer, state);
            /*vertex(a.add(4.,0.,0.), vertexConsumer, state);
            vertex(a, vertexConsumer, state);*/
            for (int i = 0; i < state.points.size(); i++) {
                Vec3 a = state.points.get(i).subtract(mc.player.position());
                //Vec3 b = state.points.get(i++).subtract(mc.player.position());

                vertex(a.add(0.5 ,0.,0.), vertexConsumer, state);
                vertex(a.add(-0.5,0.,0.), vertexConsumer, state);

            }

        });

        poseStack.pushPose();
        Quaternionf rot = new Quaternionf();
        poseStack.mulPose(rot.rotateY((float) Math.toRadians(state.YRot - 90.0F)).rotateZ((float) Math.toDegrees(state.XRot)));
        state.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, submitNodeCollector, camera);

    }

    private void vertex(Vec3 pos, VertexConsumer vertexConsumer, AxeShardRenderState state) {
        vertexConsumer.addVertex((float) pos.x, (float) pos.y, (float) pos.z).setColor(0xFFFFFFFF).setOverlay(OverlayTexture.NO_OVERLAY).setNormal(0, 1, 0).setUv(16, 16).setLight(state.lightCoords);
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
