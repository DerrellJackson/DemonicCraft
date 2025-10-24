package net.luck.demonshotmc.enchantment;

import net.luck.demonshotmc.DemonshotMod;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentTarget;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEnchantments
{
    public static final Enchantment Lightning_Strike = registerEnchant("lightning_strike_enchant",
             new LightningStrikeEnchantment(
                    Enchantment.Rarity.UNCOMMON,
                    EnchantmentTarget.WEAPON,
                    EquipmentSlot.MAINHAND));
    private static Enchantment registerEnchant(String name, Enchantment enchantment)
    {
        return Registry.register(Registries.ENCHANTMENT, new Identifier(DemonshotMod.MOD_ID, name), enchantment);
    }
    public static void registerModEnchantments()
    {
        System.out.println("Registering ModEnchantments for " + DemonshotMod.MOD_ID);
    }

}
