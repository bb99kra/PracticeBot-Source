/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess$EntitySound;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$EntitySound_1_19_3 {
    @Nullable
    static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
    @Nullable
    static final MethodHandle REGISTRY_WRAP_AS_HOLDER = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "wrapAsHolder", CraftBukkitAccess.CLASS_HOLDER, Object.class);
    @Nullable
    static final MethodHandle SOUND_EVENT_CREATE_VARIABLE_RANGE = MinecraftReflection.searchMethod(CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT, (Integer)9, "createVariableRangeEvent", CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
    @Nullable
    static final MethodHandle NEW_CLIENTBOUND_ENTITY_SOUND = MinecraftReflection.findConstructor(CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND, CraftBukkitAccess.CLASS_HOLDER, CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE, CraftBukkitAccess.CLASS_NMS_ENTITY, Float.TYPE, Float.TYPE, Long.TYPE);
    @Nullable
    static final Object SOUND_EVENT_REGISTRY;

    private CraftBukkitAccess$EntitySound_1_19_3() {
    }

    static boolean isSupported() {
        return NEW_CLIENTBOUND_ENTITY_SOUND != null && SOUND_EVENT_REGISTRY != null && CraftBukkitAccess.NEW_RESOURCE_LOCATION != null && REGISTRY_GET_OPTIONAL != null && REGISTRY_WRAP_AS_HOLDER != null && SOUND_EVENT_CREATE_VARIABLE_RANGE != null;
    }

    static {
        Object object = null;
        try {
            Field field = MinecraftReflection.findField(CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES, CraftBukkitAccess.CLASS_REGISTRY, "SOUND_EVENT");
            if (field != null) {
                object = field.get(null);
            } else if (CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES != null && REGISTRY_GET_OPTIONAL != null && CraftBukkitAccess.NEW_RESOURCE_LOCATION != null) {
                Object object2 = null;
                for (Field field2 : CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES.getDeclaredFields()) {
                    int n2 = 26;
                    if ((field2.getModifiers() & 0x1A) != 26 || !field2.getType().equals(CraftBukkitAccess.CLASS_WRITABLE_REGISTRY)) continue;
                    field2.setAccessible(true);
                    object2 = field2.get(null);
                    break;
                }
                if (object2 != null) {
                    object = REGISTRY_GET_OPTIONAL.invoke(object2, CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke("minecraft", "sound_event")).orElse(null);
                }
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to initialize EntitySound_1_19_3 CraftBukkit facet", new Object[0]);
        }
        SOUND_EVENT_REGISTRY = object;
    }
}

