package org.violetmoon.ascetic.content.repurposes.gen;

import java.util.function.Function;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.phys.Vec3;

// lazy workaround for not being able to unwrap tags during load table load events
public class LootTagResolverCondition implements LootItemCondition {

	public static final MapCodec<? extends LootTagResolverCondition> CODEC = createCodec(LootTagResolverCondition::new);
	private final TagKey<Biome> tag;

	public LootTagResolverCondition(TagKey<Biome> tag) {
		this.tag = tag;
	}

	@Override
	public boolean test(LootContext t) {
		Vec3 origin = t.getParamOrNull(LootContextParams.ORIGIN);
		if(origin == null)
			return false; // is this even possible lol

		return t.getLevel().getBiome(BlockPos.containing(origin)).is(tag);
	}
	
	public TagKey<Biome> getBiome() {
		return tag;
	}

	protected static <T extends LootTagResolverCondition> MapCodec<T> createCodec(Function<TagKey<Biome>, T> factory) {
		return RecordCodecBuilder.mapCodec(instance -> 
			instance
			.group(
					TagKey.codec(Registries.BIOME)
						.fieldOf("tag")
						.forGetter(LootTagResolverCondition::getBiome))
			.apply(instance, factory)
		);
	}

	@Override
	public LootItemConditionType getType() {
		return null;
	}

	public static class Builder implements LootItemCondition.Builder {

		private final TagKey<Biome> tag;

		public Builder(TagKey<Biome> tag) {
			this.tag = tag;
		}

		@Override
		public LootItemCondition build() {
			return new LootTagResolverCondition(tag);
		}

	}

}
