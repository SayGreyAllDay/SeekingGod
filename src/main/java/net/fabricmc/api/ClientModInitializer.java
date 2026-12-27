package net.fabricmc.api;

@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface ClientModInitializer {
    void onInitializeClient();
}
