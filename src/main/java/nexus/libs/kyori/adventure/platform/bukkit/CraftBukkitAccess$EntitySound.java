/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$EntitySound {
    @Nullable
    static final Class<?> CLASS_CLIENTBOUND_ENTITY_SOUND = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutEntitySound"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutEntitySound"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundSoundEntityPacket"));
    @Nullable
    static final Class<?> CLASS_SOUND_SOURCE = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("SoundCategory"), MinecraftReflection.findMcClassName("sounds.SoundCategory"), MinecraftReflection.findMcClassName("sounds.SoundSource"));
    @Nullable
    static final Class<?> CLASS_SOUND_EVENT = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("SoundEffect"), MinecraftReflection.findMcClassName("sounds.SoundEffect"), MinecraftReflection.findMcClassName("sounds.SoundEvent"));
    @Nullable
    static final MethodHandle SOUND_SOURCE_GET_NAME;

    private CraftBukkitAccess$EntitySound() {
    }

    static boolean isSupported() {
        return SOUND_SOURCE_GET_NAME != null;
    }

    static {
        MethodHandle methodHandle = null;
        if (CLASS_SOUND_SOURCE != null) {
            for (Method method : CLASS_SOUND_SOURCE.getDeclaredMethods()) {
                if (!method.getReturnType().equals(String.class) || method.getParameterCount() != 0 || "name".equals(method.getName()) || !Modifier.isPublic(method.getModifiers())) continue;
                try {
                    methodHandle = MinecraftReflection.lookup().unreflect(method);
                }
                catch (IllegalAccessException illegalAccessException) {}
                break;
            }
        }
        SOUND_SOURCE_GET_NAME = methodHandle;
    }
}

