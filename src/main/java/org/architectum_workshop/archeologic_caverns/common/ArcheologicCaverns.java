package org.architectum_workshop.archeologic_caverns.common;

import net.akws.chiseled_lib.common.system.timer.TimerTimeoutEvent;
import net.akws.chiseled_lib.common.util.TimerUtil;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.advancements.predicates.LocationPredicate;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.predicates.EnvironmentAttributeCheck;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import org.architectum_workshop.archeologic_caverns.client.init.ACParticles;
import org.architectum_workshop.archeologic_caverns.common.init.*;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlockEntities;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACAttachments;
import org.architectum_workshop.archeologic_caverns.common.init.entity.ACEntities;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACComponents;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACCreativeTabs;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACItems;
import org.architectum_workshop.archeologic_caverns.common.init.item.ACToolMaterials;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACBiomes;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACFeatures;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACPlacedFeatures;
import org.architectum_workshop.archeologic_caverns.common.item.CleaverItem;
import org.architectum_workshop.archeologic_caverns.common.reload_listener.ItemWorthReloadListener;
import org.architectum_workshop.archeologic_caverns.common.util.CleaverUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;

public class ArcheologicCaverns implements ModInitializer {
    public static final String MOD_ID = "archeologic_caverns";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static HashMap<Identifier, Double> RITUALS = new HashMap<>();

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ACCreativeTabs.init();
        ACItems.init();
        ACEntities.init();
        ACBlockEntities.init();
        ACBlocks.init();
        ACTags.init();
        ACFeatures.init();
        ACComponents.init();
        ACAttachments.init();
        ACSounds.init();
        ACToolMaterials.init();
        ACBiomes.init();
        ACParticles.init();
        initEvents();


        ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(id("item_worth"), new ItemWorthReloadListener());
        DefaultItemComponentEvents.MODIFY.register((context) -> context.modify(ACItems.CLEAVER.item(), i -> i.set(DataComponents.WEAPON, new Weapon(2, 1.8f))));
        FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(modContainer -> ResourceLoader.registerBuiltinPack(id("copper_reforged"), modContainer, Component.literal("Copper Reforged"), PackActivationType.DEFAULT_ENABLED));
    }

    private void initEvents() {
        TimerTimeoutEvent.EVENT.register((player, id) -> {
            if (id.equals(CleaverItem.PLAYER_COMBO_ID)) {
                int currentCombo = player.getAttachedOrSet(ACAttachments.PLAYER_COMBO_COUNTER, 0);
                if (!player.level().isClientSide() && currentCombo > 0) {
                    TimerUtil.addTimerToPlayer(player, CleaverItem.PLAYER_COMBO_ID, (int) Math.clamp(80 * CleaverUtil.offsetCalculateModifier(15, currentCombo), 8, 80));
                    player.modifyAttached(ACAttachments.PLAYER_COMBO_COUNTER, (o) -> Math.max(o - 1, 0));
                }
            }
        });

        LootTableEvents.MODIFY.register(((key, tableBuilder, source, holder) -> {
            if (BuiltInLootTables.ABANDONED_MINESHAFT == key && source.isBuiltin()) {
                LootPool.Builder pool = LootPool.lootPool()
                        .add(LootItem.lootTableItem(ACItems.PLATE_OF_NAILS.item()))
                        .add(LootItem.lootTableItem(ACItems.CUPRIC_STEW.item()))
                        .add(LootItem.lootTableItem(ACItems.SHINEWICH.item()).when(LocationCheck.checkLocation(LocationPredicate.Builder.inBiome(holder.getOrThrow(ACBiomes.AMBER_CAVES)))));

                tableBuilder.withPool(pool);
            }
        }));
    }

}
