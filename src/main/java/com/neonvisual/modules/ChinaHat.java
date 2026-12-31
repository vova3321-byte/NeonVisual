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
        // Основание (широкое, плоское) — золотое
        float baseW = 0.8f, baseH = 0.05f, baseD = 0.8f;
        float y1 = 0, y2 = y1 + baseH;
        drawCube(buffer, matrix, -baseW/2, y1, -baseD/2, baseW/2, y2, baseD/2, 1f, 0.8f, 0f, 1f);

        // Верхушка (конус из кубиков) — красная
        float coneW = 0.3f, coneH = 0.3f, coneD = 0.3f;
        float cy1 = y2, cy2 = cy1 + coneH;
        drawCube(buffer, matrix, -coneW/2, cy1, -coneD/2, coneW/2, cy2, coneD/2, 1f, 0f, 0f, 1f);

        // Кончик
        float tipW = 0.1f, tipH = 0.1f, tipD = 0.1f;
        float ty1 = cy2, ty2 = ty1 + tipH;
        drawCube(buffer, matrix, -tipW/2, ty1, -tipD/2, tipW/2, ty2, tipD/2, 1f, 0f, 0f, 1f);
    }

    private void drawCube(VertexConsumer buffer, Matrix4f matrix, float x1, float y1, float z1, float x2, float y2, float z2, float r, float g, float b, float a) {
        // Нижняя грань
        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);

        // Верхняя грань
        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);

        // Передняя грань
        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);

        // Задняя грань
        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);

        // Левая грань
        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y1, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x1, y2, z1).color(r, g, b, a).normal(0, 1, 0);

        // Правая грань
        buffer.vertex(matrix, x2, y1, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z1).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, a).normal(0, 1, 0);
        buffer.vertex(matrix, x2, y1, z2).color(r, g, b, a).normal(0, 1, 0);
    }
}
