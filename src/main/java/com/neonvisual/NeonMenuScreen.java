package com.neonvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class NeonMenuScreen extends Screen {
    protected NeonMenuScreen() {
        super(Text.literal("NeonVisual"));
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_BACKSLASH || keyCode == GLFW.GLFW_KEY_ESCAPE) {
            this.close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x88000000);

        int menuW = 220, menuH = 120;
        int left = width / 2 - menuW / 2, top = height / 2 - menuH / 2;

        ctx.fill(left, top, left + menuW, top + menuH, 0xDD111122);
        ctx.fill(left, top, left + menuW, top + 1, 0xFF88CCFF);
        ctx.fill(left, top + menuH - 1, left + menuW, top + menuH, 0xFF88CCFF);
        ctx.fill(left, top, left + 1, top + menuH, 0xFF88CCFF);
        ctx.fill(left + menuW - 1, top, left + menuW, top + menuH, 0xFF88CCFF);

        ctx.drawText(textRenderer, "NeonVisual", left + 10, top + 8, 0xFFFFFF, false);

        int y = top + 30;
        for (Module m : ModuleManager.modules) {
            String status = m.isToggled() ? "§aON" : "§cOFF";
            ctx.drawText(textRenderer, m.getName() + " " + status, left + 15, y, 0xFFFFFF, false);
            y += 18;
        }
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int menuW = 220, menuH = 120;
        int left = width / 2 - menuW / 2, top = height / 2 - menuH / 2;
        int y = top + 30;
        for (Module m : ModuleManager.modules) {
            if (mx >= left + 10 && mx <= left + menuW - 10 && my >= y - 4 && my <= y + 16) {
                m.toggle();
                return true;
            }
            y += 18;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean shouldPause() { return false; }

    public static void open() {
        MinecraftClient.getInstance().setScreen(new NeonMenuScreen());
    }
}
