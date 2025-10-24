package net.luck.demonshotmc.item;

import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.entity.ModBoats;
import net.luck.demonshotmc.entity.ModEntities;
import net.luck.demonshotmc.fluid.ModFluids;
import net.luck.demonshotmc.item.custom.*;
import net.luck.demonshotmc.sound.ModSounds;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItem
{
    //spawn eggs
    public static final Item Angry_Coconut_Entity = registerItem("angry_coconut_entity",
            new SpawnEggItem(ModEntities.Coconut_Crank, 16777215, 16777215 , new FabricItemSettings()));
    public static final Item Seahorse = registerItem("seahorse_entity",
            new SpawnEggItem(ModEntities.Seahorse, 16777215, 16777215 , new FabricItemSettings()));
    public static final Item Snail = registerItem("snail_entity",
            new SpawnEggItem(ModEntities.Snail, 16777215, 16777215 , new FabricItemSettings()));

    public static final Item Hammerhead = registerItem("hammerhead_entity",
            new SpawnEggItem(ModEntities.Hammerhead, 16777215, 16777215 , new FabricItemSettings()));
    public static final Item Crawler = registerItem("crawler_entity",
            new SpawnEggItem(ModEntities.Crawler, 16777215, 16777215 , new FabricItemSettings()));
    public static final Item Chaser = registerItem("melee_skeleton_entity",
            new SpawnEggItem(ModEntities.Chaser, 16777215, 16777215 , new FabricItemSettings()));
    public static final Item Penanggalan = registerItem("penanggalan_entity",
            new SpawnEggItem(ModEntities.Penanggalan, 16777215, 16777215 , new FabricItemSettings()));


    //bucket entities
    public static final Item SeahorseBucket = registerItem("seahorse_bucket",
            new EntityBucketItem(ModEntities.Seahorse, Fluids.WATER, SoundEvents.ITEM_BUCKET_EMPTY_FISH, new FabricItemSettings().maxCount(1)));

    //boats
    public static final Item Cherrywood_Boat = TerraformBoatItemHelper.registerBoatItem(ModBoats.Cherry_Boat_ID, ModBoats.DRIFTWOOD_BOAT_KEY, false);
    //public static final Item DRIFTWOOD_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.DRIFTWOOD_CHEST_BOAT_ID, ModBoats.DRIFTWOOD_BOAT_KEY, true);

    //armor
    public static final Item Apatite_Helmet = registerItem("apatite_helmet", new ApatiteArmorItem(ModArmorMaterials.Apatite, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Apatite_Chestplate = registerItem("apatite_chestplate", new ApatiteArmorItem(ModArmorMaterials.Apatite, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Apatite_Leggings = registerItem("apatite_leggings", new ApatiteArmorItem(ModArmorMaterials.Apatite, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Apatite_Boots = registerItem("apatite_boots", new ApatiteArmorItem(ModArmorMaterials.Apatite, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Aqualium_Helmet = registerItem("aqualium_helmet", new AqualiumArmorItem(ModArmorMaterials.Aqualium, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Aqualium_Chestplate = registerItem("aqualium_chestplate", new AqualiumArmorItem(ModArmorMaterials.Aqualium, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Aqualium_Leggings = registerItem("aqualium_leggings", new AqualiumArmorItem(ModArmorMaterials.Aqualium, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Aqualium_Boots = registerItem("aqualium_boots", new AqualiumArmorItem(ModArmorMaterials.Aqualium, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Darkonite_Helmet = registerItem("darkonite_helmet", new DarkoniteArmorItem(ModArmorMaterials.Darkonite, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Darkonite_Chestplate = registerItem("darkonite_chestplate", new DarkoniteArmorItem(ModArmorMaterials.Darkonite, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Darkonite_Leggings = registerItem("darkonite_leggings", new DarkoniteArmorItem(ModArmorMaterials.Darkonite, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Darkonite_Boots = registerItem("darkonite_boots", new DarkoniteArmorItem(ModArmorMaterials.Darkonite, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Flesh_Helmet = registerItem("flesh_helmet", new FleshArmorItem(ModArmorMaterials.Flesh, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Flesh_Chestplate = registerItem("flesh_chestplate", new FleshArmorItem(ModArmorMaterials.Flesh, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Flesh_Leggings = registerItem("flesh_leggings", new FleshArmorItem(ModArmorMaterials.Flesh, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Flesh_Boots = registerItem("flesh_boots", new FleshArmorItem(ModArmorMaterials.Flesh, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Pixium_Helmet = registerItem("pixium_helmet", new PixiumArmorItem(ModArmorMaterials.Pixium, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Pixium_Chestplate = registerItem("pixium_chestplate", new PixiumArmorItem(ModArmorMaterials.Pixium, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Pixium_Leggings = registerItem("pixium_leggings", new PixiumArmorItem(ModArmorMaterials.Pixium, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Pixium_Boots = registerItem("pixium_boots", new PixiumArmorItem(ModArmorMaterials.Pixium, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Fish_Creature_Helmet = registerItem("fish_creature_helmet", new FishCreatureArmorItem(ModArmorMaterials.FishCreature, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Fish_Creature_Chestplate = registerItem("fish_creature_chestplate", new FishCreatureArmorItem(ModArmorMaterials.FishCreature, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Fish_Creature_Leggings = registerItem("fish_creature_leggings", new FishCreatureArmorItem(ModArmorMaterials.FishCreature, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Fish_Creature_Boots = registerItem("fish_creature_boots", new FishCreatureArmorItem(ModArmorMaterials.FishCreature, ArmorItem.Type.BOOTS, new FabricItemSettings()));
    public static final Item Redvein_Helmet = registerItem("redvein_helmet", new RedveinArmorItem(ModArmorMaterials.Redvein, ArmorItem.Type.HELMET, new FabricItemSettings()));
    public static final Item Redvein_Chestplate = registerItem("redvein_chestplate", new RedveinArmorItem(ModArmorMaterials.Redvein, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));
    public static final Item Redvein_Leggings = registerItem("redvein_leggings", new RedveinArmorItem(ModArmorMaterials.Redvein, ArmorItem.Type.LEGGINGS, new FabricItemSettings()));
    public static final Item Redvein_Boots = registerItem("redvein_boots", new RedveinArmorItem(ModArmorMaterials.Redvein, ArmorItem.Type.BOOTS, new FabricItemSettings()));

    // an instance of the item
    public static final Item Jade_Ingot = registerItem("jade_ingot", new Item(new FabricItemSettings()));
    public static final Item Apatite_Ingot = registerItem("apatite_ingot", new Item(new FabricItemSettings()));
    public static final Item Purple_Pixium_Ingot = registerItem("purple_pixium_ingot", new Item(new FabricItemSettings()));
    public static final Item Aqualium_Ingot = registerItem("aqualium_ingot", new Item(new FabricItemSettings()));
    public static final Item Pixium_Ingot = registerItem("pixium_ingot", new Item(new FabricItemSettings()));
    public static final Item Light_Copper_Ingot = registerItem("light_copper_ingot", new Item(new FabricItemSettings()));
    public static final Item Redvein_Ingot = registerItem("redvein_ingot", new Item(new FabricItemSettings()));
    public static final Item Darkonite_Ingot = registerItem("darkonite_ingot", new Item(new FabricItemSettings()));
    public static final Item Light_Steel_Ingot = registerItem("light_steel_ingot", new Item(new FabricItemSettings()));
    public static final Item Light_Iron_Ingot = registerItem("light_iron_ingot", new Item(new FabricItemSettings()));
    public static final Item Void_Essence = registerItem("void_essence", new Item(new FabricItemSettings()));


    //ores
    public static final Item Raw_Jade = registerItem("raw_jade", new Item(new FabricItemSettings()));
    public static final Item Raw_Apatite = registerItem("raw_apatite", new Item(new FabricItemSettings()));
    public static final Item Raw_Purple_Pixium = registerItem("raw_purple_pixium", new Item(new FabricItemSettings()));
    public static final Item Raw_Aqualium = registerItem("raw_aqualium", new Item(new FabricItemSettings()));
    public static final Item Raw_Pixium = registerItem("raw_pixium", new Item(new FabricItemSettings()));
    public static final Item Raw_Light_Copper = registerItem("raw_light_copper", new Item(new FabricItemSettings()));
    public static final Item Raw_Redvein = registerItem("raw_redvein", new Item(new FabricItemSettings()));
    public static final Item Raw_Darkonite = registerItem("raw_darkonite", new Item(new FabricItemSettings()));
    public static final Item Raw_Light_Steel = registerItem("raw_light_steel", new Item(new FabricItemSettings()));
    public static final Item Raw_Light_Iron = registerItem("raw_light_iron", new Item(new FabricItemSettings()));
    public static final Item Tracking_Rod = registerItem("tracking_rod", new TrackingRodItem(new FabricItemSettings().maxDamage(18)));
    public static final Item Pixium_Tracking_Rod = registerItem("pixium_tracking_rod", new PixiumTrackingRodItem(new FabricItemSettings().maxDamage(64)));
    public static final Item Apatite_Tracking_Rod = registerItem("apatite_tracking_rod", new ApatiteTrackingRodItem(new FabricItemSettings().maxDamage(32)));
    public static final Item Aqualium_Tracking_Rod = registerItem("aqualium_tracking_rod", new AqualiumTrackingRodItem(new FabricItemSettings().maxDamage(32)));
    public static final Item Darkonite_Tracking_Rod = registerItem("darkonite_tracking_rod", new DarkoniteTrackingRodItem(new FabricItemSettings().maxDamage(64)));
    public static final Item Jade_Tracking_Rod = registerItem("jade_tracking_rod", new JadeTrackingRodItem(new FabricItemSettings().maxDamage(32)));
    public static final Item Light_Copper_Tracking_Rod = registerItem("light_copper_tracking_rod", new LightCopperTrackingRodItem(new FabricItemSettings().maxDamage(24)));
    public static final Item Light_Iron_Tracking_Rod = registerItem("light_iron_tracking_rod", new LightIronTrackingRodItem(new FabricItemSettings().maxDamage(24)));
    public static final Item Light_Steel_Tracking_Rod = registerItem("light_steel_tracking_rod", new LightSteelTrackingRodItem(new FabricItemSettings().maxDamage(24)));
    public static final Item Redvein_Tracking_Rod = registerItem("redvein_tracking_rod", new RedveinTrackingRodItem(new FabricItemSettings().maxDamage(32)));
    public static final Item Sulfurnium_Tracking_Rod = registerItem("sulfurnium_tracking_rod", new SulfurniumTrackingRodItem(new FabricItemSettings().maxDamage(64)));

    //music discs
    public static final Item Wilderness_Forge_Music_Disc = registerItem("wilderness_forge_music_disc",
            new ModMusicDiscItem(6, ModSounds.Wilderness_Forge,
            new FabricItemSettings().maxCount(1), 173));

    //liquids
    public static final Item Blood_Bucket = registerItem("blood_bucket", new BucketItem(ModFluids.Blood_Still,
            new FabricItemSettings().maxCount(1)));
    public static final Item Sludge_Bucket = registerItem("sludge_bucket", new BucketItem(ModFluids.Sludge_Still,
            new FabricItemSettings().maxCount(1)));

    //signs
    public static final Item Coconut_Sign = registerItem("coconut_sign",
            new SignItem(new FabricItemSettings().maxCount(16), ModBlock.Coconut_Sign, ModBlock.Coconut_Wall_Sign));

    //DOES NOT WORK UNTIL 1.20.0  :/
//    public static final Item Coconut_Hanging_Sign = registerItem("coconut_hanging_sign",
//            new HangingSignItem(ModBlock.Coconut_Hanging_Sign, ModBlock.Coconut_Hanging_Wall_Sign, new FabricItemSettings().maxCount(16)));


    //horse armors
    public static final Item Darkonite_Horse_Armor = registerItem("darkonite_horse_armor", new HorseArmorItem(18,
            "darkonite", new FabricItemSettings().maxCount(1)));

    //shields
    public static final Item Redvein_Shield = registerItem("redvein_shield", new ShieldItem(new FabricItemSettings().maxDamage(500)));



    //swords
    public static final Item Apatite_Sword = registerItem("apatite_sword", new SwordItem(ModToolMaterial.Apatite, 3, 2.4f,
            new FabricItemSettings()));
    public static final Item Aqualium_Sword = registerItem("aqualium_sword", new SwordItem(ModToolMaterial.Aqualium, 3, -2.4f,
            new FabricItemSettings()));
    public static final Item Darkonite_Sword = registerItem("darkonite_sword", new SwordItem(ModToolMaterial.Darkonite, 4, -2.4f,
            new FabricItemSettings()));
    public static final Item Jade_Sword = registerItem("jade_sword", new SwordItem(ModToolMaterial.Jade, 3, -2.4f,
            new FabricItemSettings()));
    public static final Item Light_Steel_Sword = registerItem("light_steel_sword", new SwordItem(ModToolMaterial.Light_Steel, 3, -2.4f,
            new FabricItemSettings()));
    public static final Item Light_Iron_Sword = registerItem("light_iron_sword", new SwordItem(ModToolMaterial.Light_Iron, 3, -2.4f,
            new FabricItemSettings()));
    public static final Item Light_Copper_Sword = registerItem("light_copper_sword", new SwordItem(ModToolMaterial.Light_Copper, 3, -2.4f,
            new FabricItemSettings()));
    public static final Item Redvein_Sword = registerItem("redvein_sword", new SwordItem(ModToolMaterial.Redvein, 2, -2.4f,
            new FabricItemSettings()));
    public static final Item Pixium_Sword = registerItem("pixium_sword", new SwordItem(ModToolMaterial.Pixium, 4, -2.4f,
            new FabricItemSettings()));
    public static final Item Purple_Pixium_Sword = registerItem("purple_pixium_sword", new SwordItem(ModToolMaterial.Purple_Pixium, 4, -2.4f,
            new FabricItemSettings()));
    /*public static final Item Sulfurnium_Pickaxe = registerItem("apatite_pickaxe", new ModPickaxeItem(ModToolMaterial.Apatite, 3, 2f,
            new FabricItemSettings()));*/
    public static final Item Void_Sword = registerItem("void_sword", new SwordItem(ModToolMaterial.Void, 5, -2.4f,
            new FabricItemSettings()));

    public static final Item Void_Dagger = registerItem("void_dagger", new SwordItem(ModToolMaterial.Void, 2, -0.4f,
            new FabricItemSettings()));

    public static final Item Void_Bow = registerItem("void_bow", new BowItem(new FabricItemSettings().maxCount(1).maxDamage(22)));



    //pickaxes
    public static final Item Apatite_Pickaxe = registerItem("apatite_pickaxe", new ModPickaxeItem(ModToolMaterial.Apatite, 0, 0f,
            new FabricItemSettings()));
    public static final Item Aqualium_Pickaxe = registerItem("aqualium_pickaxe", new ModPickaxeItem(ModToolMaterial.Aqualium, 0, 0f,
            new FabricItemSettings()));
    public static final Item Darkonite_Pickaxe = registerItem("darkonite_pickaxe", new ModPickaxeItem(ModToolMaterial.Darkonite, 0, 0f,
            new FabricItemSettings()));
    public static final Item Jade_Pickaxe = registerItem("jade_pickaxe", new ModPickaxeItem(ModToolMaterial.Jade, 0, 0f,
            new FabricItemSettings()));
    public static final Item Light_Steel_Pickaxe = registerItem("light_steel_pickaxe", new ModPickaxeItem(ModToolMaterial.Light_Steel, 0, 0f,
            new FabricItemSettings()));
    public static final Item Light_Iron_Pickaxe = registerItem("light_iron_pickaxe", new ModPickaxeItem(ModToolMaterial.Light_Iron, 0, 0f,
            new FabricItemSettings()));
    public static final Item Light_Copper_Pickaxe = registerItem("light_copper_pickaxe", new ModPickaxeItem(ModToolMaterial.Light_Copper, 0, 0f,
            new FabricItemSettings()));
    public static final Item Redvein_Pickaxe = registerItem("redvein_pickaxe", new ModPickaxeItem(ModToolMaterial.Redvein, 0, 0f,
            new FabricItemSettings()));
    public static final Item Pixium_Pickaxe = registerItem("pixium_pickaxe", new ModPickaxeItem(ModToolMaterial.Pixium, 0, 0f,
            new FabricItemSettings()));
    public static final Item Purple_Pixium_Pickaxe = registerItem("purple_pixium_pickaxe", new ModPickaxeItem(ModToolMaterial.Purple_Pixium, 0, 0f,
            new FabricItemSettings()));
    /*public static final Item Sulfurnium_Pickaxe = registerItem("apatite_pickaxe", new ModPickaxeItem(ModToolMaterial.Apatite, 3, 2f,
            new FabricItemSettings()));*/
    public static final Item Void_Pickaxe = registerItem("void_pickaxe", new ModPickaxeItem(ModToolMaterial.Void, 0, 0f,
            new FabricItemSettings()));


    public static final Item Apatite_Pick_Axe = registerItem("apatite_pick_axe", new ModPaxelItem(ModToolMaterial.Apatite, 1, 1f,
            new FabricItemSettings()));
    public static final Item Aqualium_Pick_Axe = registerItem("aqualium_pick_axe", new ModPaxelItem(ModToolMaterial.Aqualium, 1, 1f,
            new FabricItemSettings()));
    public static final Item Darkonite_Pick_Axe = registerItem("darkonite_pick_axe", new ModPaxelItem(ModToolMaterial.Darkonite, 1, 1f,
            new FabricItemSettings()));
    public static final Item Jade_Pick_Axe = registerItem("jade_pick_axe", new ModPaxelItem(ModToolMaterial.Jade, 1, 1f,
            new FabricItemSettings()));
    public static final Item Light_Steel_Pick_Axe = registerItem("light_steel_pick_axe", new ModPaxelItem(ModToolMaterial.Light_Steel, 1, 1f,
            new FabricItemSettings()));
    public static final Item Light_Iron_Pick_Axe = registerItem("light_iron_pick_axe", new ModPaxelItem(ModToolMaterial.Light_Iron, 1, 1f,
            new FabricItemSettings()));
    public static final Item Light_Copper_Pick_Axe = registerItem("light_copper_pick_axe", new ModPaxelItem(ModToolMaterial.Light_Copper, 1, 1f,
            new FabricItemSettings()));
    public static final Item Redvein_Pick_Axe = registerItem("redvein_pick_axe", new ModPaxelItem(ModToolMaterial.Redvein, 1, 1f,
            new FabricItemSettings()));
    public static final Item Pixium_Pick_Axe = registerItem("pixium_pick_axe", new ModPaxelItem(ModToolMaterial.Pixium, 1, 1f,
            new FabricItemSettings()));
    public static final Item Purple_Pixium_Pick_Axe = registerItem("purple_pixium_pick_axe", new ModPaxelItem(ModToolMaterial.Purple_Pixium, 1, 1f,
            new FabricItemSettings()));
    /*public static final Item Sulfurnium_Pick_Axe = registerItem("apatite_pickaxe", new ModPickaxeItem(ModToolMaterial.Apatite, 3, 2f,
            new FabricItemSettings()));*/
    public static final Item Void_Pick_Axe = registerItem("void_pick_axe", new ModPaxelItem(ModToolMaterial.Void, 1, 1f,
            new FabricItemSettings()));


    //food items
    public static final Item RedApple = registerItem("red_apple", new Item(new FabricItemSettings().food(ModFoodComponents.RedApple)));
    public static final Item YellowApple = registerItem("yellow_apple", new Item(new FabricItemSettings().food(ModFoodComponents.YellowApple)));
    public static final Item GreenApple = registerItem("green_apple", new Item(new FabricItemSettings().food(ModFoodComponents.GreenApple)));
    public static final Item Turnip = registerItem("turnip", new Item(new FabricItemSettings().food(ModFoodComponents.Turnip)));
    public static final Item Lettuce = registerItem("lettuce", new Item(new FabricItemSettings().food(ModFoodComponents.Lettuce)));
    public static final Item Cherries = registerItem("cherries", new Item(new FabricItemSettings().food(ModFoodComponents.Cherries)));
    public static final Item Orange = registerItem("orange", new Item(new FabricItemSettings().food(ModFoodComponents.Orange)));
    public static final Item Peach = registerItem("peach", new Item(new FabricItemSettings().food(ModFoodComponents.Peach)));
    public static final Item Plum = registerItem("plum", new Item(new FabricItemSettings().food(ModFoodComponents.Plum)));
    public static final Item Strawberry = registerItem("strawberry", new Item(new FabricItemSettings().food(ModFoodComponents.Strawberry)));
    public static final Item Raw_Leg_Meat = registerItem("raw_leg_meat", new Item(new FabricItemSettings().food(ModFoodComponents.RawLegMeat)));
    public static final Item Raw_Mystery_Meat = registerItem("raw_mystery_meat", new Item(new FabricItemSettings().food(ModFoodComponents.RawMysteryMeat)));
    public static final Item CookedMysteryMeat = registerItem("cooked_mystery_meat", new Item(new FabricItemSettings().food(ModFoodComponents.CookedMysteryMeat)));
    public static final Item CookedLegMeat = registerItem("cooked_leg_meat", new Item(new FabricItemSettings().food(ModFoodComponents.CookedLegMeat)));
    public static final Item Coconut = registerItem("coconut", new Item(new FabricItemSettings().food(ModFoodComponents.Coconut)));
    public static final Item Blueberry = registerItem("blueberry", new Item(new FabricItemSettings().food(ModFoodComponents.Blueberry)));
    public static final Item Cranberry = registerItem("cranberry", new Item(new FabricItemSettings().food(ModFoodComponents.Cranberry)));
    public static final Item Maquiberry = registerItem("maquiberry", new Item(new FabricItemSettings().food(ModFoodComponents.Maquiberry)));
    public static final Item Salmonberry = registerItem("salmonberry", new Item(new FabricItemSettings().food(ModFoodComponents.Salmonberry)));
    public static final Item Energyberry = registerItem("energyberry", new Item(new FabricItemSettings().food(ModFoodComponents.Energyberry)));
    public static final Item Sweetberry = registerItem("sweetberry", new Item(new FabricItemSettings().food(ModFoodComponents.Sweetberry)));
    public static final Item Tarberry = registerItem("tarberry", new Item(new FabricItemSettings().food(ModFoodComponents.Tarberry)));

    public static final Item CookedSeagull = registerItem("cooked_seagull", new Item(new FabricItemSettings().food(ModFoodComponents.CookedSeagull)));
    public static final Item RawSeagull = registerItem("raw_seagull", new Item(new FabricItemSettings().food(ModFoodComponents.RawSeagull)));
    public static final Item CookedMeatball = registerItem("cooked_meatball", new Item(new FabricItemSettings().food(ModFoodComponents.CookedMeatball)));
    public static final Item RawMeatball = registerItem("raw_meatball", new Item(new FabricItemSettings().food(ModFoodComponents.RawMeatball)));
    public static final Item Pineapple = registerItem("pineapple", new Item(new FabricItemSettings().food(ModFoodComponents.Pineapple)));
    public static final Item Broccoli = registerItem("broccoli", new Item(new FabricItemSettings().food(ModFoodComponents.Broccoli)));
    public static final Item Corn = registerItem("corn", new Item(new FabricItemSettings().food(ModFoodComponents.Corn)));
    public static final Item SpicyPepper = registerItem("spicy_pepper", new Item(new FabricItemSettings().food(ModFoodComponents.SpicyPepper)));
    public static final Item Radish = registerItem("radish", new Item(new FabricItemSettings().food(ModFoodComponents.Radish)));
    public static final Item Garlic = registerItem("garlic", new Item(new FabricItemSettings().food(ModFoodComponents.Garlic)));

    //SEEDS
   public static final Item SwampCaneSeeds = registerItem("swamp_cane_seeds", new AliasedBlockItem(ModBlock.Swamp_Cane, new FabricItemSettings()));
    public static final Item SwampCane = registerItem("swamp_cane", new Item(new FabricItemSettings()));



    private static final ItemGroup ITEM_GROUP = FabricItemGroup.builder(new Identifier(DemonshotMod.MOD_ID, "misc"))
            .icon(() -> new ItemStack(Pixium_Ingot))
            .displayName(Text.translatable("Demon Shot Items"))
            .entries((context, entries) -> {
                //entities
                entries.add(Angry_Coconut_Entity);
                entries.add(Seahorse);
                entries.add(Snail);
                entries.add(Hammerhead);
                entries.add(Crawler);
                entries.add(Chaser);
                entries.add(Penanggalan);

                //signs
                entries.add(Coconut_Sign);
                //entries.add(Coconut_Hanging_Sign);

                //boats
                entries.add(Cherrywood_Boat);

                //horse armor
                entries.add(Darkonite_Horse_Armor);

                entries.add(Redvein_Shield);

                //armor
                entries.add(Apatite_Helmet);
                entries.add(Apatite_Chestplate);
                entries.add(Apatite_Leggings);
                entries.add(Apatite_Boots);
                entries.add(Aqualium_Helmet);
                entries.add(Aqualium_Chestplate);
                entries.add(Aqualium_Leggings);
                entries.add(Aqualium_Boots);
                entries.add(Darkonite_Helmet);
                entries.add(Darkonite_Chestplate);
                entries.add(Darkonite_Leggings);
                entries.add(Darkonite_Boots);
                entries.add(Pixium_Helmet);
                entries.add(Pixium_Chestplate);
                entries.add(Pixium_Leggings);
                entries.add(Pixium_Boots);
                entries.add(Redvein_Helmet);
                entries.add(Redvein_Chestplate);
                entries.add(Redvein_Leggings);
                entries.add(Redvein_Boots);

                entries.add(Fish_Creature_Helmet);
                entries.add(Fish_Creature_Chestplate);
                entries.add(Fish_Creature_Leggings);
                entries.add(Fish_Creature_Boots);

                entries.add(Flesh_Helmet);
                entries.add(Flesh_Chestplate);
                entries.add(Flesh_Leggings);
                entries.add(Flesh_Boots);

                entries.add(Wilderness_Forge_Music_Disc);

                //Swords
                entries.add(Apatite_Sword);
                entries.add(Aqualium_Sword);
                entries.add(Darkonite_Sword);
                entries.add(Jade_Sword);
                entries.add(Light_Steel_Sword);
                entries.add(Light_Iron_Sword);
                entries.add(Light_Copper_Sword);
                entries.add(Pixium_Sword);
                entries.add(Purple_Pixium_Sword);
                entries.add(Redvein_Sword);
                entries.add(Void_Sword);

                //Daggers
                entries.add(Void_Dagger);

                //Bows
                entries.add(Void_Bow);

                //Pickaxes
                entries.add(Apatite_Pickaxe);
                entries.add(Aqualium_Pickaxe);
                entries.add(Darkonite_Pickaxe);
                entries.add(Jade_Pickaxe);
                entries.add(Light_Copper_Pickaxe);
                entries.add(Light_Iron_Pickaxe);
                entries.add(Light_Steel_Pickaxe);
                entries.add(Pixium_Pickaxe);
                entries.add(Purple_Pixium_Pickaxe);
                entries.add(Redvein_Pickaxe);
                //entries.add(Sulfurnium_Pickaxe);
                entries.add(Void_Pickaxe);

                //Pick-Axe Combos
                entries.add(Apatite_Pick_Axe);
                entries.add(Aqualium_Pick_Axe);
                entries.add(Darkonite_Pick_Axe);
                entries.add(Jade_Pick_Axe);
                entries.add(Light_Copper_Pick_Axe);
                entries.add(Light_Iron_Pick_Axe);
                entries.add(Light_Steel_Pick_Axe);
                entries.add(Pixium_Pick_Axe);
                entries.add(Purple_Pixium_Pick_Axe);
                entries.add(Redvein_Pick_Axe);
                entries.add(Void_Pick_Axe);

                //Tracking Rods
                entries.add(Tracking_Rod);
                entries.add(Pixium_Tracking_Rod);
                entries.add(Apatite_Tracking_Rod);
                entries.add(Aqualium_Tracking_Rod);
                entries.add(Darkonite_Tracking_Rod);
                entries.add(Jade_Tracking_Rod);
                entries.add(Light_Copper_Tracking_Rod);
                entries.add(Light_Steel_Tracking_Rod);
                entries.add(Light_Iron_Tracking_Rod);
                entries.add(Redvein_Tracking_Rod);
                entries.add(Sulfurnium_Tracking_Rod);

                //Ingots
                entries.add(Jade_Ingot);
                entries.add(Apatite_Ingot);
                entries.add(Aqualium_Ingot);
                entries.add(Pixium_Ingot);
                entries.add(Purple_Pixium_Ingot);
                entries.add(Light_Copper_Ingot);
                entries.add(Redvein_Ingot);
                entries.add(Darkonite_Ingot);
                entries.add(Light_Steel_Ingot);
                entries.add(Light_Iron_Ingot);
                entries.add(Void_Essence);

                //Ores
                entries.add(Raw_Jade);
                entries.add(Raw_Apatite);
                entries.add(Raw_Aqualium);
                entries.add(Raw_Pixium);
                entries.add(Raw_Purple_Pixium);
                entries.add(Raw_Light_Copper);
                entries.add(Raw_Redvein);
                entries.add(Raw_Darkonite);
                entries.add(Raw_Light_Steel);
                entries.add(Raw_Light_Iron);

                //Fruit
                entries.add(RedApple);
                entries.add(YellowApple);
                entries.add(GreenApple);
                entries.add(Cherries);
                entries.add(Orange);
                entries.add(Peach);
                entries.add(Plum);
                entries.add(Strawberry);
                entries.add(Coconut);
                entries.add(Blueberry);
                entries.add(Maquiberry);
                entries.add(Cranberry);
                entries.add(Tarberry);
                entries.add(Salmonberry);
                entries.add(Sweetberry);
                entries.add(Energyberry);

                //Veggies
                entries.add(Turnip);
                entries.add(Lettuce);
                entries.add(Broccoli);
                entries.add(Corn);
                entries.add(SpicyPepper);
                entries.add(Radish);
                entries.add(Garlic);

                entries.add(SwampCaneSeeds);
                entries.add(SwampCane);

                //Meat
                entries.add(Raw_Leg_Meat);
                entries.add(Raw_Mystery_Meat);
                entries.add(CookedMysteryMeat);
                entries.add(CookedLegMeat);
                entries.add(CookedSeagull);
                entries.add(RawSeagull);
                entries.add(CookedMeatball);
                entries.add(RawMeatball);

                //Buckets
                entries.add(Blood_Bucket);
                entries.add(Sludge_Bucket);
                entries.add(SeahorseBucket);


            })
            .build();


    private static Item registerItem(String name, Item item)
    {
        return Registry.register(Registries.ITEM, new Identifier(DemonshotMod.MOD_ID, name), item);
    }


    public static void registerModItems()
    {
        System.out.println("Registering new items for Demon Shot MC. " + DemonshotMod.MOD_ID);
    }

}
