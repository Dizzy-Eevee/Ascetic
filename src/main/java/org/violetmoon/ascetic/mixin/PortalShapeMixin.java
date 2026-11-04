package org.violetmoon.ascetic.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.violetmoon.ascetic.content.removals.module.NoNetherModule;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.PortalShape;

@Mixin(PortalShape.class)
public class PortalShapeMixin {

	@ModifyVariable(method = "createPortalBlocks", at = @At("STORE"), ordinal = 0)
	private BlockState modifyPortalBlockState(BlockState og) {
		return NoNetherModule.getPortalBlockState(og);
	}
}
