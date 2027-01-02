/* This file contains AI-generated content */

package com.immorrtalz.worldborderonxaeromap.client;

import com.immorrtalz.worldborderonxaeromap.ClientConfig;
import com.immorrtalz.worldborderonxaeromap.common.ColorTools;
import com.immorrtalz.worldborderonxaeromap.common.ColorTools.Color;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
//? if >=1.21.11 {
/*import net.minecraft.client.renderer.rendertype.RenderType;
*///?} else {
import net.minecraft.client.renderer.RenderType;
//?}
import net.minecraft.world.level.border.BorderStatus;
import net.minecraft.world.level.border.WorldBorder;
import org.joml.Matrix4f;

public final class WorldBorderRenderer
{
	private WorldBorderRenderer() {}

	public static void render(Matrix4f matrix, MultiBufferSource.BufferSource buffers, RenderType layer, WorldBorder border, double cameraX, double cameraZ, double scale)
	{
		if (scale <= 0 || !Double.isFinite(scale)) return;

		// Units here are blocks
		Window window = Minecraft.getInstance().getWindow();

		final double w = window.getWidth() / (2 * scale);
		final double h = window.getHeight() / (2 * scale);
		final double left = border.getMinX() - cameraX;
		final double right = border.getMaxX() - cameraX;
		final double top = border.getMinZ() - cameraZ;
		final double bottom = border.getMaxZ() - cameraZ;
		final double r = ClientConfig.WORLD_BORDER_THICKNESS.get() / (2 * scale);

		// Skip if the viewport is completely inside the world border
		if (left + r <= -w && right - r >= w && top + r <= -h && bottom - r >= h)
			return;

		final Color configColor = ClientConfig.WORLD_BORDER_COLOR.get();
		final int borderColor = configColor == Color.DEFAULT || border.getStatus() != BorderStatus.STATIONARY ?
			(0xFF000000 | border.getStatus().getColor()) : ColorTools.getColor(configColor);
		final int outsideColorOpacity = (int)Math.round(255 * ClientConfig.OUTSIDE_WORLD_BORDER_OPACITY.get());
		final int outsideColor = ColorTools.withAlpha(0, outsideColorOpacity);

		final VertexConsumer vertices = buffers.getBuffer(layer);

		if (outsideColorOpacity > 0)
		{
			rect(vertices, matrix, w, h, -w, -h, w, top, outsideColor);
			rect(vertices, matrix, w, h, -w, bottom, w, h, outsideColor);
			rect(vertices, matrix, w, h, -w, top, left, bottom, outsideColor);
			rect(vertices, matrix, w, h, right, top, w, bottom, outsideColor);
		}

		rect(vertices, matrix, w, h, left - r, top - r, right + r, top + r, borderColor);
		rect(vertices, matrix, w, h, left - r, bottom - r, right + r, bottom + r, borderColor);
		rect(vertices, matrix, w, h, left - r, top + r, left + r, bottom - r, borderColor);
		rect(vertices, matrix, w, h, right - r, top + r, right + r, bottom - r, borderColor);

		buffers.endBatch(layer);
	}

	private static void rect(VertexConsumer vc, Matrix4f m, double w, double h, double x0, double z0, double x1, double z1, int color)
	{
		final float left = (float)Math.max(-w, x0);
		final float right = (float)Math.min(w, x1);
		final float top = (float)Math.max(-h, z0);
		final float bottom = (float)Math.min(h, z1);

		if (left >= right || top >= bottom) return;

		vc.addVertex(m, left, top, 0).setColor(color);
		vc.addVertex(m, left, bottom, 0).setColor(color);
		vc.addVertex(m, right, bottom, 0).setColor(color);
		vc.addVertex(m, right, top, 0).setColor(color);
	}
}