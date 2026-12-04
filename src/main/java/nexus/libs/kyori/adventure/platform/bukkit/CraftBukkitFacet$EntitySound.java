/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$EntitySound;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PartialEntitySound;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$EntitySound
extends CraftBukkitFacet$PacketFacet<Player>
implements CraftBukkitFacet$PartialEntitySound {
    private static final Class<?> CLASS_CLIENTBOUND_CUSTOM_SOUND = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutCustomSoundEffect"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundCustomSoundPacket"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutCustomSoundEffect"));
    private static final Class<?> CLASS_VEC3 = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("Vec3D"), MinecraftReflection.findMcClassName("world.phys.Vec3D"), MinecraftReflection.findMcClassName("world.phys.Vec3"));
    private static final MethodHandle NEW_CLIENTBOUND_ENTITY_SOUND;
    private static final MethodHandle NEW_CLIENTBOUND_CUSTOM_SOUND;
    private static final MethodHandle NEW_VEC3;
    private static final MethodHandle NEW_RESOURCE_LOCATION;
    private static final MethodHandle REGISTRY_GET_OPTIONAL;
    private static final Object REGISTRY_SOUND_EVENT;

    CraftBukkitFacet$EntitySound() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && NEW_CLIENTBOUND_ENTITY_SOUND != null && NEW_RESOURCE_LOCATION != null && REGISTRY_SOUND_EVENT != null && REGISTRY_GET_OPTIONAL != null && CraftBukkitFacet.access$1000() != null && CraftBukkitAccess$EntitySound.isSupported();
    }

    @Override
    public Object createForEntity(Sound sound, Entity entity) {
        try {
            Object object = this.toNativeEntity(entity);
            if (object == null) {
                return null;
            }
            Object object2 = this.toVanilla(sound.source());
            if (object2 == null) {
                return null;
            }
            Object object3 = NEW_RESOURCE_LOCATION.invoke(sound.name().namespace(), sound.name().value());
            Optional optional = REGISTRY_GET_OPTIONAL.invoke(REGISTRY_SOUND_EVENT, object3);
            long l2 = sound.seed().orElseGet(() -> ThreadLocalRandom.current().nextLong());
            if (optional.isPresent()) {
                return NEW_CLIENTBOUND_ENTITY_SOUND.invoke(optional.get(), object2, object, sound.volume(), sound.pitch(), l2);
            }
            if (NEW_CLIENTBOUND_CUSTOM_SOUND != null && NEW_VEC3 != null) {
                Location location = entity.getLocation();
                return NEW_CLIENTBOUND_CUSTOM_SOUND.invoke(object3, object2, NEW_VEC3.invoke(location.getX(), location.getY(), location.getZ()), sound.volume(), sound.pitch(), l2);
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to send sound tracking an entity", new Object[0]);
        }
        return null;
    }

    @Override
    public void playSound(@NotNull Player player, Object object) {
        this.sendPacket(player, object);
    }

    static {
        NEW_VEC3 = MinecraftReflection.findConstructor(CLASS_VEC3, Double.TYPE, Double.TYPE, Double.TYPE);
        NEW_RESOURCE_LOCATION = MinecraftReflection.findConstructor(CraftBukkitAccess.CLASS_RESOURCE_LOCATION, String.class, String.class);
        REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
        Object object = MinecraftReflection.findConstructor(CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND, CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT, CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE, CraftBukkitFacet.access$1100(), Float.TYPE, Float.TYPE, Long.TYPE);
        if (object == null && (object = MinecraftReflection.findConstructor(CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND, CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT, CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE, CraftBukkitFacet.access$1100(), Float.TYPE, Float.TYPE)) != null) {
            object = MethodHandles.dropArguments((MethodHandle)object, 5, new Class[]{Long.TYPE});
        }
        NEW_CLIENTBOUND_ENTITY_SOUND = object;
        object = MinecraftReflection.findConstructor(CLASS_CLIENTBOUND_CUSTOM_SOUND, CraftBukkitAccess.CLASS_RESOURCE_LOCATION, CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE, CLASS_VEC3, Float.TYPE, Float.TYPE, Long.TYPE);
        if (object == null && (object = MinecraftReflection.findConstructor(CLASS_CLIENTBOUND_CUSTOM_SOUND, CraftBukkitAccess.CLASS_RESOURCE_LOCATION, CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE, CLASS_VEC3, Float.TYPE, Float.TYPE)) != null) {
            object = MethodHandles.dropArguments((MethodHandle)object, 5, new Class[]{Long.TYPE});
        }
        NEW_CLIENTBOUND_CUSTOM_SOUND = object;
        object = null;
        if (CraftBukkitAccess.CLASS_REGISTRY != null) {
            try {
                Field field = MinecraftReflection.findField(CraftBukkitAccess.CLASS_REGISTRY, "SOUND_EVENT");
                if (field != null) {
                    object = field.get(null);
                } else {
                    Object object2 = null;
                    for (Field field2 : CraftBukkitAccess.CLASS_REGISTRY.getDeclaredFields()) {
                        int n2 = 28;
                        if ((field2.getModifiers() & 0x1C) != 28 || !field2.getType().equals(CraftBukkitAccess.CLASS_WRITABLE_REGISTRY)) continue;
                        field2.setAccessible(true);
                        object2 = field2.get(null);
                        break;
                    }
                    if (object2 != null) {
                        object = REGISTRY_GET_OPTIONAL.invoke(object2, NEW_RESOURCE_LOCATION.invoke("minecraft", "sound_event")).orElse(null);
                    }
                }
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to initialize EntitySound CraftBukkit facet", new Object[0]);
            }
        }
        REGISTRY_SOUND_EVENT = object;
    }
}

