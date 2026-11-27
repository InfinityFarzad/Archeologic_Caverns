package org.architectum_workshop.archeologic_caverns.common.worldgen;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.architectum_workshop.archeologic_caverns.common.init.ACBiomes;
import org.architectum_workshop.archeologic_caverns.common.init.ACBlocks;
import terrablender.api.SurfaceRuleManager;

public class AmberCavesSurfaceRule {
    private static final SurfaceRules.RuleSource AVANTURINE = makeStateRule(ACBlocks.AVENTURINE);

    protected static SurfaceRules.RuleSource makeRules()
    {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);

        return SurfaceRules.sequence(
                SurfaceRules.ifTrue(SurfaceRules.isBiome(ACBiomes.AMBER_CAVES), AVANTURINE)
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }

}
