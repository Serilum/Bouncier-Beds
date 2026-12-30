package com.serilum.bouncierbeds.mixin;

import com.serilum.bouncierbeds.events.BouncyBedEvent;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = LivingEntity.class, priority = 1001)
public class LivingEntityMixin {
	@Inject(method = "stopSleeping()V", at = @At(value = "TAIL"))
	public void stopSleeping(CallbackInfo ci) {
		LivingEntity livingEntity = (LivingEntity)(Object)this;

		BouncyBedEvent.onWakeUp(livingEntity.level(), livingEntity);
	}
}
