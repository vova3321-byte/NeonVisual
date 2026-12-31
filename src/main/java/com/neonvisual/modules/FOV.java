package com.neonvisual.modules;

import com.neonvisual.Module;
import net.minecraft.client.MinecraftClient;

public class FOV extends Module {
    private static double oldFov = -1;

    public FOV() {
        super("FOV");
    }

    @Override
    protected void onEnable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        oldFov = mc.options.getFov().getValue();
        mc.options.getFov().setValue(100); // FOV 100
    }

    @Override
    protected void onDisable() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        if (oldFov >= 0) mc.options.getFov().setValue((int) oldFov);
    }
}
