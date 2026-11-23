package net.therenegadedog.temporaladjacent.core.block_entities;

import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.constant.DefaultAnimations;
import com.geckolib.util.GeckoLibUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.therenegadedog.temporaladjacent.core.ModBlockEntities;
import net.therenegadedog.temporaladjacent.core.ModSounds;

import java.util.function.Supplier;

public class TardisBlockEntity extends BlockEntity implements GeoBlockEntity{
    BlockPos pos;
    private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

    private boolean doorOpen = false;

    private static final RawAnimation DOOR_OPEN =
            RawAnimation.begin().thenPlayAndHold("animation.tardis.door_open");
    private static final RawAnimation DOOR_CLOSE =
            RawAnimation.begin().thenPlayAndHold("animation.tardis.door_close");

    public TardisBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.TARDIS_BLOCK_ENTITY_TYPE.get(),worldPosition, blockState);
    }
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(DefaultAnimations.triggerOnlyController()
                .triggerableAnim("Door_Open", DOOR_OPEN)
                .triggerableAnim("Door_Close", DOOR_CLOSE));
    }


    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.geoCache;
    }

    public void toggleDoor() {
        doorOpen = !doorOpen;

        if (doorOpen) {
            triggerAnim("Actions", "Door_Open");
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.ZEITON_CLOCK_USE.get(), SoundSource.BLOCKS);
        } else {
            triggerAnim("Actions", "Door_Close");
            level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.ZEITON_CLOCK_USE.get(), SoundSource.BLOCKS);
        }
    }

    public boolean isDoorOpen() {
        return doorOpen;
    }
}