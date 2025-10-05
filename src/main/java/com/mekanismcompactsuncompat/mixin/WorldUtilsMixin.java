package com.mekanismcompactsuncompat.mixin;

import com.mekanismcompactsuncompat.MekanismCompactSunCompat;
import mekanism.common.util.WorldUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = WorldUtils.class, remap = false)
public class WorldUtilsMixin {
    @Inject(method = "canSeeSun", at = @At("HEAD"), cancellable = true)
    private static void canSeeSunMixin(Level world, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if(MekanismCompactSunCompat.checkSun(world, pos)) cir.setReturnValue(true);
    }
}
