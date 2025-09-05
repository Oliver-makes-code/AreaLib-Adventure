package de.olivermakesco.arealib_adventure.mixin;

import de.olivermakesco.arealib_adventure.AreaLibAdventure;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class Mixin_Player {
    @Inject(
            method = "blockActionRestricted(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/GameType;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void dontEatInteractionsInProperAreas(Level level, BlockPos blockPos, GameType gameType, CallbackInfoReturnable<Boolean> cir) {
        var areas = AreaLibAdventure.getAreasFor(level);

        for (var area : areas) {
            if (area.has(AreaLibAdventure.ADVENTURE_INTERACTION) && area.contains(level, blockPos.getCenter())) {
                cir.setReturnValue(false);
                return;
            }
        }
    }
}
