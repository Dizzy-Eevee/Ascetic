package org.violetmoon.ascetic.content.repurposes.block;

import org.jetbrains.annotations.Nullable;
import org.violetmoon.zeta.block.ZetaBlock;
import org.violetmoon.zeta.module.ZetaModule;

import net.minecraft.core.BlockPos;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class QuartzOreBlock extends ZetaBlock {
	
	private static final IntProvider EXP_RANGE = UniformInt.of(2, 5);

	public QuartzOreBlock(String regname, @Nullable ZetaModule module, Properties properties) {
		super(regname, module, properties);
	}

    @Override
    public int getExpDrop(BlockState state, LevelAccessor level, BlockPos pos,BlockEntity blockEntity, Entity breaker, ItemStack tool) {
        return EXP_RANGE.sample(level.getRandom());
    }
	
}
