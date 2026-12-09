package com.mortisona.shadowwar.item;

import com.mortisona.shadowwar.ShadowWarMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ShadowWarItems {
    public static final Item RECRUIT_BADGE = register("recruit_badge");
    public static final Item PERSONNEL_DOSSIER = register("personnel_dossier");
    public static final Item SIGNAL_KEY = register("signal_key");
    public static final Item SIGNAL_REPORT = register("signal_report");
    public static final Item SUPPLY_ORDER = register("supply_order");
    public static final Item FIELD_KIT = register("field_kit");
    public static final Item TRAINING_REPORT = register("training_report");
    public static final Item COMMENDATION = register("commendation");

    private ShadowWarItems() {}

    private static Item register(String name) {
        return Registry.register(Registries.ITEM, ShadowWarMod.id(name), new Item(new Item.Settings()));
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(RECRUIT_BADGE);
            entries.add(PERSONNEL_DOSSIER);
            entries.add(SIGNAL_KEY);
            entries.add(SIGNAL_REPORT);
            entries.add(SUPPLY_ORDER);
            entries.add(FIELD_KIT);
            entries.add(TRAINING_REPORT);
            entries.add(COMMENDATION);
        });
    }
}
