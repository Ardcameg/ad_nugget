package com.ardcameg.ad_nugget;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, AncientDebriNugget.MOD_ID);

    public static final Supplier<CreativeModeTab> AD_NUGGET_TAB = CREATIVE_MODE_TAB.register("ad_nugget_item_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ANCIENT_DEBRI_NUGGET.get()))
                    .title(Component.translatable("creativetab.ad_nugget.ad_nugget_item"))
                    .displayItems(((parameters, output) -> {

                        output.accept(ModItems.ANCIENT_DEBRI_NUGGET.get());

                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}