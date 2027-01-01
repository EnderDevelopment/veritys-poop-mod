package com.example.veritypoop;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item POOP = register("poop", new PoopItem(new Item.Properties()));
    public static final Item GOLDEN_POOP = register("golden_poop", new PoopItem(new Item.Properties().stacksTo(16)));

    private ModItems() {
    }

    private static Item register(String name, Item item) {
        ResourceKey<Item> key =
                ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(VeritypoopMod.MOD_ID, name));
        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(entries -> {
            entries.accept(POOP);
            entries.accept(GOLDEN_POOP);
        });
    }
}
