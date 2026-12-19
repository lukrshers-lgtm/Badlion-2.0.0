package net.badlion.client.util;

import net.minecraft.client.Minecraft;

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
        // The original standalone fork exposed Minecraft.timer directly;
        // Forge 1.8.9 makes it private. Reflection keeps this shared source
        // compatible with both runtimes without widening any Minecraft API.
        try {
            java.lang.reflect.Field timerField = Minecraft.class.getDeclaredField("timer");
            timerField.setAccessible(true);
            Object timer = timerField.get(Minecraft.getMinecraft());
            java.lang.reflect.Field partialTicksField = timer.getClass().getDeclaredField("renderPartialTicks");
            partialTicksField.setAccessible(true);
            return partialTicksField.getFloat(timer);
        } catch (Throwable ignored) {
            return partialTicks;
        }
    }
}
