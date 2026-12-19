package net.badlion.forge.client.gui;

import net.badlion.forge.client.hud.HudRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public final class BadlionMainMenu extends GuiScreen {
    private static final int PANEL_WIDTH = 420;
    private static final int PANEL_HEIGHT = 270;

    @Override
    public void initGui() {
        buttonList.clear();
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        buttonList.add(new GuiButton(0, left + 18, top + 64, 184, 26, toggleLabel("FPS", HudRenderer.showFps)));
        buttonList.add(new GuiButton(1, left + 218, top + 64, 184, 26, toggleLabel("Coordinates", HudRenderer.showCoordinates)));
        buttonList.add(new GuiButton(2, left + 18, top + 100, 184, 26, toggleLabel("CPS", HudRenderer.showCps)));
        buttonList.add(new GuiButton(3, left + 218, top + 100, 184, 26, toggleLabel("Keystrokes", HudRenderer.showKeystrokes)));
        buttonList.add(new GuiButton(4, left + PANEL_WIDTH - 108, top + PANEL_HEIGHT - 36, 90, 22, "Done"));
    }

    private String toggleLabel(String name, boolean enabled) {
        return name + ": " + (enabled ? "ON" : "OFF");
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;

        drawRect(left - 1, top - 1, left + PANEL_WIDTH + 1, top + PANEL_HEIGHT + 1, 0xFF080A0D);
        drawRect(left, top, left + PANEL_WIDTH, top + PANEL_HEIGHT, 0xF0181B20);
        drawRect(left, top, left + PANEL_WIDTH, top + 38, 0xFF111419);
        drawRect(left, top + 37, left + PANEL_WIDTH, top + 39, 0xFFB89A45);

        fontRendererObj.drawString("BADLION", left + 17, top + 14, 0xFFE8E8E8);
        fontRendererObj.drawString("CLIENT", left + 83, top + 14, 0xFFB89A45);
        fontRendererObj.drawString("HUD MODULES", left + 18, top + 48, 0xFFFFFFFF);
        fontRendererObj.drawString("Toggle the first Forge-native HUD modules below.", left + 18, top + 139, 0xFFB7BBC2);
        fontRendererObj.drawString("More original client systems will be migrated in later passes.", left + 18, top + 155, 0xFF858B95);
        fontRendererObj.drawString("Right Shift", left + 18, top + PANEL_HEIGHT - 24, 0xFFB89A45);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                HudRenderer.showFps = !HudRenderer.showFps;
                HudRenderer.saveConfig();
                button.displayString = toggleLabel("FPS", HudRenderer.showFps);
                break;
            case 1:
                HudRenderer.showCoordinates = !HudRenderer.showCoordinates;
                HudRenderer.saveConfig();
                button.displayString = toggleLabel("Coordinates", HudRenderer.showCoordinates);
                break;
            case 2:
                HudRenderer.showCps = !HudRenderer.showCps;
                HudRenderer.saveConfig();
                button.displayString = toggleLabel("CPS", HudRenderer.showCps);
                break;
            case 3:
                HudRenderer.showKeystrokes = !HudRenderer.showKeystrokes;
                HudRenderer.saveConfig();
                button.displayString = toggleLabel("Keystrokes", HudRenderer.showKeystrokes);
                break;
            case 4:
                mc.displayGuiScreen(null);
                break;
            default:
                break;
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
