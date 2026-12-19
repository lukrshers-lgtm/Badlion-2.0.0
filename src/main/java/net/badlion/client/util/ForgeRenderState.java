package net.badlion.client.util;

/**
 * Render interpolation state supplied by Forge's overlay event.
 * The standalone Badlion runtime normally reads this from Minecraft's
 * internal Timer; that field is private in Forge 1.8.9.
 */
public final class ForgeRenderState {
    private static volatile float partialTicks;

    private ForgeRenderState() {
    }

    public static void setPartialTicks(float value) {
        partialTicks = value;
    }

    public static float getPartialTicks() {
        return partialTicks;
    }
}
