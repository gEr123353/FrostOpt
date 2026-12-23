package dev.frostopt.config;

/** Fixed runtime defaults; FrostOpt intentionally has no user configuration. */
public final class FrostOptConfig {
    public static final boolean ENTITY_CULLING = true;
    public static final int CULLING_DISTANCE = 8;
    public static final int INACTIVE_FPS_LIMIT = 15;

    private FrostOptConfig() {}
}
