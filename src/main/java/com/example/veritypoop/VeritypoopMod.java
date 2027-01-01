package com.example.veritypoop;

import net.fabricmc.api.ModInitializer;

public class VeritypoopMod implements ModInitializer {
    public static final String MOD_ID = "veritypoop";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
