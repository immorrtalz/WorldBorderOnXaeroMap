package com.immorrtalz.worldborderonxaeromap.client.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.immorrtalz.worldborderonxaeromap.client.WorldBorderRenderer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import xaero.map.MapProcessor;
import xaero.map.gui.GuiMap;
import xaero.map.world.MapDimension;
import xaero.map.world.MapWorld;

@Mixin(value = GuiMap.class, remap = false)
public abstract class GuiMapMixin
{
	@Shadow private double cameraX;
	@Shadow private double cameraZ;
	@Shadow private double scale;
	@Shadow private MapProcessor mapProcessor;

	@Inject(method = "render", at = @At(value = "INVOKE", target = "Lxaero/map/element/MapElementRenderHandler;render"))
	private void worldborderonxaeromap$draw(GuiGraphics graphics, int mouseX, int mouseY, float delta, CallbackInfo ci)
	{
		Minecraft mc = Minecraft.getInstance();
		if (mc.level == null || mapProcessor == null) return;

		MapWorld world = mapProcessor.getMapWorld();
		if (world == null) return;

		MapDimension dimension = world.getCurrentDimension();
		if (dimension == null || !mc.level.dimension().equals(dimension.getDimId())) return;

		// Use the same transform and buffers as Xaero's map elements.
		//? if >=1.21.8 {
		/*var matrix = xaero.map.WorldMap.worldMapClientOnly.getMapScreenPoseStack().last().pose();
		var layer = xaero.map.graphics.CustomRenderTypes.MAP_COLOR_OVERLAY;
		*///?} else {
		var matrix = graphics.pose().last().pose();
		var layer = net.minecraft.client.renderer.RenderType.gui();
		//?}

		//? if >=1.21.11 {
		/*var buffers = mc.renderBuffers().bufferSource();
		*///?} else {
		var buffers = mapProcessor.getCvc().getRenderTypeBuffers();
		//?}
		WorldBorderRenderer.render(matrix, buffers, layer, mc.level.getWorldBorder(), cameraX, cameraZ, scale);
	}
}