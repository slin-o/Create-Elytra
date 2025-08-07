package com.leskms.slin.create_elytra;

import com.leskms.slin.create_elytra.item.render.CreateElytraLayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import static com.leskms.slin.create_elytra.Create_elytra.MODID;
import static com.leskms.slin.create_elytra.Create_elytra.LOGGER;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        LOGGER.info("HELLO FROM CLIENT SETUP");
        LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void addEntityRendererLayers(EntityRenderersEvent.AddLayers event) {
        EntityRenderDispatcher dispatcher = Minecraft.getInstance()
                .getEntityRenderDispatcher();
        CreateElytraLayer.registerOnAll(dispatcher);
    }
//
//    @SubscribeEvent
//    public static void RegisterBER(EntityRenderersEvent.RegisterRenderers event){
//        event.registerBlockEntityRenderer(ModBlockEntityTypes.CREATE_ELYTRA.get(), CreateElytraRenderer::new);
//    }


}
