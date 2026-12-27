package com.atlasqueue;

public class AtlasQueueConfig {
    public static final String MOD_ID = "atlas_queue";
    public static final String MOD_NAME = "Notch Hunter / Atlas Queue";
    public static final String VERSION = "1.0.0+1.21.11";

    public String minecraftVersion = "1.21.11";
    public String worldSeed = "7540332306713543803";
    public String modLoader = "fabric";
    public String targetItemId = "minecraft:enchanted_golden_apple";
    public String travelMode = "walking"; // walking, elytra, highway
    public boolean elytraFlyEnabled = false;

    public String openConfigKey = "key.keyboard.l";
    public String openConfigModifier = "key.keyboard.right.control";

    public boolean autoCollectAndAdvance = true;
    public boolean stashIntoEmptyShulker = true;
    public int shulkerSlotCapacity = 27;
    public boolean depositFullShulkerInEnderChest = true;

    public double minTpsThreshold = 14.0;
    public boolean autoRequeueOnDisconnect = true;
    public int reconnectBackoffSec = 15;

    public String blacklistPath = "config/atlas_queue/blacklist.json";
    public String queuePath = "config/atlas_queue/seed-queue.json";
    public String baritoneRoutePath = "config/atlas_queue/baritone-route.txt";
}
