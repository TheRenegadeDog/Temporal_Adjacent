package net.therenegadedog.temporaladjacent.core.blocks;

import com.geckolib.animatable.GeoItem;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.therenegadedog.temporaladjacent.client.models.TardisBlockModel;
import net.therenegadedog.temporaladjacent.core.ModBlockEntities;
import net.therenegadedog.temporaladjacent.core.ModSounds;
import net.therenegadedog.temporaladjacent.core.block_entities.TardisBlockEntity;
import org.jspecify.annotations.Nullable;

public class TardisBlock extends Block implements EntityBlock {
    public TardisBlock(Properties properties) {
        super(properties.noOcclusion().emissiveRendering((state, level, pos) -> false));
    }

    public static VoxelShape SHAPE = Block.box(0, 0, 0, 16, 32, 16);

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (level.getBlockEntity(pos) instanceof TardisBlockEntity tardis) {
                tardis.toggleDoor();
            }
        }
        return InteractionResult.SUCCESS;
    }
    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (player.getMainHandItem().is(Items.CLOCK) && level.isDarkOutside()) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.ZEITON_CLOCK_USE.get(), SoundSource.BLOCKS);
            player.sendOverlayMessage(Component.literal("It is currently nighttime!"));
        }
        if (player.getMainHandItem().is(Items.CLOCK) && level.isBrightOutside()) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.ZEITON_CLOCK_USE.get(), SoundSource.BLOCKS);
            player.sendOverlayMessage(Component.literal("It is currently daytime!"));
        }
        if (player.getMainHandItem().is(Items.MAP)) {
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.ZEITON_CLOCK_USE.get(), SoundSource.BLOCKS);
            player.sendOverlayMessage(Component.literal("The TARDIS is located at: " + pos.getX() + "," + pos.getY() + "," + pos.getZ() +" ."));

        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return ModBlockEntities.TARDIS_BLOCK_ENTITY_TYPE.get().create(worldPosition, blockState);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }
}