package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.AmberCavesSurfaceRule;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.CaveRegions;
import terrablender.api.MaterialRuleManager;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class ACTerraBlenderInit implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new CaveRegions(8));
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, ArcheologicCaverns.MOD_ID, AmberCavesSurfaceRule.ARCHEOLOGIC_SURFACE);
    }
}
