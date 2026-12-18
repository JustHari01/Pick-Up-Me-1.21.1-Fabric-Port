package ru.nern.pickupme.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public abstract class PassengerPositionMixin {
    @Redirect(method = "updatePassengerPosition(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/Entity$PositionUpdater;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity$PositionUpdater;accept(Lnet/minecraft/entity/Entity;DDD)V"))
    private void pickupme$positionPassenger(Entity.PositionUpdater updater, Entity passenger, double x, double y, double z) {
        // Minecraft 1.20.1 returned -0.35 for the player height offset.
        if (passenger instanceof PlayerEntity && passenger.getWorld().isClient
                && passenger.getVehicle() == MinecraftClient.getInstance().player
                && MinecraftClient.getInstance().options.getPerspective().isFirstPerson()) {
            y += 0.35;
        }
        updater.accept(passenger, x, y, z);
    }
}
