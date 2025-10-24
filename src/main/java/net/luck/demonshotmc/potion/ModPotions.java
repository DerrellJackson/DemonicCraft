package net.luck.demonshotmc.potion;

import net.luck.demonshotmc.effect.ModEffects;
import net.luck.demonshotmc.item.ModItem;
import net.luck.demonshotmc.mixin.BrewingRecipeRegistryMixin;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModPotions {
    public static Potion FREEZE_POTION;
    public static Potion VOID_POTION;
    public static Potion BLOOD_POTION;
    public static Potion CLIMBER_POTION;

    public static Potion registerPotion(String name, Potion potion) {

    return (Potion) Registry.register(Registries.POTION, name, potion);

    }

    public static void registerPotions() {
        FREEZE_POTION = registerPotion("freeze_potion",
                new Potion(new StatusEffectInstance(ModEffects.FREEZE, 200, 0)));
        VOID_POTION = registerPotion("void_potion",
                new Potion(new StatusEffectInstance(ModEffects.VOID, 200, 0)));
        BLOOD_POTION = registerPotion("blood_potion",
                new Potion(new StatusEffectInstance(ModEffects.BLOOD, 150, 0)));
        CLIMBER_POTION = registerPotion("climber_potion",
                new Potion(new StatusEffectInstance(ModEffects.CLIMB, 1000, 0)));

        registerPotionRecipes();
    }

    private static void registerPotionRecipes() {
        BrewingRecipeRegistryMixin.invokeRegisterPotionRecipe(Potions.WATER, ModItem.Tarberry,
                ModPotions.FREEZE_POTION);
        BrewingRecipeRegistryMixin.invokeRegisterPotionRecipe(Potions.WATER, ModItem.Void_Essence,
                ModPotions.VOID_POTION);
        BrewingRecipeRegistryMixin.invokeRegisterPotionRecipe(Potions.WATER, ModItem.Blood_Bucket,
                ModPotions.BLOOD_POTION);
        BrewingRecipeRegistryMixin.invokeRegisterPotionRecipe(Potions.WATER, Items.ENDER_EYE,
                ModPotions.CLIMBER_POTION);
    }
}
