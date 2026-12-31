package com.neonvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class NeonVisual implements ClientModInitializer {
    private static KeyBinding openMenuKey;
    private static boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.neonvisual.open_menu",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_BACKSLASH,
            "category.neonvisual"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean isDown = openMenuKey.isPressed();
            if (isDown && !wasPressed) {
                if (client.currentScreen == null) {
                    NeonMenuScreen.open();
                } else if (client.currentScreen instanceof NeonMenuScreen) {
                    client.setScreen(null);
                }
            }
            wasPressed = isDown;
        });
    }
}
