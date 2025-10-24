package net.luck.demonshotmc.world.biome;

import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.world.biome.surface.ModMaterialRules;
import net.minecraft.util.Identifier;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ModTerrablenderAPI implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized(){
        Regions.register(new ModOverworldRegion(new Identifier(DemonshotMod.MOD_ID, "overworld"), 4));

        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, DemonshotMod.MOD_ID, ModMaterialRules.makeRules());
    }
}
