package com.mortisona.shadowwar.block;

import com.mortisona.shadowwar.quest.ShadowWarQuests;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class QuestBlock extends Block {
    public enum Function { ARCHIVE, SIGNAL, SUPPLY, TRAINING, BRIEFING }

    private final Function function;

    public QuestBlock(Settings settings, Function function) {
        super(settings);
        this.function = function;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) return ActionResult.SUCCESS;
        switch (function) {
            case ARCHIVE -> ShadowWarQuests.useArchive(player);
            case SIGNAL -> ShadowWarQuests.useSignalConsole(player);
            case SUPPLY -> ShadowWarQuests.useSupplyCache(player);
            case TRAINING -> ShadowWarQuests.useTrainingPost(player);
            case BRIEFING -> ShadowWarQuests.showOperationsBriefing(player);
        }
        return ActionResult.SUCCESS;
    }
}
