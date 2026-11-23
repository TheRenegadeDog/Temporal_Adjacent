package net.therenegadedog.temporaladjacent.client.renderer.block;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import net.minecraft.world.phys.AABB;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.therenegadedog.temporaladjacent.client.models.TardisBlockModel;
import net.therenegadedog.temporaladjacent.core.block_entities.TardisBlockEntity;

public class TardisBlockEntityRenderer<R extends BlockEntityRenderState & GeoRenderState> extends GeoBlockRenderer<TardisBlockEntity, R>
{
    public TardisBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(context, new TardisBlockModel());
        withScale(0.6f);
        withRenderLayer(AutoGlowingGeoLayer::new);
        }

    @Override
    public int getViewDistance() {
        return 164;
    }

    @Override // <-- This changes the bounding box for the renderer, if this goes away the TARDIS wont stay rendered when you looka way.
    public AABB getRenderBoundingBox(TardisBlockEntity blockEntity) {
        return super.getRenderBoundingBox(blockEntity).inflate(2.0D,2.0D,2.0D);
        }
}
