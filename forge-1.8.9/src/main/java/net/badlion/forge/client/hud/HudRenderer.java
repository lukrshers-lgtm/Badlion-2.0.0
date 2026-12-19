package net.badlion.forge.client.hud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.BlockPos;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.Configuration;
import org.lwjgl.input.Mouse;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.io.File;

/**
 * Forge-native HUD implementation. Deliberately avoids Badlion's standalone
 * event bus and transformer so it can run as an ordinary Forge 1.8.9 mod.
 */
public final class HudRenderer {
    public static boolean showFps = true;
    public static boolean showCoordinates = true;
    public static boolean showCps = true;
    public static boolean showKeystrokes = true;

    private static final Minecraft MC = Minecraft.getMinecraft();
    private static Configuration config;

    public static void loadConfig(File file) {
        config = new Configuration(file);
        config.load();
        showFps = config.getBoolean("fps", "hud", true, "Show the FPS counter.");
        showCoordinates = config.getBoolean("coordinates", "hud", true, "Show player coordinates.");
        showCps = config.getBoolean("cps", "hud", true, "Show left and right clicks per second.");
        showKeystrokes = config.getBoolean("keystrokes", "hud", true, "Show keyboard and mouse key presses.");
        if (config.hasChanged()) {
            config.save();
        }
    }

    public static void saveConfig() {
        if (config == null) {
            return;
        }
        config.get("hud", "fps", true).set(showFps);
        config.get("hud", "coordinates", true).set(showCoordinates);
        config.get("hud", "cps", true).set(showCps);
        config.get("hud", "keystrokes", true).set(showKeystrokes);
        config.save();
    }
    private final Deque<Long> leftClicks = new ArrayDeque<Long>();
    private final Deque<Long> rightClicks = new ArrayDeque<Long>();

    @SubscribeEvent
    public void onMouse(MouseEvent event) {
        if (event.button < 0 || !event.buttonstate) {
            return;
        }
        long now = System.currentTimeMillis();
        if (event.button == 0) {
            leftClicks.addLast(now);
        } else if (event.button == 1) {
            rightClicks.addLast(now);
        }
        pruneClicks(now);
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL || MC.thePlayer == null || MC.theWorld == null) {
            return;
        }

        ScaledResolution resolution = event.resolution;
        int x = 6;
        int y = 6;
        if (showFps) {
            y = drawLine("FPS: " + Minecraft.getDebugFPS(), x, y);
        }
        if (showCoordinates) {
            y = drawLine(getCoordinatesText(), x, y);
        }
        if (showCps) {
            pruneClicks(System.currentTimeMillis());
            y = drawLine("CPS: " + leftClicks.size() + " | " + rightClicks.size(), x, y);
        }
        if (showKeystrokes) {
            drawKeystrokes(6, resolution.getScaledHeight() - 58);
        }
    }

    private String getCoordinatesText() {
        int x = (int) Math.floor(MC.thePlayer.posX);
        int y = (int) Math.floor(MC.thePlayer.posY);
        int z = (int) Math.floor(MC.thePlayer.posZ);
        String facing = MC.thePlayer.getHorizontalFacing().getName();
        return "XYZ: " + x + " / " + y + " / " + z + "  " + facing;
    }

    private int drawLine(String text, int x, int y) {
        int width = MC.fontRendererObj.getStringWidth(text) + 6;
        Gui.drawRect(x - 2, y - 2, x + width, y + 10, 0x90000000);
        MC.fontRendererObj.drawStringWithShadow(text, x, y, 0xFFFFFFFF);
        return y + 13;
    }

    private void drawKeystrokes(int x, int y) {
        drawKey(x + 17, y, "W", MC.gameSettings.keyBindForward.isKeyDown());
        drawKey(x, y + 17, "A", MC.gameSettings.keyBindLeft.isKeyDown());
        drawKey(x + 17, y + 17, "S", MC.gameSettings.keyBindBack.isKeyDown());
        drawKey(x + 34, y + 17, "D", MC.gameSettings.keyBindRight.isKeyDown());
        drawKey(x, y + 34, "SPACE", MC.gameSettings.keyBindJump.isKeyDown());
        drawKey(x + 76, y + 17, "LMB", Mouse.isButtonDown(0));
        drawKey(x + 111, y + 17, "RMB", Mouse.isButtonDown(1));
    }

    private void drawKey(int x, int y, String label, boolean pressed) {
        int width = "SPACE".equals(label) ? 70 : ("LMB".equals(label) || "RMB".equals(label) ? 32 : 15);
        int background = pressed ? 0xB070B7D5 : 0x90000000;
        Gui.drawRect(x, y, x + width, y + 15, background);
        int textWidth = MC.fontRendererObj.getStringWidth(label);
        MC.fontRendererObj.drawStringWithShadow(label, x + (width - textWidth) / 2, y + 4, 0xFFFFFFFF);
    }

    private void pruneClicks(long now) {
        prune(leftClicks, now);
        prune(rightClicks, now);
    }

    private void prune(Deque<Long> clicks, long now) {
        while (!clicks.isEmpty() && now - clicks.peekFirst() >= 1000L) {
            clicks.removeFirst();
        }
    }
}
