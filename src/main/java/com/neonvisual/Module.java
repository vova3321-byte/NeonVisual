package com.neonvisual;

import net.minecraft.client.MinecraftClient;

public abstract class Module {
    protected final MinecraftClient mc = MinecraftClient.getInstance();
    private final String name;
    private boolean toggled;

    public Module(String name) { this.name = name; }
    public String getName() { return name; }
    public boolean isToggled() { return toggled; }

    public void toggle() {
        toggled = !toggled;
        if (toggled) onEnable(); else onDisable();
    }

    protected void onEnable() {}
    protected void onDisable() {}
    public void onUpdate() {}
}
