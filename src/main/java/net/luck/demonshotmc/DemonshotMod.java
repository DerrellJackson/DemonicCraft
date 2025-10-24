package net.luck.demonshotmc;

import net.fabricmc.api.ModInitializer;
import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.block.ModFlammableBlockRegistry;
import net.luck.demonshotmc.block.ModStrippableBlockRegistry;
import net.luck.demonshotmc.effect.ModEffects;
import net.luck.demonshotmc.enchantment.ModEnchantments;
import net.luck.demonshotmc.entity.ModBoats;
import net.luck.demonshotmc.entity.ModEntities;
import net.luck.demonshotmc.item.ModItem;
import net.luck.demonshotmc.painting.ModPaintings;
import net.luck.demonshotmc.potion.ModPotions;
import net.luck.demonshotmc.util.ModModelPredicateProvider;
import net.luck.demonshotmc.util.ModRegistries;
import net.luck.demonshotmc.world.gen.ModWorldGeneration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemonshotMod implements ModInitializer {
	public static final String MOD_ID = "demonshotmc";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItem.registerModItems();
		ModBlock.registerModBlocks();
		ModBoats.registerBoats();
		ModEntities.registerModEntities();
		ModEnchantments.registerModEnchantments();
		ModRegistries.registerModRegistries();
		ModPaintings.registerPaintings();
		ModEffects.registerEffects();
		ModPotions.registerPotions();
		ModModelPredicateProvider.registerModModels();
		ModFlammableBlockRegistry.RegisterFlammableBlocks();
		ModStrippableBlockRegistry.RegisterStrippableBlocks();
		ModWorldGeneration.generateModWorldGen();

	}

}
