/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitEmitter;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$EntitySound;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$EntitySound;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

interface CraftBukkitFacet$PartialEntitySound
extends Facet$EntitySound<Player, Object> {
    public static final Map<String, Object> MC_SOUND_SOURCE_BY_NAME = new ConcurrentHashMap<String, Object>();

    @Override
    default public Object createForSelf(Player player, Sound sound) {
        return this.createForEntity(sound, (Entity)player);
    }

    @Override
    default public Object createForEmitter(Sound sound, Sound$Emitter sound$Emitter) {
        Entity entity;
        if (sound$Emitter instanceof BukkitEmitter) {
            entity = ((BukkitEmitter)sound$Emitter).entity;
        } else if (sound$Emitter instanceof Entity) {
            entity = (Entity)sound$Emitter;
        } else {
            return null;
        }
        return this.createForEntity(sound, entity);
    }

    default public Object toNativeEntity(Entity entity) {
        if (!CraftBukkitFacet.access$900().isInstance(entity)) {
            return null;
        }
        return CraftBukkitFacet.access$1000().invoke(entity);
    }

    default public Object toVanilla(Sound$Source sound$Source) {
        if (MC_SOUND_SOURCE_BY_NAME.isEmpty()) {
            for (Object obj : CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE.getEnumConstants()) {
                MC_SOUND_SOURCE_BY_NAME.put(CraftBukkitAccess$EntitySound.SOUND_SOURCE_GET_NAME.invoke(obj), obj);
            }
        }
        return MC_SOUND_SOURCE_BY_NAME.get(Sound$Source.NAMES.key(sound$Source));
    }

    public Object createForEntity(Sound var1, Entity var2);
}

