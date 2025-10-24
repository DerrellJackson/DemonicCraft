package net.luck.demonshotmc.item;

import net.fabricmc.yarn.constants.MiningLevels;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.util.Lazy;

import java.util.function.Supplier;

public enum ModToolMaterial implements ToolMaterial {
    Apatite(MiningLevels.IRON, 520, 6.2F, 3.1F, 14, () ->
            Ingredient.ofItems(ModItem.Apatite_Ingot)),
    Aqualium(MiningLevels.IRON, 520, 6.2F, 3.1F, 14, () ->
            Ingredient.ofItems(ModItem.Aqualium_Ingot)),
    Darkonite(MiningLevels.NETHERITE, 1900, 10.5F, 4.0F, 14, () ->
            Ingredient.ofItems(ModItem.Darkonite_Ingot)),
    Jade(MiningLevels.IRON, 520, 5.5F, 3.1F, 14, () ->
            Ingredient.ofItems(ModItem.Jade_Ingot)),
    Light_Copper(MiningLevels.STONE, 234, 4.5F, 2.1F, 14, () ->
            Ingredient.ofItems(ModItem.Light_Copper_Ingot)),
    Light_Iron(MiningLevels.IRON, 254, 6.1F, 2.1F, 14, () ->
            Ingredient.ofItems(ModItem.Light_Iron_Ingot)),
    Light_Steel(MiningLevels.STONE, 234, 4.5F, 2.1F, 14, () ->
            Ingredient.ofItems(ModItem.Light_Steel_Ingot)),
    Pixium(MiningLevels.DIAMOND, 1850, 10.0F, 3.8F, 14, () ->
            Ingredient.ofItems(ModItem.Pixium_Ingot)),
    Purple_Pixium(MiningLevels.DIAMOND, 1850, 10.0F, 3.8F, 14, () ->
            Ingredient.ofItems(ModItem.Purple_Pixium_Ingot)),
    Redvein(MiningLevels.DIAMOND, 1800, 9.5F, 4.6F, 14, () ->
            Ingredient.ofItems(ModItem.Redvein_Ingot)),
    /*Sulfurnium(MiningLevels.IRON, 320, 6.2F, 3.1F, 14, () ->
            Ingredient.ofItems(ModItem.Sulfurnium_Ingot))*/
    Void(MiningLevels.NETHERITE, 2000, 11.5F, 4.1F, 14, () ->
            Ingredient.ofItems(ModItem.Void_Essence));


    private final int miningLevel;
    private final int itemDurability;
    private final float miningSpeed;
    private final float attackDamage;
    private final int enchantability;
    private final Lazy<Ingredient> repairIngredient;

    private ModToolMaterial(int miningLevel, int itemDurability, float miningSpeed, float attackDamage, int enchantability, Supplier repairIngredient) {
        this.miningLevel = miningLevel;
        this.itemDurability = itemDurability;
        this.miningSpeed = miningSpeed;
        this.attackDamage = attackDamage;
        this.enchantability = enchantability;
        this.repairIngredient = new Lazy(repairIngredient);
    }

    public int getDurability() {
        return this.itemDurability;
    }

    public float getMiningSpeedMultiplier() {
        return this.miningSpeed;
    }

    public float getAttackDamage() {
        return this.attackDamage;
    }

    public int getMiningLevel() {
        return this.miningLevel;
    }

    public int getEnchantability() {
        return this.enchantability;
    }

    public Ingredient getRepairIngredient() {
        return (Ingredient)this.repairIngredient.get();
    }
}
