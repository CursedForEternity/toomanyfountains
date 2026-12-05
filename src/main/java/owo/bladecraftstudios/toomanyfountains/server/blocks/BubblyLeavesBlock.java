package owo.bladecraftstudios.toomanyfountains.server.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import owo.bladecraftstudios.toomanyfountains.server.registries.DWParticles;

public class BubblyLeavesBlock extends LeavesBlock {
    public BubblyLeavesBlock(Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings("deprecation")
    public boolean skipRendering(BlockState state, BlockState adjacentBlockState, Direction side) {
        return adjacentBlockState.is(this) || super.skipRendering(state, adjacentBlockState, side);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource randomSource) {
        super.animateTick(state, level, pos, randomSource);
        if (randomSource.nextInt(20) == 0) {
            BlockPos posBelow = pos.below();
            BlockState stateBelow = level.getBlockState(posBelow);

            if (!isFaceFull(stateBelow.getCollisionShape(level, posBelow), Direction.UP)) {
                ParticleUtils.spawnParticleBelow(level, pos, randomSource, DWParticles.BUBBLY_BUBBLE.get());
            }
        }
    }
}
