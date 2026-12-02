package net.therenegadedog.temporaladjacent.core.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Properties;

public class ArtronEnergyBlock extends Block implements EntityBlock {
    public ArtronEnergyBlock(Properties properties) {
        super(properties.noOcclusion().emissiveRendering((state, level, pos) -> false));

    }
    public static VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);


    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return null;
    }
}
