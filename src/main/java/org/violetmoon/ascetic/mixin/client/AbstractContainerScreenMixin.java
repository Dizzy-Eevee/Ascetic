package org.violetmoon.ascetic.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.violetmoon.ascetic.content.removals.module.NoExperienceModule;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.GrindstoneScreen;
import net.minecraft.network.chat.Component;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin {

	@ModifyExpressionValue(method = "renderLabels", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;title:Lnet/minecraft/network/chat/Component;"))
	private Component replaceTitle(Component og) {
		AbstractContainerScreen<?> screen = (AbstractContainerScreen<?>) (Object) this;
		if(screen instanceof GrindstoneScreen)
			return NoExperienceModule.Client.getGrindstoneTitle(og);
		
		return og;
	}

}
