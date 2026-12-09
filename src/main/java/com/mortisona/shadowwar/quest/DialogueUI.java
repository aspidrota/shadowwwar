package com.mortisona.shadowwar.quest;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/** A lightweight, chat-based dialogue presentation that works on both dedicated and integrated servers. */
public final class DialogueUI {
    private DialogueUI() {}

    public static void say(PlayerEntity player, String speaker, String message, Formatting accent) {
        Text panel = Text.literal("╭────────────────────────────────────╮")
                .formatted(Formatting.DARK_GRAY)
                .append(Text.literal("\n  ◈ " + speaker.toUpperCase() + "  /  ВНУТРЕННИЙ КАНАЛ")
                        .formatted(accent, Formatting.BOLD))
                .append(Text.literal("\n  " + message).formatted(Formatting.GRAY))
                .append(Text.literal("\n╰────────────────────────────────────╯")
                        .formatted(Formatting.DARK_GRAY));
        player.sendMessage(panel, false);
    }

    public static void objective(PlayerEntity player, String title, String detail) {
        Text panel = Text.literal("╭────────────── ТЕКУЩАЯ ЗАДАЧА ──────────────╮")
                .formatted(Formatting.GOLD, Formatting.BOLD)
                .append(Text.literal("\n  " + title).formatted(Formatting.YELLOW, Formatting.BOLD))
                .append(Text.literal("\n  " + detail).formatted(Formatting.GRAY))
                .append(Text.literal("\n╰───────────────────────────────────────────╯")
                        .formatted(Formatting.DARK_GRAY));
        player.sendMessage(panel, false);
    }

    public static void notice(PlayerEntity player, String speaker, String message) {
        say(player, speaker, message, Formatting.DARK_AQUA);
    }
}
