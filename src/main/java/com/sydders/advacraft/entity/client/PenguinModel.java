package com.sydders.advacraft.entity.client;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.entity.custom.PenguinEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
public class PenguinModel extends EntityModel<PenguinRenderState> {
	public static final EntityModelLayer PENGUIN = new EntityModelLayer(Identifier.of(Advacraft.MOD_ID, "penguin"), "main");
	private final ModelPart penguin;
	private final ModelPart body;
	private final ModelPart head;

	private final Animation walkingAnimation;
	private final Animation idlingAnimation;

	public PenguinModel(ModelPart root) {
        super(root);
        this.penguin = root.getChild("penguin");
        this.body = this.penguin.getChild("body");
		this.head = this.body.getChild("head");

		this.walkingAnimation = PenguinAnimations.WALKING.createAnimation(root);
		this.idlingAnimation = PenguinAnimations.IDLE.createAnimation(root);
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData penguin = modelPartData.addChild("penguin", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.5F));

		ModelPartData body = penguin.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -8.0F, -2.5F, 6.0F, 8.0F, 5.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, 0.0F, 0.0F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create().uv(20, 13).cuboid(-2.0F, -3.0F, -2.0F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(22, 9).cuboid(-1.0F, -2.0F, -3.0F, 2.0F, 1.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -8.0F, -0.5F));

		ModelPartData right_foot = penguin.addChild("right_foot", ModelPartBuilder.create().uv(0, 13).cuboid(-1.5F, 0.0F, -7.0F, 3.0F, 0.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(-1.5F, 0.0F, 2.5F));

		ModelPartData left_foot = penguin.addChild("left_foot", ModelPartBuilder.create().uv(0, 20).cuboid(-1.5F, 0.0F, -7.0F, 3.0F, 0.0F, 7.0F, new Dilation(0.0F)), ModelTransform.origin(1.5F, 0.0F, 2.5F));

		ModelPartData right_wing = penguin.addChild("right_wing", ModelPartBuilder.create().uv(20, 20).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 6.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(-3.0F, -7.0F, 0.0F));

		ModelPartData left_wing = penguin.addChild("left_wing", ModelPartBuilder.create().uv(22, 0).cuboid(0.0F, 0.0F, -1.5F, 0.0F, 6.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(3.0F, -7.0F, 0.0F));
		return TexturedModelData.of(modelData, 32, 32);
	}

	@Override
	public void setAngles(PenguinRenderState state) {
        super.setAngles(state);
		this.setHeadAngles(state.relativeHeadYaw, state.pitch);

		this.walkingAnimation.applyWalking(state.limbSwingAnimationProgress, state.limbSwingAmplitude, 2f, 2.5f);
		this.idlingAnimation.apply(state.idleAnimationState, state.age, 1f);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
		headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

		this.head.yaw = headYaw * 0.017453292F;
		this.head.pitch = headPitch * 0.017453292F;
	}
}