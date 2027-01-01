package com.immorrtalz.worldborderonxaeromap;

import com.mojang.logging.LogUtils;

import org.slf4j.Logger;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(value = WorldBorderOnXaeroMap.MODID, dist = Dist.CLIENT)
public class WorldBorderOnXaeroMap
{
	public static final String MODID = "worldborderonxaeromap";
	public static final Logger LOGGER = LogUtils.getLogger();

	public WorldBorderOnXaeroMap(ModContainer container)
		{ container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC, "worldborderonxaeromap.toml"); }
}