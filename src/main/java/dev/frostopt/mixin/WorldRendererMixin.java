package dev.frostopt.mixin;

import dev.frostopt.config.FrostOptConfig;
import dev.frostopt.culling.EntityVisibilityCache;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    @Inject(
            method = "renderEntity",
            at = @At("HEAD"),
            cancellable = true
    )
    private void frostopt$cullOccludedEntities(
            Entity entity,
            double cameraX,
            double cameraY,
            double cameraZ,
            float tickDelta,
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            CallbackInfo ci
    ) {
        if (FrostOptConfig.ENTITY_CULLING && !EntityVisibilityCache.isVisible(entity)) {
            ci.cancel();
        }
    }
}
