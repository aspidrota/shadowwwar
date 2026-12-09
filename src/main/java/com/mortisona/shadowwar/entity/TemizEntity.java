package com.mortisona.shadowwar.entity;

import com.mortisona.shadowwar.quest.ShadowWarQuests;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public final class TemizEntity extends PathAwareEntity {
    public TemizEntity(EntityType<? extends PathAwareEntity> type, World world) {
        super(type, world);
        this.setPersistent();
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new LookAtEntityGoal<>(this, PlayerEntity.class, 10.0F));
        this.goalSelector.add(2, new LookAroundGoal(this));
    }

    @Override
    protected ActionResult interactMob(PlayerEntity player, Hand hand) {
        if (hand != Hand.MAIN_HAND) return ActionResult.PASS;
        if (!this.getWorld().isClient) {
            ShadowWarQuests.talkToTemiz(player);
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
