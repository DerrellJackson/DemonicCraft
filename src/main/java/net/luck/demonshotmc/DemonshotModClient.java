package net.luck.demonshotmc;

import com.terraformersmc.terraform.boat.api.client.TerraformBoatClientHelper;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.luck.demonshotmc.block.ModBlock;
import net.luck.demonshotmc.entity.ModBlockEntities;
import net.luck.demonshotmc.entity.ModBoats;
import net.luck.demonshotmc.entity.ModEntities;
import net.luck.demonshotmc.entity.client.*;
import net.luck.demonshotmc.fluid.ModFluids;
import net.luck.demonshotmc.util.ModWoodTypes;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.TexturedRenderLayers;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactories;
import net.minecraft.client.render.block.entity.HangingSignBlockEntityRenderer;
import net.minecraft.client.render.block.entity.SignBlockEntityRenderer;

@Environment(EnvType.CLIENT)
public class DemonshotModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        //Entities
        EntityRendererRegistry.register(ModEntities.Coconut_Crank, AngryCoconutEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Seahorse, SeahorseEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Snail, SnailEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Hammerhead, HammerheadEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Crawler, CrawlerEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Chaser, ChaserEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.Penanggalan, PenanggalanEntityRenderer::new);

        //Boats
        TerraformBoatClientHelper.registerModelLayers(ModBoats.Cherry_Boat_ID, false);


        //THIS MAKES THE BLOCK SEE THROUGH

        //Trapdoors
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Apatite_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Aqualium_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Darkonite_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Jade_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Light_Copper_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Light_Steel_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Light_Iron_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Pixium_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Purple_Pixium_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Redvein_Trapdoor, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Sulfurnium_Trapdoor, RenderLayer.getCutout());

        //Wood Doors
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Bar_Door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Window_Door, RenderLayer.getTranslucent());

        //Metal Doors
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Redvein_Door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Redvein_Window_Door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Sulfurnium_Door, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Sulfurnium_Window_Door, RenderLayer.getTranslucent());

        //FLOWERS
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Yellow_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Yellow_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Red_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Red_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Blue_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Blue_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Purple_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Purple_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.White_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.White_Thorn_Eye_Flower, RenderLayer.getCutout());

        //POTTED FLOWERS
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Yellow_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Yellow_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Red_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Red_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Blue_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Blue_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Purple_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_Purple_Thorn_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_White_Eye_Flower, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Potted_White_Thorn_Eye_Flower, RenderLayer.getCutout());

        //CROPS
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Swamp_Cane, RenderLayer.getCutout());

        //SAPLINGS
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Sapling_Block, RenderLayer.getCutout());

        //LEAFS
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Leaf_Block, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(ModBlock.Coconut_Leaf_With_Coconut_Block, RenderLayer.getCutout());

        //FLUIDS
        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.Blood_Still,
                new SimpleFluidRenderHandler(SimpleFluidRenderHandler.WATER_STILL,
                        SimpleFluidRenderHandler.WATER_FLOWING,
                        SimpleFluidRenderHandler.WATER_OVERLAY, 11141120));
        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.Blood_Flowing,
                new SimpleFluidRenderHandler(SimpleFluidRenderHandler.WATER_STILL,
                        SimpleFluidRenderHandler.WATER_FLOWING,
                        SimpleFluidRenderHandler.WATER_OVERLAY, 11141120));

        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.Sludge_Still,
                new SimpleFluidRenderHandler(SimpleFluidRenderHandler.WATER_STILL,
                        SimpleFluidRenderHandler.WATER_FLOWING,
                        SimpleFluidRenderHandler.WATER_OVERLAY, 0));
        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.Sludge_Flowing,
                new SimpleFluidRenderHandler(SimpleFluidRenderHandler.WATER_STILL,
                        SimpleFluidRenderHandler.WATER_FLOWING,
                        SimpleFluidRenderHandler.WATER_OVERLAY, 0));

        //Sign stuff
        TexturedRenderLayers.SIGN_TYPE_TEXTURES.put(ModWoodTypes.coconut_wood, TexturedRenderLayers.getSignTextureId(ModWoodTypes.coconut_wood));

        BlockEntityRendererFactories.register(ModBlockEntities.MOD_SIGN_BLOCK_ENTITY, SignBlockEntityRenderer::new);
        BlockEntityRendererFactories.register(ModBlockEntities.MOD_HANGING_SIGN_BLOCK_ENTITY, HangingSignBlockEntityRenderer::new);

    }
}
