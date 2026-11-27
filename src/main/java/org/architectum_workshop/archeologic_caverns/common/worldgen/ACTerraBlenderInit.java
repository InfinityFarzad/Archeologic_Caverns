package org.architectum_workshop.archeologic_caverns.common.worldgen;

import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ACTerraBlenderInit implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new CaveRegions(2));
        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, ArcheologicCaverns.MOD_ID, AmberCavesSurfaceRule.makeRules());
    }
}
