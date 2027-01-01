package com.immorrtalz.worldborderonxaeromap;

import com.immorrtalz.worldborderonxaeromap.common.ColorTools.Color;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class ClientConfig
{
	public static final ModConfigSpec SPEC;
	public static final ModConfigSpec.IntValue WORLD_BORDER_THICKNESS;
	public static final ModConfigSpec.EnumValue<Color> WORLD_BORDER_COLOR;
	public static final ModConfigSpec.DoubleValue OUTSIDE_WORLD_BORDER_OPACITY;

	static
	{
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

		WORLD_BORDER_THICKNESS = builder
			.comment("Border thickness.")
			.defineInRange("worldBorderThickness", 3, 1, 16);

		WORLD_BORDER_COLOR = builder
			.comment("Border color. Default is its actual in-game color.")
			.defineEnum("worldBorderColor", Color.DEFAULT);

		OUTSIDE_WORLD_BORDER_OPACITY = builder
			.comment("Black shading outside the border. 0.0 disables it, 1.0 is fully black.")
			.defineInRange("outsideWorldBorderOpacity", 0.5, 0.0, 1.0);

		SPEC = builder.build();
	}

	private ClientConfig() {}
}