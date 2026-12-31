package com.neonvisual.modules;

import com.neonvisual.Module;
import net.minecraft.client.MinecraftClient;

public class FOV extends Module {
    private static int fovValue = 100;

    public FOV() {
        super("FOV");
    }

    @Override
    protected void onEnable() {
        applyFov();
    }

    @Override
    protected void onDisable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) mc.options.getFov().setValue(70);
    }

    public static void setFov(int value) {
        fovValue = Math.max(30, Math.min(150, value));
        if (MinecraftClient.getInstance().options != null) {
            MinecraftClient.getInstance().options.getFov().setValue(fovValue);
        }
    }

    public static int getFov() {
        return fovValue;
    }

    private void applyFov() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) mc.options.getFov().setValue(fovValue);
    }
}
