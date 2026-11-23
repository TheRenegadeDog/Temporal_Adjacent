package net.therenegadedog.temporaladjacent.core.worldgen.dimension;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TimelineTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.attribute.*;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.CardinalLighting;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.FixedBiomeSource;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.therenegadedog.temporaladjacent.TemporalAdjacent;

import java.awt.*;
import java.util.Optional;

public class ModDimensions {
    public static final ResourceKey<LevelStem> SPACE_KEY = ResourceKey.create(Registries.LEVEL_STEM,
            Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "space"));
    public static final ResourceKey<Level> SPACE_LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,
            Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "space"));
    public static final ResourceKey<DimensionType> SPACE_DIM_TYPE_KEY = ResourceKey.create(Registries.DIMENSION_TYPE,
            Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "space_type"));

    public static void boostrapType(BootstrapContext<DimensionType> context) {
        var timeline = context.lookup(Registries.TIMELINE);
        var clocks = context.lookup(Registries.WORLD_CLOCK);

        context.register(SPACE_DIM_TYPE_KEY, new DimensionType(
                true,
                true,
                false,
                false,
                1.0,
                0,
                256,
                256,
                BlockTags.INFINIBURN_OVERWORLD,
                1.0f,
                new DimensionType.MonsterSettings(ConstantInt.of(0), 0),
                DimensionType.Skybox.OVERWORLD,
                CardinalLighting.Type.DEFAULT,
                EnvironmentAttributeMap.builder()
                        .set(EnvironmentAttributes.BED_RULE, BedRule.EXPLODES)
                        .set(EnvironmentAttributes.CLOUD_HEIGHT, 0f)
                        .set(EnvironmentAttributes.CLOUD_COLOR, 0x000000)
                        .set(EnvironmentAttributes.SKY_COLOR, 0xFF00000)
                        .build(),
                timeline.getOrThrow(TimelineTags.IN_OVERWORLD),
                Optional.of(clocks.getOrThrow(WorldClocks.OVERWORLD))));
    }
    public static void bootstrapStem(BootstrapContext<LevelStem> context) {
        var biomes = context.lookup(Registries.BIOME);
        var dimensionTypes = context.lookup(Registries.DIMENSION_TYPE);
        var noiseGenSettings = context.lookup(Registries.NOISE_SETTINGS);

        // Multi noise biome source using climate parameters uses 7 parameters.
        // Fixed biome is one biome
        NoiseBasedChunkGenerator singleBiomeGenerator = new NoiseBasedChunkGenerator(
            new FixedBiomeSource(biomes.getOrThrow(Biomes.THE_VOID)),
                noiseGenSettings.getOrThrow(NoiseGeneratorSettings.END));

        context.register(SPACE_KEY, new LevelStem(dimensionTypes.getOrThrow(ModDimensions.SPACE_DIM_TYPE_KEY), singleBiomeGenerator));
    }
}
