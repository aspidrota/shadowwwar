package com.mortisona.shadowwar;

import com.mortisona.shadowwar.block.ShadowWarBlocks;
import com.mortisona.shadowwar.entity.ShadowWarEntities;
import com.mortisona.shadowwar.item.ShadowWarItems;
import com.mortisona.shadowwar.quest.ShadowWarQuests;
import com.mortisona.shadowwar.world.ShadowWarCommands;
import net.fabricmc.api.ModInitializer;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ShadowWarMod implements ModInitializer {
    public static final String MOD_ID = "shadowwar";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ShadowWarItems.register();
        ShadowWarBlocks.register();
        ShadowWarEntities.register();
        ShadowWarQuests.registerCallbacks();
        ShadowWarCommands.register();
        LOGGER.info("Shadow War: White Throne systems loaded.");
    }
}
