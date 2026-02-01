package com.sydders.advacraft.entity.client;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;

public class PenguinRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState = new AnimationState();

    @Override
    public void clearExtraData() {
        super.clearExtraData();
        this.idleAnimationState.stop();
    }
}
