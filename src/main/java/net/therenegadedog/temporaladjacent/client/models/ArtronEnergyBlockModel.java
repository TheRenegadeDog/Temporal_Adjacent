package net.therenegadedog.temporaladjacent.client.models;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import net.minecraft.resources.Identifier;
import net.therenegadedog.temporaladjacent.TemporalAdjacent;
import net.therenegadedog.temporaladjacent.core.block_entities.ArtronEnergyBlockEntity;
import net.therenegadedog.temporaladjacent.core.block_entities.TardisBlockEntity;

public class ArtronEnergyBlockModel extends GeoModel<ArtronEnergyBlockEntity> {
    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "artron_energy_block");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "textures/block_entity/artron_energy_block.png");
    }

    @Override
    public Identifier getAnimationResource(ArtronEnergyBlockEntity animatable) {
        return Identifier.fromNamespaceAndPath(TemporalAdjacent.MOD_ID, "artron_energy_block");
    }
}
