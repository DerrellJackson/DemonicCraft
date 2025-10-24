package net.luck.demonshotmc;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.luck.demonshotmc.data.ModModelProvider;
import net.luck.demonshotmc.data.ModWorldGenerator;
import net.luck.demonshotmc.world.biome.ModBiomes;
import net.luck.demonshotmc.world.dimension.ModDimensions;
import net.luck.demonshotmc.world.feature.ModConfiguredFeatures;
import net.luck.demonshotmc.world.feature.ModPlacedFeatures;
import net.luck.demonshotmc.world.gen.ModWorldGeneration;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKeys;

public class DemonshotModDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

//        pack.addProvider(ModBlockTagProvider::new);
//        pack.addProvider(ModItemTagProvider::new);
//        pack.addProvider(ModBlockLootTableGenerator::new);
        pack.addProvider(ModModelProvider::new);
//        pack.addProvider(ModRecipeGenerator::new);
//        pack.addProvider(ModPaintingVariantTagProvider::new);
//        pack.addProvider(ModAdvancementProvider::new);
//        pack.addProvider(ModPOITagProvider::new);
//        pack.addProvider(ModFluidTagProvider::new);
        pack.addProvider(ModWorldGenerator::new);
        pack.addProvider(ModWorldGeneration::new);

    }

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder)
    {
        registryBuilder.addRegistry(RegistryKeys.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.PLACED_FEATURE, ModPlacedFeatures::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.BIOME, ModBiomes::bootstrap);
        registryBuilder.addRegistry(RegistryKeys.DIMENSION_TYPE, ModDimensions::bootstrapType);
    }

}