package com.mortisona.shadowwar.world;

import com.mortisona.shadowwar.quest.ShadowWarQuests;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import static net.minecraft.server.command.CommandManager.literal;

public final class ShadowWarCommands {
    private ShadowWarCommands() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(literal("shadowwar")
                        .then(literal("start").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            ServerWorld world = context.getSource().getWorld();
                            if (!world.getRegistryKey().equals(World.OVERWORLD)) {
                                player.sendMessage(Text.literal("Штаб можно развернуть только в Верхнем мире.").formatted(Formatting.RED), false);
                                return 0;
                            }
                            BlockPos anchor = HeadquartersBuilder.build(world, player.getBlockPos());
                            if (anchor == null) {
                                player.sendMessage(Text.literal("Не нашлось ровного участка суши поблизости. Перейди на открытую площадку и повтори команду.").formatted(Formatting.RED), false);
                                return 0;
                            }
                            SpawnSupport.spawnTemiz(world, anchor);
                            player.sendMessage(Text.literal("Белый Трон развернут. Найди Темиза в главном корпусе.").formatted(Formatting.GOLD), false);
                            return 1;
                        }))
                        .then(literal("build").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            ServerWorld world = context.getSource().getWorld();
                            if (!world.getRegistryKey().equals(World.OVERWORLD)) return 0;
                            BlockPos anchor = HeadquartersBuilder.build(world, player.getBlockPos());
                            if (anchor == null) return 0;
                            SpawnSupport.spawnTemiz(world, anchor);
                            player.sendMessage(Text.literal("Постройки Белого Трона созданы. Темиз уже внутри.").formatted(Formatting.GOLD), false);
                            return 1;
                        }))
                        .then(literal("reset").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            ShadowWarQuests.reset(player);
                            return 1;
                        }))
                        .then(literal("status").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            ShadowWarQuests.showStatus(player);
                            return 1;
                        }))
                        .then(literal("spawn_temiz").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            SpawnSupport.spawnTemiz(context.getSource().getWorld(), player.getBlockPos());
                            player.sendMessage(Text.literal("Темиз размещён рядом с тобой.").formatted(Formatting.GOLD), false);
                            return 1;
                        }))
                        .then(literal("help").executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayer();
                            player.sendMessage(Text.literal("/shadowwar start — построить Белый Трон и начать пролог"), false);
                            player.sendMessage(Text.literal("/shadowwar status — показать текущую задачу"), false);
                            player.sendMessage(Text.literal("/shadowwar reset — сбросить пролог и квестовые предметы"), false);
                            player.sendMessage(Text.literal("/shadowwar spawn_temiz — разместить Темиза рядом"), false);
                            return 1;
                        }))
                )
        );
    }
}
