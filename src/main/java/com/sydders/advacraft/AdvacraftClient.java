package com.sydders.advacraft;

import com.sydders.advacraft.entity.ModEntities;
import com.sydders.advacraft.entity.client.PenguinModel;
import com.sydders.advacraft.entity.client.PenguinRenderer;
import com.sydders.advacraft.gui.HudRenderingEntrypoint;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.util.Identifier;

public class AdvacraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.of(Advacraft.MOD_ID, "before_chat"), HudRenderingEntrypoint::render);
        HudElementRegistry.removeElement(VanillaHudElements.ARMOR_BAR);

        EntityModelLayerRegistry.registerModelLayer(PenguinModel.PENGUIN, PenguinModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.PENGUIN, PenguinRenderer::new);
    }
}
