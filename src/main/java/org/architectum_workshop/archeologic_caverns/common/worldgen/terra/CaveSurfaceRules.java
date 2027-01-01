package org.architectum_workshop.archeologic_caverns.common.worldgen.terra;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.material.VanillaMaterialConditions;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.material.MaterialRules;
import net.minecraft.world.level.levelgen.material.condition.MaterialCondition;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.init.block.ACBlocks;
import org.architectum_workshop.archeologic_caverns.common.init.worldgen.ACBiomes;

public class CaveSurfaceRules {
    public static final ResourceKey<MaterialRule> ARCHEOLOGIC_SURFACE = ResourceKey.create(Registries.MATERIAL_RULE, ArcheologicCaverns.id("surface"));

    private static final MaterialRule AVANTURINE = makeStateRule(ACBlocks.AVENTURINE.getBlock());
    private static final MaterialRule WEATHERED_DEEPSLATE = makeStateRule(ACBlocks.WEATHERED_DEEPSLATE.getBlock());

    public static void bootstrap(BootstrapContext<MaterialRule> context)
    {
        context.register(ARCHEOLOGIC_SURFACE, makeRules(context.lookup(Registries.BIOME), context.lookup(Registries.MATERIAL_CONDITION)));
    }

    public static MaterialRule makeRules(HolderGetter<Biome> biomes, HolderGetter<MaterialCondition> conditions)
    {
        MaterialCondition onFloor = MaterialRules.getCondition(conditions, VanillaMaterialConditions.ON_FLOOR);
        MaterialRule a = MaterialRules.ifTrue(onFloor, MaterialRules.ifTrue(MaterialRules.yBlockCheck(VerticalAnchor.absolute(0), 0), WEATHERED_DEEPSLATE));
        return MaterialRules.sequence(
                MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ACBiomes.AMBER_CAVES), AVANTURINE),
                MaterialRules.ifTrue(MaterialRules.isBiome(biomes, ACBiomes.ASH_CAVES), a)
        );
    }

    private static MaterialRule makeStateRule(Block block) {
        return MaterialRules.state(block.defaultBlockState());
    }

}
