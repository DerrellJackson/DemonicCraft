package net.luck.demonshotmc.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.block.ModBlock;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static final BlockEntityType<ModSignBlockEntity> MOD_SIGN_BLOCK_ENTITY = Registry.register(Registries.BLOCK_ENTITY_TYPE,
            new Identifier(DemonshotMod.MOD_ID, "mod_sign_entity"),
            FabricBlockEntityTypeBuilder.create(ModSignBlockEntity::new,
                    ModBlock.Coconut_Sign, ModBlock.Coconut_Wall_Sign).build());

    public static final BlockEntityType<ModHangingSignBlockEntity> MOD_HANGING_SIGN_BLOCK_ENTITY = Registry.register(Registries.BLOCK_ENTITY_TYPE,
            new Identifier(DemonshotMod.MOD_ID, "mod_hanging_sign_entity"),
            FabricBlockEntityTypeBuilder.create(ModHangingSignBlockEntity::new,
                    ModBlock.Coconut_Hanging_Sign, ModBlock.Coconut_Hanging_Wall_Sign).build(null));


    public static void registerBlockEntities() {
        DemonshotMod.LOGGER.info("Registering Block Entities for " + DemonshotMod.MOD_ID);

    }
}