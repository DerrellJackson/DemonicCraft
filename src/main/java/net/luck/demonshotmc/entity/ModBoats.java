package net.luck.demonshotmc.entity;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.item.ModItem;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class ModBoats {
    public static final Identifier Cherry_Boat_ID = new Identifier(DemonshotMod.MOD_ID, "cherrywood_boat");
    //public static final Identifier DRIFTWOOD_CHEST_BOAT_ID = new Identifier(DemonshotMod.MOD_ID, "driftwood_chest_boat");

    public static final RegistryKey<TerraformBoatType> DRIFTWOOD_BOAT_KEY = TerraformBoatTypeRegistry.createKey(Cherry_Boat_ID);

    public static void registerBoats() {
        TerraformBoatType driftwoodBoat = new TerraformBoatType.Builder()
                .item(ModItem.Cherrywood_Boat)
                //.chestItem(ModItem.DRIFTWOOD_CHEST_BOAT)
                //.planks(ModBlock.DRIFTWOOD_PLANKS.asItem())
                .build();

        Registry.register(TerraformBoatTypeRegistry.INSTANCE, DRIFTWOOD_BOAT_KEY, driftwoodBoat);
    }
}
