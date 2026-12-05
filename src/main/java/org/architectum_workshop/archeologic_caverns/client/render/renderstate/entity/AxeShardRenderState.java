package org.architectum_workshop.archeologic_caverns.client.render.renderstate.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public class AxeShardRenderState extends EntityRenderState {
    public final ItemStackRenderState item = new ItemStackRenderState();
    public float XRot;
    public float YRot;
    public ArrayList<Vec3> points;
}
