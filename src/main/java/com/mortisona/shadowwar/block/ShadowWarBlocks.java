package com.mortisona.shadowwar.block;

import com.mortisona.shadowwar.ShadowWarMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ShadowWarBlocks {
    public static final Block ARCHIVE_TERMINAL = register("archive_terminal",
            new QuestBlock(Block.Settings.copy(Blocks.LECTERN), QuestBlock.Function.ARCHIVE));
    public static final Block SIGNAL_CONSOLE = register("signal_console",
            new QuestBlock(Block.Settings.copy(Blocks.REDSTONE_LAMP), QuestBlock.Function.SIGNAL));
    public static final Block SUPPLY_CACHE = register("supply_cache",
            new QuestBlock(Block.Settings.copy(Blocks.BARREL), QuestBlock.Function.SUPPLY));
    public static final Block TRAINING_POST = register("training_post",
            new QuestBlock(Block.Settings.copy(Blocks.LECTERN), QuestBlock.Function.TRAINING));
    public static final Block OPERATIONS_BOARD = register("operations_board",
            new QuestBlock(Block.Settings.copy(Blocks.LECTERN), QuestBlock.Function.BRIEFING));

    private ShadowWarBlocks() {}

    private static Block register(String name, Block block) {
        Registry.register(Registries.BLOCK, ShadowWarMod.id(name), block);
        Registry.register(Registries.ITEM, ShadowWarMod.id(name), new BlockItem(block, new Item.Settings()));
        return block;
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.add(Registries.ITEM.get(ShadowWarMod.id("archive_terminal")));
            entries.add(Registries.ITEM.get(ShadowWarMod.id("signal_console")));
            entries.add(Registries.ITEM.get(ShadowWarMod.id("supply_cache")));
            entries.add(Registries.ITEM.get(ShadowWarMod.id("training_post")));
            entries.add(Registries.ITEM.get(ShadowWarMod.id("operations_board")));
        });
    }
}
