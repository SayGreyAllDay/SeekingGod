package com.atlasqueue;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AtlasQueueClient implements ClientModInitializer {
    private static AtlasQueueClient instance;
    private final AtlasQueueConfig config = new AtlasQueueConfig();
    private final FailureCache failureCache = new FailureCache();
    private final BaritoneBridge baritoneBridge = new BaritoneBridge();
    private final SeedQueueRunner runner = new SeedQueueRunner();

    public static AtlasQueueClient getInstance() {
        return instance;
    }

    @Override
    public void onInitializeClient() {
        instance = this;
        System.out.println("=================================================");
        System.out.printf("  %s v%s Initialized%n", AtlasQueueConfig.MOD_NAME, AtlasQueueConfig.VERSION);
        System.out.printf("  Target Item: %s%n", config.targetItemId);
        System.out.printf("  Travel Mode: %s (Elytra: %b)%n", config.travelMode, config.elytraFlyEnabled);
        System.out.printf("  Config Keybind: %s + %s%n", config.openConfigModifier, config.openConfigKey);
        System.out.println("=================================================");
    }

    public AtlasQueueConfig getConfig() {
        return config;
    }

    public FailureCache getFailureCache() {
        return failureCache;
    }

    public BaritoneBridge getBaritoneBridge() {
        return baritoneBridge;
    }

    public SeedQueueRunner getRunner() {
        return runner;
    }

    public static void main(String[] args) {
        System.out.printf("%s v%s (Minecraft 1.21.11 Fabric Client Mod)%n",
                AtlasQueueConfig.MOD_NAME, AtlasQueueConfig.VERSION);
        AtlasQueueClient client = new AtlasQueueClient();
        client.onInitializeClient();
    }
}
