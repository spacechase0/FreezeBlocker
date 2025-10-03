package com.kittycatcasey.freezeblocker.mixin;

import com.kittycatcasey.freezeblocker.BlockingTorchBlock;
import com.kittycatcasey.freezeblocker.Mod;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class SuppressColdEffectsMixin {
    @Inject(method = "shouldSnow", at = @At( value = "HEAD" ), cancellable = true)
    private void shouldSnow$checkForBlockingTorch(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        freezeblocker_checkForBlockingTorch(level, pos, cir);
    }
    @Inject(method = "shouldFreeze(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Z)Z", at = @At( value = "HEAD" ), cancellable = true)
    private void shouldFreeze$checkForBlockingTorch(LevelReader level, BlockPos water, boolean mustBeAtEdge, CallbackInfoReturnable<Boolean> cir) {
        freezeblocker_checkForBlockingTorch(level, water, cir);
    }

    @Unique
    private void freezeblocker_checkForBlockingTorch(LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if ( level instanceof ServerLevel )
        {
            var pois = (( ServerLevel ) level).getPoiManager();
            var possibilities = pois.getInSquare( poi -> poi.is( Mod.TORCH_BLOCK_POI ), pos, 128, PoiManager.Occupancy.ANY );
            if ( possibilities.anyMatch( poi -> {
                int strength = level.getBlockState( poi.getPos() ).getValue(BlockingTorchBlock.STRENGTH);
                int radius = BlockingTorchBlock.getRadiusForStrength( strength );
                if ( Math.abs(poi.getPos().getX() - pos.getX()) <= radius &&
                     Math.abs(poi.getPos().getY() - pos.getY()) <= radius &&
                     Math.abs(poi.getPos().getZ() - pos.getZ()) <= radius ) {
                    return true;
                }
                return false;
            })) {
                cir.setReturnValue( false );
                cir.cancel();
            }
        }
    }
}
