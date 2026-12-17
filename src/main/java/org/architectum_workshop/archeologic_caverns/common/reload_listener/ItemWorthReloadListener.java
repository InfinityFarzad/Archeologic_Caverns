package org.architectum_workshop.archeologic_caverns.common.reload_listener;

import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.world.item.ItemStack;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;

import java.util.HashMap;
import java.util.List;

public class ItemWorthReloadListener extends SimpleReloadListener<HashMap<Identifier, Double>> {

    @Override
    protected HashMap<Identifier, Double> prepare(PreparableReloadListener.SharedState state) {
        HashMap<Identifier, Double> baseData = new HashMap<>();
        SimpleJsonResourceReloadListener.scanDirectory(state.resourceManager(), FileToIdConverter.json("altar_worth"), JsonOps.INSTANCE, Codec.DOUBLE, baseData);

        return baseData;
    }

    @Override
    protected void apply(HashMap<Identifier, Double> prepared, SharedState state) {
        ArcheologicCaverns.RITUALS.clear();
        ArcheologicCaverns.RITUALS = prepared;

    }
}