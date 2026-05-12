package com.example.hellfurnace;

import com.example.hellfurnace.screen.HellFurnaceScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class HellFurnaceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HandledScreens.register(HellFurnaceMod.HELL_FURNACE_SCREEN_HANDLER, HellFurnaceScreen::new);
    }
}
