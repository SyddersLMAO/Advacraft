package com.sydders.advacraft.entity.client;

import com.sydders.advacraft.Advacraft;
import com.sydders.advacraft.entity.custom.PenguinEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class PenguinRenderer extends MobEntityRenderer<PenguinEntity, PenguinRenderState, PenguinModel> {

    public PenguinRenderer(EntityRendererFactory.Context context) {
        super(context, new PenguinModel(context.getPart(PenguinModel.PENGUIN)), 0.75f);
    }

    @Override
    public Identifier getTexture(PenguinRenderState state) {
        return Identifier.of(Advacraft.MOD_ID, "textures/entity/penguin.png");
    }

    @Override
    public void render(PenguinRenderState state, MatrixStack matrixStack,
                       OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) {
        if(state.baby) {
            matrixStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            matrixStack.scale(1f, 1f, 1f);
        }

        super.render(state, matrixStack, orderedRenderCommandQueue, cameraRenderState);
    }

    @Override
    public PenguinRenderState createRenderState() {
        return new PenguinRenderState();
    }

    @Override
    public void updateRenderState(PenguinEntity livingEntity, PenguinRenderState livingEntityRenderState, float f) {
        super.updateRenderState(livingEntity, livingEntityRenderState, f);
        livingEntityRenderState.idleAnimationState.copyFrom(livingEntity.idleAnimationState);
    }
}
