package com.neonvisual;

import com.neonvisual.modules.FOV;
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

        int menuW = 240, menuH = 160;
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

        // Ползунок FOV
        int sliderX = left + 15;
        int sliderY = top + 110;
        int sliderW = menuW - 30;
        int sliderH = 10;
        ctx.fill(sliderX, sliderY, sliderX + sliderW, sliderY + sliderH, 0xFF333333);
        float percent = (FOV.getFov() - 30) / (150f - 30f);
        int fillW = (int) (sliderW * percent);
        ctx.fill(sliderX, sliderY, sliderX + fillW, sliderY + sliderH, 0xFF00FF00);
        ctx.drawText(textRenderer, "FOV: " + FOV.getFov(), sliderX, sliderY - 12, 0xFFFFFF, true);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        int menuW = 240, menuH = 160;
        int left = width / 2 - menuW / 2, top = height / 2 - menuH / 2;

        int y = top + 30;
        for (Module m : ModuleManager.modules) {
            if (mx >= left + 10 && mx <= left + menuW - 10 && my >= y - 4 && my <= y + 16) {
                m.toggle();
                return true;
            }
            y += 18;
        }

        int sliderX = left + 15;
        int sliderY = top + 110;
        int sliderW = menuW - 30;
        if (mx >= sliderX && mx <= sliderX + sliderW && my >= sliderY - 5 && my <= sliderY + 15) {
            float percent = (float) ((mx - sliderX) / sliderW);
            int newFov = (int) (30 + percent * (150 - 30));
            FOV.setFov(newFov);
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        int menuW = 240, menuH = 160;
        int left = width / 2 - menuW / 2, top = height / 2 - menuH / 2;
        int sliderX = left + 15;
        int sliderY = top + 110;
        int sliderW = menuW - 30;
        if (mouseX >= sliderX && mouseX <= sliderX + sliderW && mouseY >= sliderY - 5 && mouseY <= sliderY + 15) {
            float percent = (float) ((mouseX - sliderX) / sliderW);
            FOV.setFov((int) (30 + percent * (150 - 30)));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean shouldPause() { return false; }

    public static void open() {
        MinecraftClient.getInstance().setScreen(new NeonMenuScreen());
    }
}
