package org.violetmoon.ascetic.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.violetmoon.ascetic.content.revamps.module.WalkablePathsModule;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.client.player.AbstractClientPlayer;

@Mixin(AbstractClientPlayer.class)
public class AbstractClientPlayerMixin {

	@ModifyExpressionValue(method = "getFieldOfViewModifier", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;getAttributeValue(Lnet/minecraft/core/Holder;)D"))
	private double updateFieldOfViewModifier(double og) {
		AbstractClientPlayer player = (AbstractClientPlayer) (Object) this;
		return WalkablePathsModule.adjustFov(player, og);
	}
	
}
