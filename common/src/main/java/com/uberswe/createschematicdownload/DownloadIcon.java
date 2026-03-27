package com.uberswe.createschematicdownload;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.foundation.gui.element.ScreenElement;
import net.minecraft.client.gui.GuiComponent;

public class DownloadIcon implements ScreenElement {
	@Override
	public void render(PoseStack ms, int x, int y) {
        RenderSystem.setShaderTexture(0, CreateSchematicDownload.ICONS_ATLAS);
        GuiComponent.blit(ms, x, y, 0, 0, 0, 16, 16, 256, 256);
	}
}
