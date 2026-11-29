package com.cosyoncreate.mod.mixin;

import com.cosyoncreate.mod.Machines;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "pigcart.cosycritters.CosyCritters")
public class CritterSpawnMixin {
    @Inject(method = "trySpawnMoth", at = @At("HEAD"), cancellable = true)
    private static void noMothOnMachine(ClientLevel level, BlockPos pos, CallbackInfo ci) {
        if (pos != null && Machines.block(level.getBlockState(pos))) {
            ci.cancel();
        }
    }

    @Inject(method = "trySpawnSpider", at = @At("HEAD"), cancellable = true)
    private static void noSpiderOnMachine(Level level, BlockPos pos, CallbackInfo ci) {
        if (pos != null && Machines.block(level.getBlockState(pos))) {
            ci.cancel();
        }
    }
}
