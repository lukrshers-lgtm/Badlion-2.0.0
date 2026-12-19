package net.badlion.forge.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

import java.io.IOException;

public final class BadlionMainMenu extends GuiScreen {
    private static final int PANEL_WIDTH = 420;
    private static final int PANEL_HEIGHT = 270;

    @Override
    public void initGui() {
        buttonList.clear();
        int left = (width - PANEL_WIDTH) / 2;
        int top = (height - PANEL_HEIGHT) / 2;
        buttonList.add(new GuiButton(0, left + 16, top + 54, 124, 22, "Mods"));
        buttonList.add(new GuiButton(1, left + 148, top + 54, 124, 22, "HUD"));
        buttonList.add(new GuiButton(2, left + 280, top + 54, 124, 22, "Settings"));
        buttonList.add(new GuiButton(3, left + PANEL_WIDTH - 106, top + PANEL_HEIGHT - 34, 90, 20, "Done"));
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
        fontRendererObj.drawString("Forge 1.8.9 adaptation", left + 17, top + 91, 0xFFB7BBC2);
        fontRendererObj.drawString("Client systems are being migrated into Forge-compatible modules.", left + 17, top + 108, 0xFF858B95);
        fontRendererObj.drawString("Right Shift", left + 17, top + PANEL_HEIGHT - 24, 0xFFB89A45);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 3) {
            mc.displayGuiScreen(null);
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
