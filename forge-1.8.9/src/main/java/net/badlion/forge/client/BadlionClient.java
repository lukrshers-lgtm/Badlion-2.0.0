package net.badlion.forge.client;

import net.badlion.forge.client.gui.BadlionMainMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

public final class BadlionClient {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static KeyBinding openMenu;

    private BadlionClient() {
    }

    public static void initialize() {
        if (openMenu != null) {
            return;
        }
        openMenu = new KeyBinding("key.badlionforge.open_menu", Keyboard.KEY_RSHIFT, "key.categories.badlionforge");
        ClientRegistry.registerKeyBinding(openMenu);
        FMLCommonHandler.instance().bus().register(new TickHandler());
    }

    private static final class TickHandler {
        @SubscribeEvent
        public void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || MC.thePlayer == null || MC.theWorld == null) {
                return;
            }
            if (openMenu != null && openMenu.isPressed() && MC.currentScreen == null) {
                MC.displayGuiScreen(new BadlionMainMenu());
            }
        }
    }
}
