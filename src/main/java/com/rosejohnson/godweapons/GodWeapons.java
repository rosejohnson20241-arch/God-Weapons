package com.rosejohnson.godweapons;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(GodWeapons.MOD_ID)
public final class GodWeapons {
    public static final String MOD_ID = "godweapons";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final DeferredHolder<Item, Item> FIRE_STAFF = staff("fire_staff");
    public static final DeferredHolder<Item, Item> GRAVITY_STAFF = staff("gravity_staff");
    public static final DeferredHolder<Item, Item> DESTRUCTION_STAFF = staff("destruction_staff");
    public static final DeferredHolder<Item, Item> ICE_STAFF = staff("ice_staff");
    public static final DeferredHolder<Item, Item> SWORD_STAFF = staff("sword_staff");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GOD_WEAPONS_TAB =
            TABS.register("god_weapons", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.godweapons"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> FIRE_STAFF.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(FIRE_STAFF.get());
                        output.accept(GRAVITY_STAFF.get());
                        output.accept(DESTRUCTION_STAFF.get());
                        output.accept(ICE_STAFF.get());
                        output.accept(SWORD_STAFF.get());
                    }).build());

    public GodWeapons(IEventBus modBus) {
        ITEMS.register(modBus);
        TABS.register(modBus);
    }

    private static DeferredHolder<Item, Item> staff(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().stacksTo(1)));
    }
}
