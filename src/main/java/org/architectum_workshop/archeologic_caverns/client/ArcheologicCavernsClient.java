package org.architectum_workshop.archeologic_caverns.client;

import net.akws.chiseled_lib.client.util.RenderUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.item.ItemTintSources;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import org.architectum_workshop.archeologic_caverns.client.init.ACParticles;
import org.architectum_workshop.archeologic_caverns.client.particle.BloodParticle;
import org.architectum_workshop.archeologic_caverns.client.render.entity.AxeShardEntityRenderer;
import org.architectum_workshop.archeologic_caverns.client.render.item.AmethystGreataxeModelProperty;
import org.architectum_workshop.archeologic_caverns.client.tint.CleaverBloodTint;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACEntities;
import org.architectum_workshop.archeologic_caverns.common.item.CleaverItem;
import org.architectum_workshop.archeologic_caverns.common.item.impl.ArtifactTooltipImpl;

import java.util.Comparator;
import java.util.List;

public class ArcheologicCavernsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, _, _, list) -> {

            // tag viewer by powercyphe
            /*Level level = Minecraft.getInstance().level;
            Font font = Minecraft.getInstance().font;

            if (level != null) {
                List<Identifier> tags = level.registryAccess().lookupOrThrow(Registries.ITEM).getTags()
                        .filter(stack::is).map(tag -> tag.key().location())
                        .sorted(Comparator.comparingInt(tag -> font.width(tag.getNamespace())))
                        .toList();

                if (!tags.isEmpty()) {
                    int size = font.width(tags.getLast().getNamespace());

                    for (Identifier tag : tags) {
                        var namespace = tag.getNamespace();
                        var path = tag.getPath();

                        list.add(
                                Component.literal(namespace).withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
                                        .append(Component.literal("\u200C".repeat(Math.max(0, size - font.width(namespace)))).withStyle(ChatFormatting.BOLD))
                                        .append(Component.literal(" : ").withStyle(ChatFormatting.DARK_GRAY))
                                        .append(Component.literal(path).withStyle(ChatFormatting.WHITE))
                        );
                    }
                }

            }*/

            if (stack.getItem() instanceof CleaverItem) {
                list.add((int) ((long) list.size() -2), Component.translatable("tooltip.archeologic_caverns.cleaver_drop_bonus").withStyle(ChatFormatting.BLUE));
            }
            if (stack.getItem() instanceof ArtifactTooltipImpl artifactTooltip) {
                if (Minecraft.getInstance().hasShiftDown()) {
                    list.add(1, Component.empty());
                    list.add(1, artifactTooltip.getArtifactTooltip(stack, Minecraft.getInstance().player));
                    list.add(1, Component.literal("-...-").withStyle(ChatFormatting.DARK_GRAY));
                } else {
                    list.add(1, Component.translatable("tooltip.archeologic_caverns.artifact_explain", Component.literal("Shift").withStyle(ChatFormatting.GOLD)).withStyle(ChatFormatting.DARK_GRAY));
                }
                list.add(1, RenderUtil.createTextGradient("Cavern Artifact", artifactTooltip.getArtifactColour()).withStyle(ChatFormatting.BOLD));

            }
        });

        EntityRenderers.register(ACEntities.AXE_SHARD, AxeShardEntityRenderer::new);

        RangeSelectItemModelProperties.ID_MAPPER.put(ArcheologicCaverns.id("greataxe_stage"), AmethystGreataxeModelProperty.MAP_CODEC);
        ItemTintSources.ID_MAPPER.put(ArcheologicCaverns.id("bleeding"), CleaverBloodTint.CODEC);
        ParticleProviderRegistry.getInstance().register(ACParticles.BLEEDING_PARTICLE, BloodParticle.Provider::new);
    }

}
