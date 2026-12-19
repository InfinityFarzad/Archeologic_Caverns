package org.architectum_workshop.archeologic_caverns.common.init.worldgen;

import net.minecraft.core.registries.Registries;
import org.architectum_workshop.archeologic_caverns.common.ArcheologicCaverns;
import org.architectum_workshop.archeologic_caverns.common.worldgen.AmberCavesSurfaceRule;
import org.architectum_workshop.archeologic_caverns.common.worldgen.CaveRegions;
import terrablender.api.MaterialRuleManager;
import terrablender.api.Regions;
import terrablender.api.TerraBlenderApi;

public class ACTerraBlenderInit implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new CaveRegions(2));
        MaterialRuleManager.addRules(MaterialRuleManager.RuleCategory.OVERWORLD, ArcheologicCaverns.MOD_ID, AmberCavesSurfaceRule.AMBER_CAVE_SURFACE);
    }
}
