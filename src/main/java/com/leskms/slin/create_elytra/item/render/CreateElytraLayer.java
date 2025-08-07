package com.leskms.slin.create_elytra.item.render;

import com.leskms.slin.create_elytra.item.CreateElytraItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.simibubi.create.content.equipment.armor.*;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public class CreateElytraLayer<T extends LivingEntity, M extends EntityModel<T>> extends BacktankArmorLayer<T, M> {
    private static final ResourceLocation ELYTRA_TEXTURE = ResourceLocation.withDefaultNamespace("textures/entity/elytra.png");
    private final CreateElytraModel<T> elytraModel;

    public CreateElytraLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
        EntityModelSet modelSet = Minecraft.getInstance().getEntityModels();
        ModelPart part = modelSet.bakeLayer(ModelLayers.ELYTRA);
        this.elytraModel = new CreateElytraModel<>(part);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, LivingEntity entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        super.render(poseStack, buffer, light, entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch);
        if (!(entity.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof CreateElytraItem createElytra)) return;
        poseStack.pushPose();
        poseStack.translate(0.0F, 0.0F, 0.125F);
        this.getParentModel().copyPropertiesTo(this.elytraModel);
        // Position Elytra on the back
        this.elytraModel.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        BlockState renderedState = createElytra.getBlock().defaultBlockState();
        SuperByteBuffer cogs = CachedBuffers.partial(BacktankRenderer.getCogsModel(renderedState), renderedState);
        cogs.translate(0, 6.5f, -11f / 16);
        ItemRenderer.getArmorFoilBuffer(buffer, RenderType.armorCutoutNoCull(ELYTRA_TEXTURE), entity.getItemBySlot(EquipmentSlot.CHEST).hasFoil());
        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityTranslucent(ELYTRA_TEXTURE));
        this.elytraModel.renderToBuffer(poseStack, vertexconsumer, light, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }

    public static void registerOn(EntityRenderer<?> entityRenderer) {
        if (!(entityRenderer instanceof LivingEntityRenderer<?, ?> livingRenderer))
            return;
        if (!(livingRenderer.getModel() instanceof HumanoidModel))
            return;
        CreateElytraLayer<?, ?> layer = new CreateElytraLayer<>(livingRenderer);
        livingRenderer.addLayer((CreateElytraLayer) layer);
    }

    public static void registerOnAll(EntityRenderDispatcher renderManager) {
        for (EntityRenderer<? extends Player> renderer : renderManager.getSkinMap().values())
            registerOn(renderer);
    }
}
