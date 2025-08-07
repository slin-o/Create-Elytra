package com.leskms.slin.create_elytra.item.render;

import com.google.common.collect.ImmutableList;
import com.leskms.slin.create_elytra.item.CreateElytraItem;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class CreateElytraModel<T extends LivingEntity> extends AgeableListModel<T> {
    private final ModelPart rightWing;
    private final ModelPart leftWing;

    public CreateElytraModel(ModelPart root) {
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        CubeDeformation cubedeformation = new CubeDeformation(1.0F);
        partdefinition.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(22, 0).addBox(-10.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, cubedeformation), PartPose.offsetAndRotation(5.0F, 0.0F, 0.0F, 0.2617994F, 0.0F, -0.2617994F));
        partdefinition.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(22, 0).mirror().addBox(0.0F, 0.0F, 0.0F, 10.0F, 20.0F, 2.0F, cubedeformation), PartPose.offsetAndRotation(-5.0F, 0.0F, 0.0F, 0.2617994F, 0.0F, 0.2617994F));
        return LayerDefinition.create(meshdefinition, 64, 32);
    }

    protected @NotNull Iterable<ModelPart> headParts() {
        return ImmutableList.of();
    }

    protected @NotNull Iterable<ModelPart> bodyParts() {
        return ImmutableList.of(this.leftWing, this.rightWing);
    }

    public void setupAnim(LivingEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        float yRot = 0.0F;  // Horizontal wing position
        float zRot = -(float)Math.PI / 2.0F;  // Wings rotated out
        float xRot = 0.0F;
        float heightOffset = 0.0F;
        float horizontalOffset = 5F; // Horizontal offset for wings

        ItemStack stack = entity.getItemBySlot(EquipmentSlot.CHEST);



        if (entity.isFallFlying()){ // Gliding Behavior
            float flapSpeed = 0.4F;
            float flapAmplitude = 0.25F;
            xRot = (float)Math.sin(ageInTicks * flapSpeed) * flapAmplitude; // Flap wings
        } else if (entity.isCrouching()) { // Crouching Behavior
            heightOffset = 3.0F;
            yRot = (float)Math.PI / 8F;  // Angle wings when crouching
        }
        if (stack.getItem() instanceof CreateElytraItem item && !item.canElytraFly(stack, entity)) { // Backtank Empty Behavior
            zRot = -(float)Math.PI / 16F; // Wings point down when no air left

            if (entity.isCrouching()) {
                yRot = 0F;
                xRot = (float)Math.PI / 8F;
            }
        }




        



        // Apply positions
        this.leftWing.y = heightOffset;
        this.rightWing.y = heightOffset;
        this.leftWing.x = horizontalOffset;

        // For player entities, use smooth interpolation
        if (entity instanceof AbstractClientPlayer abstractclientplayer) {
            abstractclientplayer.elytraRotX += (xRot - abstractclientplayer.elytraRotX) * 0.1F;
            abstractclientplayer.elytraRotY += (yRot - abstractclientplayer.elytraRotY) * 0.1F;
            abstractclientplayer.elytraRotZ += (zRot - abstractclientplayer.elytraRotZ) * 0.1F;
            this.leftWing.xRot = abstractclientplayer.elytraRotX;
            this.leftWing.yRot = abstractclientplayer.elytraRotY;
            this.leftWing.zRot = abstractclientplayer.elytraRotZ;
        } else {
            this.leftWing.xRot = xRot;
            this.leftWing.yRot = yRot;
            this.leftWing.zRot = zRot;
        }

        // Mirror for right wing
        this.rightWing.yRot = -this.leftWing.yRot;
        this.rightWing.xRot = this.leftWing.xRot;
        this.rightWing.zRot = -this.leftWing.zRot;
        this.rightWing.x = -this.leftWing.x;
    }
}