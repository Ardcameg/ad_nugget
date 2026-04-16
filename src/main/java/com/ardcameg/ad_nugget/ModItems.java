package com.ardcameg.ad_nugget;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AncientDebriNugget.MOD_ID);

    public static final DeferredItem<Item> ANCIENT_DEBRI_NUGGET = ITEMS.register("ancient_debris_nugget" ,
            () -> new Item(new Item.Properties()
                    .stacksTo(64)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
