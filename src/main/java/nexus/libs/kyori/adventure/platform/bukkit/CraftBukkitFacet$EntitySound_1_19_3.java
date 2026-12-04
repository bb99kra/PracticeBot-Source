/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$EntitySound_1_19_3;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PartialEntitySound;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$EntitySound_1_19_3
extends CraftBukkitFacet$PacketFacet<Player>
implements CraftBukkitFacet$PartialEntitySound {
    CraftBukkitFacet$EntitySound_1_19_3() {
    }

    @Override
    public boolean isSupported() {
        return CraftBukkitAccess$EntitySound_1_19_3.isSupported() && super.isSupported();
    }

    @Override
    public Object createForEntity(Sound sound, Entity entity) {
        try {
            Object object = CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke(sound.name().namespace(), sound.name().value());
            Optional optional = CraftBukkitAccess$EntitySound_1_19_3.REGISTRY_GET_OPTIONAL.invoke(CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_REGISTRY, object);
            Object object2 = optional.isPresent() ? optional.get() : CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_CREATE_VARIABLE_RANGE.invoke(object);
            Object object3 = CraftBukkitAccess$EntitySound_1_19_3.REGISTRY_WRAP_AS_HOLDER.invoke(CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_REGISTRY, object2);
            long l2 = sound.seed().orElseGet(() -> ThreadLocalRandom.current().nextLong());
            return CraftBukkitAccess$EntitySound_1_19_3.NEW_CLIENTBOUND_ENTITY_SOUND.invoke(object3, this.toVanilla(sound.source()), this.toNativeEntity(entity), sound.volume(), sound.pitch(), l2);
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send sound tracking an entity", new Object[0]);
            return null;
        }
    }

    @Override
    public void playSound(@NotNull Player player, Object object) {
        this.sendPacket(player, object);
    }
}

