package net.badlion.forge.client;

import net.badlion.client.Wrapper;
import net.badlion.client.events.event.KeyPress;
import net.badlion.client.events.event.MotionUpdate;
import net.badlion.client.events.event.RenderGame;
import net.badlion.client.mods.ModProfile;
import net.badlion.forge.client.gui.BadlionMainMenu;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

/**
 * Bridges Forge lifecycle/input/render events to the original Badlion event bus.
 * The original SlideoutGUI and ModProfile implementations remain the UI and
 * module system; this class only adapts the events normally supplied by the
 * standalone Badlion runtime.
 */
public final class BadlionClient {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static boolean initialized;

    private BadlionClient() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        try {
            Wrapper wrapper = new Wrapper();
            wrapper.init();

            FMLCommonHandler.instance().bus().register(new ClientEventBridge());
            MinecraftForge.EVENT_BUS.register(new ClientEventBridge());
            initialized = true;
            FMLCommonHandler.instance().getFMLLogger().info(
                "Original Badlion 2.0.0 module profile and slideout bridge initialized for Forge 1.8.9."
            );
        } catch (Throwable error) {
            FMLCommonHandler.instance().getFMLLogger().error(
                "Could not initialize the original Badlion client systems in Forge 1.8.9.", error
            );
            throw new RuntimeException("Badlion Forge initialization failed", error);
        }
    }

    private static ModProfile activeProfile() {
        Wrapper wrapper = Wrapper.getInstance();
        if (wrapper == null || wrapper.getModProfileManager() == null) {
            return null;
        }
        return wrapper.getActiveModProfile();
    }

    private static final class ClientEventBridge {
        @SubscribeEvent
        public void onKeyInput(InputEvent.KeyInputEvent event) {
            int key = Keyboard.getEventKey();
            if (key == Keyboard.KEY_NONE || !Keyboard.getEventKeyState()) {
                return;
            }
            ModProfile profile = activeProfile();
            if (profile != null) {
                profile.passEvent(new KeyPress(key, true));
            }
        }

        @SubscribeEvent
        public void onClientTick(TickEvent.PlayerTickEvent event) {
            if (event.phase != TickEvent.Phase.END || event.player == null || event.player.worldObj == null) {
                return;
            }
            ModProfile profile = activeProfile();
            if (profile == null || event.player != MC.thePlayer) {
                return;
            }
            profile.passEvent(new MotionUpdate(
                event.player.posX,
                event.player.getEntityBoundingBox().minY,
                event.player.posY,
                event.player.posZ,
                event.player.rotationYaw,
                event.player.rotationPitch,
                event.player.onGround
            ));
            if (Wrapper.getInstance().getLegacyAnimations() != null) {
                Wrapper.getInstance().getLegacyAnimations().update();
            }
        }

        @SubscribeEvent
        public void onOverlay(RenderGameOverlayEvent.Post event) {
            if (event.type != RenderGameOverlayEvent.ElementType.ALL) {
                return;
            }
            ModProfile profile = activeProfile();
            if (profile != null && MC.ingameGUI != null) {
                profile.passEvent(new RenderGame(MC.ingameGUI));
            }
        }
    }
}
