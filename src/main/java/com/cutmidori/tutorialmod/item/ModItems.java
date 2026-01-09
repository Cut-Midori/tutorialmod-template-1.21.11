package com.cutmidori.tutorialmod.item;

import com.cutmidori.tutorialmod.TutorialMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final RegistryKey<Item> O_LIGHT_KEY =
            RegistryKey.of(Registries.ITEM.getKey(),
                    Identifier.of(TutorialMod.MOD_ID, "o_light"));

    public static final Item O_LIGHT = Registry.register(
            Registries.ITEM,
            O_LIGHT_KEY,
            new Item(new Item.Settings().registryKey(O_LIGHT_KEY))
    );

    public static void registerModItems() {
        TutorialMod.LOGGER.info("Registering Mod Items");
    }
}
