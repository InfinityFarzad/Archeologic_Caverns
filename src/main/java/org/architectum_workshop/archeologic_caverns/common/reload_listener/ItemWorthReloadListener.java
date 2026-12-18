package org.architectum_workshop.archeologic_caverns.common.reload_listener;

import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.resource.v1.reloader.SimpleReloadListener;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.world.item.ItemStack;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;

import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemWorthReloadListener extends SimpleReloadListener<HashMap<Identifier, Double>> {

    @Override
    protected HashMap<Identifier, Double> prepare(PreparableReloadListener.SharedState state) {
        HashMap<Identifier, Double> baseData = new HashMap<>();
        scanDirectory(state.resourceManager(), FileToIdConverter.json("altar_worth"), JsonOps.INSTANCE, Codec.DOUBLE, baseData);

        return baseData;
    }

    @Override
    protected void apply(HashMap<Identifier, Double> prepared, SharedState state) {
        ArcheologicCaverns.RITUALS.clear();
        ArcheologicCaverns.RITUALS = prepared;

    }

    public static <T> void scanDirectory(
            final ResourceManager manager, final FileToIdConverter lister, final DynamicOps<JsonElement> ops, final Codec<T> codec, final Map<Identifier, T> result
    ) {
        for (Map.Entry<Identifier, Resource> entry : lister.listMatchingResources(manager).entrySet()) {
            Identifier location = entry.getKey();
            Identifier id = lister.fileToId(location);

            try {
                Reader reader = entry.getValue().openAsReader();

                try {
                    codec.parse(ops, StrictJsonParser.parse(reader)).ifSuccess(parsed -> {
                        if (result.putIfAbsent(id, parsed) != null) {
                            throw new IllegalStateException("Duplicate data file ignored with ID " + id);
                        }
                    }).ifError(error -> ArcheologicCaverns.LOGGER.error("Couldn't parse data file '{}' from '{}': {}", new Object[]{id, location, error}));
                } catch (Throwable var13) {
                    if (reader != null) {
                        try {
                            reader.close();
                        } catch (Throwable var12) {
                            var13.addSuppressed(var12);
                        }
                    }

                    throw var13;
                }

                if (reader != null) {
                    reader.close();
                }
            } catch (JsonParseException | IllegalArgumentException | IOException e) {
                ArcheologicCaverns.LOGGER.error("Couldn't parse data file '{}' from '{}'", new Object[]{id, location, e});
            }
        }
    }
}