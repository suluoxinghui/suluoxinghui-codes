package com.annihilation.client;

import com.annihilation.Block.Screen.Crusher_mk1Screen;
import com.annihilation.Block.Screen.Furnace_generatorScreen;
import com.annihilation.registry.ModScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class AnnihilationClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        HandledScreens.register(ModScreenHandlers.CRUSHER_MK_1_SCREEN_HANDLER, Crusher_mk1Screen::new);
        HandledScreens.register(ModScreenHandlers.FURNACE_GENERATOR_SCREEN_HANDLER, Furnace_generatorScreen::new);
    }
}
