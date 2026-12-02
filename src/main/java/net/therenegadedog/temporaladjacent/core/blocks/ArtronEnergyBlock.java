package net.therenegadedog.temporaladjacent.core.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.therenegadedog.temporaladjacent.core.ModBlockEntities;
import org.jspecify.annotations.Nullable;

import java.util.Properties;

public class ArtronEnergyBlock extends Block implements EntityBlock {
    public ArtronEnergyBlock(Properties properties) {
        super(properties.noOcclusion().emissiveRendering((state, level, pos) -> false));

    }
    public static VoxelShape SHAPE = Block.box(0, 0, 0, 16, 16, 16);


    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return ModBlockEntities.ARTRON_ENERGY_BLOCK_ENTITY_TYPE.get().create(worldPosition, blockState);
    }
}
