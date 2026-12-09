package com.mortisona.shadowwar.world;

import com.mortisona.shadowwar.entity.ShadowWarEntities;
import com.mortisona.shadowwar.entity.TemizEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class SpawnSupport {
    private SpawnSupport() {}

    public static TemizEntity spawnTemiz(ServerWorld world, BlockPos anchor) {
        Box search = new Box(anchor.add(-12, -4, -26), anchor.add(12, 14, -2));
        for (TemizEntity existing : world.getEntitiesByClass(TemizEntity.class, search, entity -> true)) {
            return existing;
        }

        BlockPos spawnPos = anchor.add(0, 0, -8);
        TemizEntity temiz = ShadowWarEntities.TEMIZ.spawn(world, spawnPos, SpawnReason.COMMAND);
        if (temiz == null) return null;

        temiz.refreshPositionAndAngles(spawnPos.getX() + 0.5, spawnPos.getY(), spawnPos.getZ() + 0.5, 0.0F, 0.0F);
        temiz.setCustomName(Text.literal("Темиз Харриер"));
        temiz.setCustomNameVisible(true);
        temiz.setPersistent();
        return temiz;
    }
}
