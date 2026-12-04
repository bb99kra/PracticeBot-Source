/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.bukkit.entity.Entity;

final class BukkitEmitter
implements Sound$Emitter {
    final Entity entity;

    BukkitEmitter(Entity entity) {
        this.entity = entity;
    }
}

