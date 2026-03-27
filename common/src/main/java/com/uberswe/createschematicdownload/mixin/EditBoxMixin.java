package com.uberswe.createschematicdownload.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.uberswe.createschematicdownload.HintEditBox;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(EditBox.class)
public abstract class EditBoxMixin extends AbstractWidget implements HintEditBox {
	public EditBoxMixin(int x, int y, int width, int height, Component message) {
		super(x, y, width, height, message);
	}

	@Shadow
	public abstract String getValue();

	@Shadow
	@Final
	private Font font;
	@Shadow
	private boolean bordered;
	@Shadow
	@Nullable
	private String suggestion;
	@Unique
	@Nullable
	private Component createschematicdownload$hint;

	@Override
	public void createschematicdownload$setHint(@Nullable Component hint) {
		this.createschematicdownload$hint = hint;
	}

	@Inject(
			method = "renderButton",
			at = @At(
					value = "FIELD",
					target = "Lnet/minecraft/client/gui/components/EditBox;suggestion:Ljava/lang/String;",
					shift = At.Shift.BEFORE,
					opcode = Opcodes.GETFIELD)
	)
	private void createschematicdownload$renderHint(PoseStack poseStack, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
		boolean suggestionSet = this.suggestion != null && !this.suggestion.isEmpty();
		if (this.getValue().isEmpty() && this.createschematicdownload$hint != null && !suggestionSet) {
		    int x = this.bordered ? this.x + 4 : this.x;
            int y = this.bordered ? this.y + (this.height - 8) / 2 : this.y;
			this.font.drawShadow(poseStack, this.createschematicdownload$hint, x, y, 0xD3D3D3);
		}
	}
}
