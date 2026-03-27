package com.uberswe.createschematicdownload;

import net.minecraft.client.gui.GuiGraphics;

public class DownloadIcon {
	public void render(GuiGraphics graphics, int x, int y) {
		graphics.blit(CreateSchematicDownload.ICONS_ATLAS, x, y, 0, 0, 16, 16);
	}
}
