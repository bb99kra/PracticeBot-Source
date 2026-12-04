/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.api.spawn;

import com.sheldera.practicebot.api.spawn.BotSpawnRequest;
import java.util.Objects;
import java.util.UUID;
import org.bukkit.Location;

public final class BotSpawnRequest$Builder {
    final String templateKey;
    final Location spawnLocation;
    UUID targetEntityUuid;

    BotSpawnRequest$Builder(String string, Location location) {
        this.templateKey = Objects.requireNonNull(string, "templateKey");
        this.spawnLocation = Objects.requireNonNull(location, "spawnLocation");
    }

    public BotSpawnRequest$Builder targetEntityUuid(UUID uUID) {
        this.targetEntityUuid = uUID;
        return this;
    }

    public BotSpawnRequest build() {
        return new BotSpawnRequest(this);
    }
}

