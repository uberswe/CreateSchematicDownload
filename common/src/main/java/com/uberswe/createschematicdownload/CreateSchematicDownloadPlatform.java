package com.uberswe.createschematicdownload;

import dev.architectury.injectables.annotations.ExpectPlatform;

public class CreateSchematicDownloadPlatform {
	@ExpectPlatform
    public static String getModVersion(String modId) {
        throw new AssertionError("Method call expected to be replaced at compile time");
    }
}
