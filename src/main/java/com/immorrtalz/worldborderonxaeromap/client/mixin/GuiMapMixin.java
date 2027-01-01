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

		WorldBorderRenderer.render(graphics, mc.level.getWorldBorder(), cameraX, cameraZ, scale);
	}
}