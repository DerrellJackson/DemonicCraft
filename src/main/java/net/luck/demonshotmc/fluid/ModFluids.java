package net.luck.demonshotmc.fluid;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModFluids {

    public static final FlowableFluid Blood_Still = register("blood_still", new BloodFluid.Still());
    public static final FlowableFluid Blood_Flowing = register("blood_flowing", new BloodFluid.Flowing());

    public static final FlowableFluid Sludge_Still = register("sludge_still", new SludgeFluid.Still());
    public static final FlowableFluid Sludge_Flowing = register("sludge_flowing", new SludgeFluid.Flowing());

    private static FlowableFluid register(String name, FlowableFluid flowableFluid)
    {
        return Registry.register(Registries.FLUID, new Identifier(DemonshotMod.MOD_ID, name), flowableFluid);
    }


}
