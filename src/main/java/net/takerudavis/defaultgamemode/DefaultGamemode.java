package net.takerudavis.defaultgamemode;

import net.takerudavis.defaultgamemode.config.Config;
import net.takerudavis.defaultgamemode.config.ConfigScreen;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = "default_gamemode", dist = Dist.CLIENT)
public class DefaultGamemode {
    public static final String MOD_NAME = "Default Gamemode";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public DefaultGamemode(IEventBus modEventBus, ModContainer modContainer) {
        Config.load();

        if (ModList.get().isLoaded("cloth_config")) {
            modContainer.registerExtensionPoint(
                    IConfigScreenFactory.class,
                    (container, modListScreen) -> ConfigScreen.create(modListScreen)
            );
        }
    }
}
