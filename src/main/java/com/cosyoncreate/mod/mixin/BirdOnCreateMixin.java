package com.cosyoncreate.mod.mixin;

import com.cosyoncreate.mod.Machines;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "pigcart.cosycritters.particle.BirdParticle")
public abstract class BirdOnCreateMixin {
    @Shadow
    public double x;
    @Shadow
    public double y;
    @Shadow
    public double z;
    @Shadow
    public ClientLevel level;

    @Shadow
    public abstract void remove();

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void leaveMachines(CallbackInfo ci) {
        BlockPos here = BlockPos.containing(this.x, this.y, this.z);
        BlockPos below = BlockPos.containing(this.x, this.y - 0.7, this.z);
        if (Machines.block(this.level.getBlockState(here)) || Machines.block(this.level.getBlockState(below))) {
            this.remove();
            ci.cancel();
            return;
        }
        AABB box = new AABB(this.x - 4, this.y - 4, this.z - 4, this.x + 4, this.y + 4, this.z + 4);
        for (Entity entity : this.level.getEntities((Entity) null, box)) {
            if (Machines.entity(entity)) {
                this.remove();
                ci.cancel();
                return;
            }
        }
    }

    @Redirect(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;getCollisionShape(Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/phys/shapes/VoxelShape;"
            )
    )
    private VoxelShape emptyOnMachine(BlockState state, BlockGetter world, BlockPos pos) {
        if (Machines.block(state)) {
            return Shapes.empty();
        }
        try {
            VoxelShape shape = state.getCollisionShape(world, pos);
            return shape == null ? Shapes.empty() : shape;
        } catch (RuntimeException ignored) {
            return Shapes.empty();
        }
    }

    @Redirect(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientLevel;clip(Lnet/minecraft/world/level/ClipContext;)Lnet/minecraft/world/phys/BlockHitResult;"
            )
    )
    private BlockHitResult missMachines(ClientLevel world, ClipContext context) {
        try {
            BlockHitResult hit = world.clip(context);
            if (hit.getType() != HitResult.Type.MISS && Machines.block(world.getBlockState(hit.getBlockPos()))) {
                return BlockHitResult.miss(hit.getLocation(), Direction.UP, hit.getBlockPos());
            }
            return hit;
        } catch (RuntimeException ignored) {
            return BlockHitResult.miss(context.getFrom(), Direction.UP, BlockPos.containing(context.getFrom()));
        }
    }
}
