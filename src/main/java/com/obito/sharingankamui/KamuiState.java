package com.obito.sharingankamui;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SharinganKamuiMod implements ModInitializer {
    public static final String MOD_ID = "sharingankamui";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final Map<UUID, KamuiState> PLAYER_STATES = new HashMap<>();

    public static KamuiState getState(UUID playerId) {
        return PLAYER_STATES.computeIfAbsent(playerId, id -> new KamuiState());
    }

    @Override
    public void onInitialize() {
        LOGGER.info("Sharingankamui initialized for Fabric 1.21.11");
    }
}
