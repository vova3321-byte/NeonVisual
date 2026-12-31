package com.neonvisual.modules;

import com.neonvisual.Module;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import org.joml.Matrix4f;

public class ChinaHat extends Module {
    public ChinaHat() {
        super("ChinaHat");
        WorldRenderEvents.LAST.register(this::onRender);
    }

    private void onRender(WorldRenderContext context) {
        if (!isToggled() || mc.player == null || mc.world == null) return;

        Vec3d cam = context.camera().getPos();
        MatrixStack matrices = context.matrixStack();
        if (matrices == null) return;

        Vec3d basePos = mc.player.getPos().add(0, mc.player.getHeight() + 0.15, 0).subtract(cam);
        matrices.push();
        matrices.translate(basePos.x, basePos.y, basePos.z);

        float tickDelta = mc.getRenderTickCounter().getTickDelta(false);
        float yaw = mc.player.prevYaw + (mc.player.getYaw() - mc.player.prevYaw) * tickDelta;
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        VertexConsumerProvider.Immediate consumers = mc.getBufferBuilders().getEntityVertexConsumers();
        VertexConsumer buffer = consumers.getBuffer(RenderLayer.getDebugQuads());

        drawHat(buffer, matrix);

        consumers.draw();
        matrices.pop();
    }

    private void drawHat(VertexConsumer buffer, Matrix4f matrix) {
        // Основание — широкий куб, золотой
        float baseW = 0.8f, baseH = 0.06f, baseD = 0.8f;
        float y1 = 0;
        float y2 = y1 + baseH;
        drawCube(buffer, matrix, -baseW/2, y1, -baseD/2, baseW/2, y2, baseD/2, 1f, 0.8f, 0f, 1f);

        // Конус из 6 уровней, красный
        float coneW = 0.6f;
        float coneH = 0.35f;
        int levels = 6;
        float levelH = coneH / levels;
        float startY = y2;

        for (int i = 0; i < levels; i++) {
            float w = coneW * (1f - i / (float) levels * 0.8f);
            float d = w;
            float cy1 = startY + i * levelH;
            float cy2 = cy1 + levelH;
            drawCube(buffer, matrix, -w/2, cy1, -d/2, w/2, cy2, d/2, 1f, 0f, 0f, 1f);
        }

        // Кончик — маленький куб, красный
        float tipW = 0.08f, tipH = 0.08f, tipD = 0.08f;
        float ty1 = startY + coneH;
        float ty2 = ty1 + tipH;
        drawCube(buffer, matrix, -tipW/2, ty1, -tipD/2, tipW/2, ty2, tipD/2, 1f, 0f, 0f, 1f);
    }

    private void drawCube(VertexConsumer buffer, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2, float z2, float r, float g, float b, float a) {
        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);

        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);

        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);

        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);

        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);

        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
    }
}
