package com.uberswe.createschematicdownload.mixin;

import com.simibubi.create.content.schematics.table.SchematicTableScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

// Applied on Create 6.0.x
@Mixin(SchematicTableScreen.class)
public abstract class SchematicTableScreenMixin60x {
    @ModifyConstant(
            method = "init",
            constant = @Constant(intValue = 206)
    )
    private int createschematicdownload$patchRefreshButtonX(int x) {
        return x + 1;
    }

    @ModifyConstant(
            method = "init",
            constant = @Constant(intValue = 21, ordinal = 2)
    )
    private int createschematicdownload$patchRefreshButtonY(int y) {
        return 32;
    }
}
