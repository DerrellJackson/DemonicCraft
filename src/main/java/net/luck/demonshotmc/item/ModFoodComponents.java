package net.luck.demonshotmc.item;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.FoodComponent;

public class ModFoodComponents {

    //veggies
    public static FoodComponent Turnip = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Lettuce = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f).build();

    //fruit
    public static FoodComponent Cherries = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent RedApple = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent GreenApple = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent YellowApple = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent Orange = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f).build();
    public static FoodComponent Peach = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent Plum = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent Strawberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Coconut = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent Blueberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Maquiberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Cranberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Sweetberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Energyberry = new FoodComponent.Builder().hunger(1).saturationModifier(2.5f).build();
    public static FoodComponent Tarberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();
    public static FoodComponent Salmonberry = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();


    //meat
    public static FoodComponent RawLegMeat = new FoodComponent.Builder().hunger(1).saturationModifier(0.1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 200), 0.5f).build();
    public static FoodComponent RawMysteryMeat = new FoodComponent.Builder().hunger(1).saturationModifier(0.1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 200), 0.5f)
            .statusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 200), 0.5f).build();
    public static FoodComponent CookedMysteryMeat = new FoodComponent.Builder().hunger(5).saturationModifier(4.0f).build();
    public static FoodComponent CookedLegMeat = new FoodComponent.Builder().hunger(5).saturationModifier(4.2f).build();


    public static FoodComponent CookedSeagull = new FoodComponent.Builder().hunger(5).saturationModifier(3.8f).build();
    public static FoodComponent RawSeagull = new FoodComponent.Builder().hunger(1).saturationModifier(0.18f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 200), 0.75f).build();
    public static FoodComponent CookedMeatball = new FoodComponent.Builder().hunger(3).saturationModifier(3.2f).build();
    public static FoodComponent RawMeatball = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 180), 0.5f).build();
    public static FoodComponent Pineapple = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent Broccoli = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f).build();
    public static FoodComponent Corn = new FoodComponent.Builder().hunger(3).saturationModifier(1.2f).build();
    public static FoodComponent SpicyPepper = new FoodComponent.Builder().hunger(2).saturationModifier(0.35f).build();
    public static FoodComponent Radish = new FoodComponent.Builder().hunger(2).saturationModifier(0.2f).build();
    public static FoodComponent Garlic = new FoodComponent.Builder().hunger(1).saturationModifier(0.2f).build();

}
