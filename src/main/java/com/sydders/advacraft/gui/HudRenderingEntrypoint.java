package com.sydders.advacraft.gui;

import com.sydders.advacraft.Advacraft;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;

public class HudRenderingEntrypoint {
    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        assert client.player != null;
        String armor_points = String.valueOf(client.player.getArmor());

        int y = context.getScaledWindowHeight() - 11;
        int x;

        if (client.player.getMainArm() == Arm.RIGHT) {
            x = context.getScaledWindowWidth() / 2 + 105;
        } else {
            x = context.getScaledWindowWidth() / 2 - 105;
        }

        Identifier texture = Identifier.of(Advacraft.MOD_ID, "textures/gui/hud/armor_background.png");
        context.drawTexture(RenderPipelines.GUI_TEXTURED, texture, x-10, y-10, 0, 0, 20, 20, 20, 20);

        context.drawCenteredTextWithShadow(client.textRenderer, armor_points, x, y-5, 0xFFFFFFFF);
    }
}
