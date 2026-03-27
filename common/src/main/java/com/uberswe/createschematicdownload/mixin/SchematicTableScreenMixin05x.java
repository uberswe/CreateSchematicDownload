package com.uberswe.createschematicdownload.mixin;

import com.simibubi.create.content.schematics.table.SchematicTableScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

// Applied on Create 0.5.x
@Mixin(SchematicTableScreen.class)
public abstract class SchematicTableScreenMixin05x {
    @ModifyConstant(
            method = "init",
            constant = @Constant(intValue = 21, ordinal = 3)
    )
    private int createschematicdownload$patchRefreshButtonY(int y) {
        return 32;
    }
}
