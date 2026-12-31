package com.neonvisual.modules;

import com.neonvisual.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TargetHUD extends Module {
    private static final double MAX_DISTANCE = 64.0;
    private static final int MAX_PLAYERS = 10;

    public TargetHUD() {
        super("TargetHUD");
        HudRenderCallback.EVENT.register(this::onRenderHud);
    }

    private void onRenderHud(DrawContext context, RenderTickCounter tickCounter) {
        if (!isToggled() || mc.world == null || mc.player == null || mc.options.hudHidden) return;

        List<PlayerEntity> players = new ArrayList<>();
        for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player) continue;
            if (mc.player.distanceTo(p) > MAX_DISTANCE) continue;
            players.add(p);
        }
        players.sort(Comparator.comparingDouble(p -> mc.player.distanceTo(p)));
        if (players.size() > MAX_PLAYERS) players = players.subList(0, MAX_PLAYERS);

        int x = 5, y = 5;
        context.drawText(mc.textRenderer, "§e§lTargets:", x, y, 0xFFFFFF, true);
        y += 12;
        if (players.isEmpty()) {
            context.drawText(mc.textRenderer, "§7Нет игроков", x, y, 0xAAAAAA, true);
            return;
        }
        for (PlayerEntity p : players) {
            String name = p.getName().getString();
            double dist = mc.player.distanceTo(p);
            float health = p.getHealth();
            String text = String.format("%s §7[%.1f] §c♥%.0f", name, dist, health);
            context.drawText(mc.textRenderer, text, x, y, 0xFFFFFF, true);
            y += 10;
        }
    }
}
