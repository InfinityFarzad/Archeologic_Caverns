package org.architectum_workshop.archeologic_caverns.common.worldgen;

import net.minecraft.core.registries.Registries;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import terrablender.api.MaterialRuleManager;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class ACTerraBlenderInit implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new CaveRegions(2));
        MaterialRuleManager.addToDefaultRulesAtStage(MaterialRuleManager.RuleCategory.OVERWORLD, MaterialRuleManager.RuleStage.AFTER_BEDROCK, 3, (builder) -> AmberCavesSurfaceRule.makeRules(builder.lookupOrThrow(Registries.BIOME)));
    }
}
