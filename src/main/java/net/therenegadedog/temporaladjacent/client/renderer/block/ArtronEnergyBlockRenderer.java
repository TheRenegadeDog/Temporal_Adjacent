package net.therenegadedog.temporaladjacent.client.renderer.block;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import net.minecraft.world.phys.AABB;

import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.therenegadedog.temporaladjacent.client.models.ArtronEnergyBlockModel;
import net.therenegadedog.temporaladjacent.core.block_entities.ArtronEnergyBlockEntity;

public class ArtronEnergyBlockRenderer<R extends BlockEntityRenderState & GeoRenderState> extends GeoBlockRenderer<ArtronEnergyBlockEntity, R>
{
    public ArtronEnergyBlockRenderer(BlockEntityRendererProvider.Context context) {
        super(context, new ArtronEnergyBlockModel());
        withRenderLayer(AutoGlowingGeoLayer::new);
    }

    @Override
    public int getViewDistance() {
        return 164;
    }

    @Override
    public AABB getRenderBoundingBox(ArtronEnergyBlockEntity blockEntity) {
        return super.getRenderBoundingBox(blockEntity).inflate(2.0D,2.0D,2.0D);
    }
}
