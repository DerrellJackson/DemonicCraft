package net.luck.demonshotmc.data;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.item.ModItem;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.family.BlockFamilies;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        BlockStateModelGenerator.BlockTexturePool Coconut_P = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlock.Coconut_Wood_Planks_Block);
        Coconut_P.family(BlockFamilies.register(ModBlock.Coconut_Wood_Planks_Block).sign(ModBlock.Coconut_Sign, ModBlock.Coconut_Wall_Sign).build());

        blockStateModelGenerator.registerHangingSign(ModBlock.Stripped_Coconut_Log, ModBlock.Coconut_Hanging_Sign, ModBlock.Coconut_Hanging_Wall_Sign);


    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {

        //itemModelGenerator.register(ModItem.DRIFTWOOD_CHEST_BOAT, Models.GENERATED);
        itemModelGenerator.register(ModItem.Cherrywood_Boat, Models.GENERATED);

        itemModelGenerator.register(ModItem.Darkonite_Horse_Armor, Models.GENERATED);
    }
}
