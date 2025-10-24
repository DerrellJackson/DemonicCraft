package net.luck.demonshotmc.util;

import net.fabricmc.fabric.api.command.v1.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.kyrptonaught.customportalapi.api.CustomPortalBuilder;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.command.ReturnHomeCommand;
import net.luck.demonshotmc.command.SetHomeCommand;
import net.luck.demonshotmc.event.ModPlayerEventCopyFrom;
import net.luck.demonshotmc.item.ModItem;
import net.minecraft.block.ComposterBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.VillagerProfession;

public class ModRegistries {

    public static void registerModRegistries()
    {

        registerEvents();
        registerCommands();
        registerModComposterChances();
        registerCustomTrades();
        createPortal();

    }

    private static void createPortal(){
        CustomPortalBuilder.beginPortal()
                .frameBlock(ModBlock.Demonic_Deepslate_Block)
                .lightWithItem(ModItem.Void_Essence)
                .destDimID(new Identifier(DemonshotMod.MOD_ID, "demonic"))
                .tintColor(4983918)
                .registerPortal();
    }

    private static void registerModComposterChances()
    {
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.SwampCaneSeeds, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.SwampCane, 0.65f);

        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Strawberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.RedApple, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.GreenApple, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.YellowApple, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Cherries, 0.45f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Orange, 0.65f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Broccoli, 0.4f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Coconut, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Corn, 0.65f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Garlic, 0.25f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Lettuce, 0.55f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Turnip, 0.55f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.SpicyPepper, 0.45f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Pineapple, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Peach, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Plum, 0.75f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Radish, 0.55f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Raw_Mystery_Meat, 0.25f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Blueberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Maquiberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Salmonberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Tarberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Energyberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Sweetberry, 0.35f);
        ComposterBlock.ITEM_TO_LEVEL_INCREASE_CHANCE.put(ModItem.Cranberry, 0.35f);
    }

    private static void registerCommands()
    {
        CommandRegistrationCallback.EVENT.register(SetHomeCommand::register);
        CommandRegistrationCallback.EVENT.register(ReturnHomeCommand::register);
    }

    private static void registerEvents()
    {
        ServerPlayerEvents.COPY_FROM.register(new ModPlayerEventCopyFrom());
    }

    private static void registerCustomTrades()
    {
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.FARMER, 1,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 1),
                            new ItemStack(ModItem.SwampCaneSeeds, 2),
                            6,2,0.02f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 2,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Light_Iron_Pick_Axe, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Light_Copper_Pick_Axe, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Light_Steel_Pick_Axe, 1),
                            12,3,0.08f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.TOOLSMITH, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Apatite_Pick_Axe, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Aqualium_Pick_Axe, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Jade_Pick_Axe, 1),
                            12,3,0.08f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.WEAPONSMITH, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Apatite_Sword, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Aqualium_Sword, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Jade_Sword, 1),
                            12,3,0.08f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.ARMORER, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Apatite_Boots, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Apatite_Leggings, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 8),
                            new ItemStack(ModItem.Apatite_Chestplate, 1),
                            12,3,0.08f));
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 6),
                            new ItemStack(ModItem.Apatite_Helmet, 1),
                            12,3,0.08f));
                });

        TradeOfferHelper.registerVillagerOffers(VillagerProfession.BUTCHER, 3,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 1),
                            new ItemStack(ModItem.CookedMysteryMeat, 1),
                            12,3,0.08f));
                });
        TradeOfferHelper.registerVillagerOffers(VillagerProfession.MASON, 5,
                factories -> {
                    factories.add((entity, random) -> new TradeOffer(
                            new ItemStack(Items.EMERALD, 16),
                            new ItemStack(ModItem.Darkonite_Ingot, 2),
                            6,2,0.5f));
                });

    }

}
