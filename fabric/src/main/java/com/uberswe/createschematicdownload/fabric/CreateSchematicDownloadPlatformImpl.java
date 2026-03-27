package com.uberswe.createschematicdownload.fabric;

import net.fabricmc.loader.api.FabricLoader;

public class CreateSchematicDownloadPlatformImpl {
    public static String getModVersion(String modId) {
        return FabricLoader.getInstance().getModContainer(modId).get().getMetadata().getVersion().getFriendlyString();
    }
}
