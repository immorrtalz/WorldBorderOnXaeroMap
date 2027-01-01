package com.immorrtalz.worldborderonxaeromap.common;

import java.util.Map;

public class ColorTools
{
	public enum Color
	{
		DEFAULT,
		RED,
		ORANGE,
		YELLOW,
		LIME,
		GREEN,
		CYAN,
		LIGHT_BLUE,
		BLUE,
		PURPLE,
		MAGENTA,
		PINK,
		BROWN,
		BLACK,
		GRAY,
		LIGHT_GRAY,
		WHITE
	}

	private static final Map<Color, Integer> COLORS = Map.ofEntries(
		Map.entry(Color.DEFAULT, 0xFF000000),
		Map.entry(Color.RED, 0xFFCC2929),
		Map.entry(Color.ORANGE, 0xFFD97D21),
		Map.entry(Color.YELLOW, 0xFFD9A816),
		Map.entry(Color.LIME, 0xFFADCC14),
		Map.entry(Color.GREEN, 0xFF55CC3D),
		Map.entry(Color.CYAN, 0xFF29CCB1),
		Map.entry(Color.LIGHT_BLUE, 0xFF21ABD9),
		Map.entry(Color.BLUE, 0xFF456DE5),
		Map.entry(Color.PURPLE, 0xFFAA4CD9),
		Map.entry(Color.MAGENTA, 0xFFCC47B6),
		Map.entry(Color.PINK, 0xFFD94174),
		Map.entry(Color.BROWN, 0xFF592412),
		Map.entry(Color.BLACK, 0xFF1A1A1A),
		Map.entry(Color.GRAY, 0xFF404040),
		Map.entry(Color.LIGHT_GRAY, 0xFF808080),
		Map.entry(Color.WHITE, 0xFFCCCCCC));

	public static int getColor(Color color) { return COLORS.get(color); }

	public static int withAlpha(int color, int alpha) { return alpha << 24 | color & 0xFFFFFF; }
	public static int withAlpha(Color color, int alpha) { return withAlpha(getColor(color), alpha); }
}