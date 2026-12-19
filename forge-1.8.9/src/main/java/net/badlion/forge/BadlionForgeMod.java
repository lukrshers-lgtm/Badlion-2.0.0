package net.badlion.forge;

import net.badlion.forge.client.BadlionClient;
import net.badlion.forge.client.hud.HudRenderer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod(
    modid = BadlionForgeMod.MOD_ID,
    name = BadlionForgeMod.NAME,
    version = BadlionForgeMod.VERSION,
    acceptedMinecraftVersions = "[1.8.9]"
)
public final class BadlionForgeMod {
    public static final String MOD_ID = "badlionforge";
    public static final String NAME = "Badlion Client (Forge)";
    public static final String VERSION = "2.0.0-forge.1";

    @Mod.EventHandler
    @SideOnly(Side.CLIENT)
    public void preInit(FMLPreInitializationEvent event) {
        HudRenderer.loadConfig(event.getSuggestedConfigurationFile());
        event.getModLog().info("Preparing Badlion Forge 1.8.9 adapter.");
    }

    @Mod.EventHandler
    @SideOnly(Side.CLIENT)
    public void init(FMLInitializationEvent event) {
        BadlionClient.initialize();
    }
}
