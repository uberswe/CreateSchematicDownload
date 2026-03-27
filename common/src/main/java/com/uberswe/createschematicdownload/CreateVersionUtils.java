package com.uberswe.createschematicdownload;

public class CreateVersionUtils {
	public static boolean is60x() {
		return CreateSchematicDownloadPlatform.getModVersion("create").startsWith("6.0");
	}

	public static boolean is05x() {
		return CreateSchematicDownloadPlatform.getModVersion("create").startsWith("0.5");
	}

	// In Create 6.0.x this class has been moved to Catnip
	public static Class<?> getScreenElementClass() {
		try {
			return is05x() ? Class.forName("com.simibubi.create.foundation.gui.element.ScreenElement") : Class.forName("net.createmod.catnip.gui.element.ScreenElement");
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Could not locate ScreenElement class");
		}
	}
}
