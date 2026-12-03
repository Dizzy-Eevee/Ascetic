package org.violetmoon.ascetic.content.revamps.module;

import org.violetmoon.ascetic.base.Ascetic;
import org.violetmoon.ascetic.base.util.AsceticWorldgenWeights;
import org.violetmoon.ascetic.content.repurposes.block.WildCropBlock;
import org.violetmoon.ascetic.content.revamps.gen.WildCropConfig;
import org.violetmoon.ascetic.content.revamps.gen.WildCropGenerator;
import org.violetmoon.zeta.config.Config;
import org.violetmoon.zeta.config.type.CompoundBiomeConfig;
import org.violetmoon.zeta.event.bus.LoadEvent;
import org.violetmoon.zeta.event.bus.PlayEvent;
import org.violetmoon.zeta.event.load.ZCommonSetup;
import org.violetmoon.zeta.event.load.ZRegister;
import org.violetmoon.zeta.event.play.entity.player.ZPlayerInteract;
import org.violetmoon.zeta.module.ZetaLoadModule;
import org.violetmoon.zeta.module.ZetaModule;
import org.violetmoon.zeta.world.WorldGenHandler;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;

@ZetaLoadModule(category = Ascetic.MODULE_REVAMPS)
public class WildCropsModule extends ZetaModule {

	@Config public static boolean allowReplating = true;
	
	@Config public WildCropConfig carrot = new WildCropConfig(30, 8, 12, 4, 50, 150, 
			CompoundBiomeConfig.fromBiomeReslocs(false, "minecraft:plains", "minecraft:meadow", "minecraft:sunflower_plains"));
	
	@Config public WildCropConfig potato = new WildCropConfig(12, 4, 7, 2, 80, 150, 
			CompoundBiomeConfig.fromBiomeReslocs(false, "minecraft:windswept_hills", "minecraft:windswept_gravelly_hills", "minecraft:windswept_forest"));
	
	public static WildCropBlock wildCarrot;
	public static WildCropBlock wildPotato;
	
	@LoadEvent
	public void register(ZRegister event) {
        wildCarrot = new WildCropBlock("wild_carrot", this);
        wildPotato = new WildCropBlock("wild_potato", this);
	}
	
	@LoadEvent
	public void setup(ZCommonSetup event) {
		WorldGenHandler.addGenerator(this, new WildCropGenerator(carrot, wildCarrot), Decoration.VEGETAL_DECORATION, AsceticWorldgenWeights.WILD_CARROT);
		WorldGenHandler.addGenerator(this, new WildCropGenerator(potato, wildPotato), Decoration.VEGETAL_DECORATION, AsceticWorldgenWeights.WILD_POTATO);
	}
	
	@PlayEvent
	public void onUse(ZPlayerInteract.RightClickBlock event) {
		if(!allowReplating)
			return;
		
		Player player = event.getEntity();
		InteractionHand hand = event.getHand();
		ItemStack stack = player.getItemInHand(hand);
		
		Block toPlace = null;
		if(stack.getItem() == Items.CARROT)
			toPlace = wildCarrot;
		else if(stack.getItem() == Items.POTATO)
			toPlace = wildPotato;
		
		if(toPlace == null)
			return;
		
		Level level = event.getLevel();
		BlockPos pos = event.getPos();
		BlockState state = level.getBlockState(pos);
		if(state.getBlock() != Blocks.GRASS_BLOCK)
			return;
		
		BlockPos above = pos.above();
		BlockState stateAbove = level.getBlockState(above);
		if(!stateAbove.isAir())
			return;
		
		BlockState placeState = toPlace.defaultBlockState();
		if(level.isClientSide) {
			player.swing(hand);
		} else {
			level.setBlock(above, placeState, 1 | 2);
		}
		
        SoundType soundtype = placeState.getSoundType(level, above, player);
        level.playSound(
            player,
            above,
            placeState.getSoundType(level, pos, player).getPlaceSound(),
            SoundSource.BLOCKS,
            (soundtype.getVolume() + 1.0F) / 2.0F,
            soundtype.getPitch() * 0.8F
        );
        level.gameEvent(GameEvent.BLOCK_PLACE, above, GameEvent.Context.of(player, placeState));
        stack.consume(1, player);
		
		event.setCanceled(true);
		event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
	}
	
}
