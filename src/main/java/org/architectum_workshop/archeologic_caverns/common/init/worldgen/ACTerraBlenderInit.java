package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import org.apache.commons.lang3.arch.Processor;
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
        Regions.register(new AshCavesRegion(ArcheologicCaverns.id("ash_region"), 2));
        Regions.register(new AmberCaveRegion(ArcheologicCaverns.id("amber_region"), 2));
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, ArcheologicCaverns.MOD_ID, CaveSurfaceRules.ARCHEOLOGIC_SURFACE);
    }
}
