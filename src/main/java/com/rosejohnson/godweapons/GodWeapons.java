package com.rosejohnson.godweapons;

import com.rosejohnson.godweapons.gameplay.AbilityCatalog;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.List;

@Mod(GodWeapons.MOD_ID)
public final class GodWeapons {
    public static final String MOD_ID = "godweapons";

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(net.minecraft.core.registries.Registries.CREATIVE_MODE_TAB, MOD_ID);

    public static final List<DeferredHolder<Item, Item>> STAFFS = registerStaffs();

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GOD_WEAPONS_TAB =
            TABS.register("god_weapons", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.godweapons"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> STAFFS.get(0).get().getDefaultInstance())
                    .displayItems((parameters, output) -> STAFFS.forEach(staff -> output.accept(staff.get())))
                    .build());

    public GodWeapons(IEventBus modBus) {
        ITEMS.register(modBus);
        TABS.register(modBus);
    }

    private static List<DeferredHolder<Item, Item>> registerStaffs() {
        List<DeferredHolder<Item, Item>> result = new ArrayList<>();
        for (AbilityCatalog.Ability ability : AbilityCatalog.ALL) {
            ResourceKey<Item> itemKey = ResourceKey.create(
                    Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, ability.itemId()));
            result.add(ITEMS.register(ability.itemId(),
                    () -> new Item(new Item.Properties().setId(itemKey).stacksTo(1))));
        }
        return List.copyOf(result);
    }

    public static int staffId(Item item) {
        for (int i = 0; i < STAFFS.size(); i++) {
            if (STAFFS.get(i).get() == item) return i;
        }
        return -1;
    }
}
