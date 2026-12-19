package net.badlion.forge.client;

import net.badlion.client.Wrapper;
import net.badlion.client.events.event.KeyPress;
import net.badlion.client.events.event.MotionUpdate;
import net.badlion.client.events.event.RenderGame;
import net.badlion.client.mods.ModProfile;
import net.badlion.client.util.ForgeRenderState;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.input.Keyboard;

/**
 * Adapts Forge 1.8.9 lifecycle, input and render events to Badlion's original
 * event bus. The original SlideoutGUI, SlidePage and ModProfile classes remain
 * responsible for the UI and modules.
 */
public final class BadlionClient {
    private static final Minecraft MC = Minecraft.getMinecraft();
    private static boolean initialized;
    private static boolean pagesInitialized;

    private BadlionClient() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }

        try {
            Wrapper wrapper = new Wrapper();
            wrapper.initForge();

            ClientEventBridge bridge = new ClientEventBridge();
            FMLCommonHandler.instance().bus().register(bridge);
            MinecraftForge.EVENT_BUS.register(bridge);
            initialized = true;
            LogManager.getLogger().info(
                "Original Badlion 2.0.0 module profile and slideout bridge initialized for Forge 1.8.9."
            );
        } catch (Throwable error) {
            LogManager.getLogger().error(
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

    private static void ensurePages(ModProfile profile) {
        if (MC.theWorld == null || MC.thePlayer == null) {
            pagesInitialized = false;
            return;
        }
        if (!pagesInitialized && profile != null) {
            profile.getSlideoutAccess().getSlideoutInstance().initPages();
            pagesInitialized = true;
        }
    }

    private static final class ClientEventBridge {
        @SubscribeEvent
        public void onKeyInput(InputEvent.KeyInputEvent event) {
            int key = Keyboard.getEventKey();
            if (key == Keyboard.KEY_NONE || !Keyboard.getEventKeyState()) {
                return;
            }
            ModProfile profile = activeProfile();
            ensurePages(profile);
            if (profile != null) {
                profile.passEvent(new KeyPress(key, true));
            }
        }

        @SubscribeEvent
        public void onClientTick(TickEvent.PlayerTickEvent event) {
            if (event.phase != TickEvent.Phase.END || event.player == null || event.player.worldObj == null
                    || event.player != MC.thePlayer) {
                return;
            }
            ModProfile profile = activeProfile();
            if (profile == null) {
                return;
            }
            ensurePages(profile);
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
            ensurePages(profile);
            if (profile != null && MC.ingameGUI != null) {
                ForgeRenderState.setPartialTicks(event.partialTicks);
                profile.passEvent(new RenderGame(MC.ingameGUI));
            }
        }
    }
}
