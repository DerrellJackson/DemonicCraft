package net.luck.demonshotmc.effect;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static StatusEffect FREEZE;
    public static StatusEffect VOID;
    public static StatusEffect BLOOD;
    public static StatusEffect CLIMB;

    public static StatusEffect registerFreezeEffect(String name) {
        return Registry.register(Registries.STATUS_EFFECT, new Identifier(DemonshotMod.MOD_ID, name),
               new FreezeEffect(StatusEffectCategory.HARMFUL, 3124687));
     }
    public static StatusEffect registerVoidEffect(String name) {
        return Registry.register(Registries.STATUS_EFFECT, new Identifier(DemonshotMod.MOD_ID, name),
                new VoidEffect(StatusEffectCategory.HARMFUL, 10700319));

    }
    public static StatusEffect registerBloodEffect(String name) {
        return Registry.register(Registries.STATUS_EFFECT, new Identifier(DemonshotMod.MOD_ID, name),
                new BloodEffect(StatusEffectCategory.NEUTRAL, 14946305));

    }
    public static StatusEffect registerClimbEffect(String name) {
        return Registry.register(Registries.STATUS_EFFECT, new Identifier(DemonshotMod.MOD_ID, name),
                new ClimberEffect(StatusEffectCategory.NEUTRAL, 6925660));

    }


    public static void registerEffects() {
        FREEZE = registerFreezeEffect("freeze");
        VOID = registerVoidEffect("void_effect");
        BLOOD = registerBloodEffect("blood_effect");
        CLIMB = registerClimbEffect("climber_effect");
    }
}
