package com.uberswe.createschematicdownload.forge;

import net.minecraftforge.fml.ModList;

public class CreateSchematicDownloadPlatformImpl {
    public static String getModVersion(String modId) {
        if (ModList.get() == null) {
            // The Mixin plugin accesses this method before the ModList is populated by Forge.
            // Determine Create version loosely using class move heuristic.
            if (modId.equals("create")) {
                try {
                    Class.forName("com.simibubi.create.foundation.gui.element.ScreenElement");
                    return "0.5.x";
                } catch (ClassNotFoundException e) {
	                return "6.0.x";
                }
            }

            throw new UnsupportedOperationException("ModList is not available yet. Cannot determine version of mod " + modId);
        }

        return ModList.get().getModContainerById(modId).get().getModInfo().getVersion().toString();
    }
}
