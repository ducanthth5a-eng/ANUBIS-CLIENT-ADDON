package com.th3n0m4d.p10.mixin;

import com.th3n0m4d.p10.modules.SwingSpeedModule;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "getCurrentSwingDuration", at = @At("RETURN"), cancellable = true)
    private void p10$swingSpeed(CallbackInfoReturnable<Integer> cir) {
        SwingSpeedModule module = SwingSpeedModule.INSTANCE;
        // isEnabled() is assumed: check against ClientModule if the build fails here
        if (module != null && module.isEnabled()) {
            cir.setReturnValue(Math.max(1, Math.round(cir.getReturnValue() / SwingSpeedModule.SPEED)));
        }
    }
}
