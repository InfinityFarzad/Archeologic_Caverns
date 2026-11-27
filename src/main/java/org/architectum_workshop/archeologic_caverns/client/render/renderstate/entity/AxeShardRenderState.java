package org.architectum_workshop.archeologic_caverns.client.render.renderstate.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

public class AxeShardRenderState extends EntityRenderState {
    public final ItemStackRenderState item = new ItemStackRenderState();
    public float XRot;
    public float YRot;
}
