package com.uberswe.createschematicdownload.forge;

import net.minecraftforge.fml.ModList;

public class CreateSchematicDownloadPlatformImpl {
    public static String getModVersion(String modId) {
        return ModList.get().getModContainerById(modId).get().getModInfo().getVersion().toString();
    }
}
