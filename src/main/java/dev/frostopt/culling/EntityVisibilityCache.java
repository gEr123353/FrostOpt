package dev.frostopt.culling;

import net.minecraft.client.MinecraftClient;
import net.minecraft.block.ShapeContext;
import dev.frostopt.config.FrostOptConfig;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.Map;
import java.util.WeakHashMap;

public final class EntityVisibilityCache {
    private static final Map<Entity, Entry> CACHE = new WeakHashMap<>();

    private EntityVisibilityCache() {}

    /**
     * Conservative block-occlusion test. The result is cached for a few ticks
     * so raycasts are not repeated for every frame.
     */
    public static boolean isVisible(Entity entity) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.cameraEntity == null) return true;
        if (entity == client.cameraEntity || entity.hasVehicle() || entity.isGlowing()) return true;

        Vec3d camera = client.gameRenderer.getCamera().getPos();
        double distanceSq = entity.getPos().squaredDistanceTo(camera);
        double minDistance = FrostOptConfig.CULLING_DISTANCE;
        if (distanceSq < minDistance * minDistance) return true;

        long now = client.world.getTime();
        Entry cached = CACHE.get(entity);
        // Distant entities change screen-space visibility less often. Refresh them
        // less frequently to avoid spending CPU on repeated block raycasts.
        long refreshTicks = distanceSq > 24.0 * 24.0 ? 12L : 6L;
        if (cached != null && now - cached.checkedAt < refreshTicks) {
            return cached.visible;
        }

        boolean visible = hasLineOfSight(entity, camera);
        CACHE.put(entity, new Entry(now, visible));
        return visible;
    }

    private static boolean hasLineOfSight(Entity entity, Vec3d camera) {
        var box = entity.getBoundingBox();
        double x = (box.minX + box.maxX) * 0.5;
        double z = (box.minZ + box.maxZ) * 0.5;
        double y = (box.minY + box.maxY) * 0.5;
        double insetX = Math.min(0.15, (box.maxX - box.minX) * 0.2);

        // Stop at the first clear sample; avoid allocating a sample matrix per entity.
        var shape = ShapeContext.of(entity);
        if (isClear(entity, camera, new Vec3d(x, y, z), shape)) return true;
        if (isClear(entity, camera, new Vec3d(x, box.maxY - 0.05, z), shape)) return true;
        if (isClear(entity, camera, new Vec3d(x, box.minY + 0.05, z), shape)) return true;
        if (isClear(entity, camera, new Vec3d(box.minX + insetX, y, z), shape)) return true;
        return isClear(entity, camera, new Vec3d(box.maxX - insetX, y, z), shape);
    }

    private static boolean isClear(Entity entity, Vec3d camera, Vec3d target, ShapeContext shape) {
        return entity.getWorld().raycast(new RaycastContext(
                camera, target, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE, shape
        )).getType() == HitResult.Type.MISS;
    }

    private record Entry(long checkedAt, boolean visible) {}
}
