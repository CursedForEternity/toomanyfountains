package owo.bladecraftstudios.toomanyfountains.server.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import owo.bladecraftstudios.toomanyfountains.TooManyFountains;

import java.util.List;

public class NbtStructureFeature extends Feature<NoneFeatureConfiguration> {
    private static final List<ResourceLocation> PILLARS = List.of(
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/tall_pillar_small"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/tall_pillar_small"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/tall_pillar_medium"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/tall_pillar_medium"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/tall_pillar_large"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/wide_pillar_small"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/wide_pillar_small"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/wide_pillar_medium"),
            ResourceLocation.fromNamespaceAndPath(TooManyFountains.MODID, "deepend_pillars/wide_pillar_large")
    );

    public NbtStructureFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        if (level.getServer() == null) return false;
        StructureTemplateManager manager = level.getServer().getStructureManager();

        ResourceLocation chosen = PILLARS.get(random.nextInt(PILLARS.size()));
        StructureTemplate template = manager.get(chosen).orElse(null);
        if (template == null) return false;

        Rotation rotation = Rotation.getRandom(random);
        Vec3i size = template.getSize(rotation);

        BlockPos placePos = origin.offset(-size.getX() / 2, -3, -size.getZ() / 2);

        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(rotation)
                .setMirror(Mirror.NONE)
                .setIgnoreEntities(true);

        return template.placeInWorld(level, placePos, placePos, settings, random, 2);
    }
}
