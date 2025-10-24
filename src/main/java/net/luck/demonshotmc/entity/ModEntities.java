package net.luck.demonshotmc.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.luck.demonshotmc.DemonshotMod;
import net.luck.demonshotmc.entity.custom.*;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEntities {
    public static final EntityType<AngryCoconutEntity> Coconut_Crank = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "angry_coconut_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, AngryCoconutEntity::new)
                    .dimensions(EntityDimensions.fixed(0.6f, 0.5f)).build());

    public static final EntityType<SeahorseEntity> Seahorse = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "seahorse_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, SeahorseEntity::new)
                    .dimensions(EntityDimensions.fixed(0.45f, 0.56f)).build());

    public static final EntityType<SnailEntity> Snail = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "snail_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, SnailEntity::new)
                    .dimensions(EntityDimensions.fixed(0.15f, 0.31f)).build());

    public static final EntityType<HammerheadEntity> Hammerhead = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "hammerhead_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, HammerheadEntity::new)
                    .fireImmune()//KEEP FIRE IMMUNE OR RESCALE IT CORRECTLY, IS WATER ENTITY SO NO WORRIES
                    .dimensions(EntityDimensions.fixed(1.5f, 1.75f)).build());

    public static final EntityType<CrawlerEntity> Crawler = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "crawler_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CrawlerEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0f, 1.0f)).build());
    public static final EntityType<ChaserEntity> Chaser = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "melee_skeleton_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, ChaserEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0f, 2.0f))
                    .build());

    public static final EntityType<PenanggalanEntity> Penanggalan = Registry.register(
            Registries.ENTITY_TYPE, new Identifier(DemonshotMod.MOD_ID, "penanggalan_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, PenanggalanEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0f, 1.0f))
                    .build());



    public static void registerModEntities()
    {
        FabricDefaultAttributeRegistry.register(Coconut_Crank, AngryCoconutEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Seahorse, SeahorseEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Snail, SnailEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Hammerhead, HammerheadEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Crawler, CrawlerEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Chaser, ChaserEntity.setAttributes());
        FabricDefaultAttributeRegistry.register(Penanggalan, ChaserEntity.setAttributes());
    }

}
