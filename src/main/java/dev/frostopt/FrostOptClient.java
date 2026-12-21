package dev.frostopt;

import dev.frostopt.config.FrostOptConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public final class FrostOptClient implements ClientModInitializer {
    private static Integer previousFpsLimit;
    private static boolean wasInactive;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.options == null) return;

            if (!client.isWindowFocused()) {
                if (!wasInactive) {
                    previousFpsLimit = client.options.getMaxFps().getValue();
                    wasInactive = true;
                }
                client.options.getMaxFps().setValue(FrostOptConfig.INACTIVE_FPS_LIMIT);
            } else if (wasInactive) {
                if (previousFpsLimit != null) {
                    client.options.getMaxFps().setValue(previousFpsLimit);
                }
                previousFpsLimit = null;
                wasInactive = false;
            }
        });
    }
}
