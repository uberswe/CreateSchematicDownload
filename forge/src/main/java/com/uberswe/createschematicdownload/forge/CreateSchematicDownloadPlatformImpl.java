package com.uberswe.createschematicdownload.forge;

import com.uberswe.createschematicdownload.CreateSchematicDownload;
import net.minecraftforge.fml.ModList;

public class CreateSchematicDownloadPlatformImpl {
    public static String getModVersion() {
        return ModList.get().getModContainerById(CreateSchematicDownload.MOD_ID).get().getModInfo().getVersion().toString();
    }
}
