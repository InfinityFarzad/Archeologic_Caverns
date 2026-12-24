package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.AmberCaveRegion;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.AshCavesRegion;
import org.architectum_workshop.archeologic_caverns.common.worldgen.terra.CaveSurfaceRules;
import terrablender.api.MaterialRuleManager;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class ACTerraBlenderInit implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new AmberCaveRegion(8));
        Regions.register(new AshCavesRegion(8));
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, ArcheologicCaverns.MOD_ID, CaveSurfaceRules.ARCHEOLOGIC_SURFACE);
    }
}
