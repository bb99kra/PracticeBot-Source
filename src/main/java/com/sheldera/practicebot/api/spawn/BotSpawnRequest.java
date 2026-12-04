/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.api.spawn;

import com.sheldera.practicebot.api.spawn.BotSpawnRequest$Builder;
import java.util.UUID;
import org.bukkit.Location;

public final class BotSpawnRequest {
    private final String templateKey;
    private final Location spawnLocation;
    private final UUID targetEntityUuid;

    BotSpawnRequest(BotSpawnRequest$Builder botSpawnRequest$Builder) {
        this.templateKey = BotSpawnRequest.normalizeTemplateKey(botSpawnRequest$Builder.templateKey);
        this.spawnLocation = botSpawnRequest$Builder.spawnLocation.clone();
        this.targetEntityUuid = botSpawnRequest$Builder.targetEntityUuid;
        if (this.templateKey.isBlank()) {
            throw new IllegalArgumentException("Template key cannot be blank.");
        }
        if (this.spawnLocation.getWorld() == null) {
            throw new IllegalArgumentException("Spawn location must have a world.");
        }
        if (!(Double.isFinite(this.spawnLocation.getX()) && Double.isFinite(this.spawnLocation.getY()) && Double.isFinite(this.spawnLocation.getZ()) && Float.isFinite(this.spawnLocation.getYaw()) && Float.isFinite(this.spawnLocation.getPitch()))) {
            throw new IllegalArgumentException("Spawn location must contain only finite coordinates and rotation.");
        }
    }

    public String templateKey() {
        return this.templateKey;
    }

    public Location spawnLocation() {
        return this.spawnLocation.clone();
    }

    public UUID targetEntityUuid() {
        return this.targetEntityUuid;
    }

    public static BotSpawnRequest$Builder builder(String string, Location location) {
        return new BotSpawnRequest$Builder(string, location);
    }

    private static String normalizeTemplateKey(String string) {
        return string == null ? "" : string.trim();
    }
}

