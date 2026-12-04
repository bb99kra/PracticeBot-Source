/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitAccess;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$Chat1_19_3 {
    @Nullable
    static final MethodHandle RESOURCE_KEY_CREATE = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_RESOURCE_KEY, (Integer)9, "create", CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
    @Nullable
    static final MethodHandle SERVER_PLAYER_GET_LEVEL = MinecraftReflection.searchMethod(CraftBukkitFacet.CRAFT_PLAYER_GET_HANDLE.type().returnType(), (Integer)1, "getLevel", CraftBukkitAccess.CLASS_SERVER_LEVEL, new Class[0]);
    @Nullable
    static final MethodHandle SERVER_LEVEL_GET_REGISTRY_ACCESS = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_SERVER_LEVEL, (Integer)1, "registryAccess", CraftBukkitAccess.CLASS_REGISTRY_ACCESS, new Class[0]);
    @Nullable
    static final MethodHandle LEVEL_GET_REGISTRY_ACCESS = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_LEVEL, (Integer)1, "registryAccess", CraftBukkitAccess.CLASS_REGISTRY_ACCESS, new Class[0]);
    @Nullable
    static final MethodHandle ACTUAL_GET_REGISTRY_ACCESS = SERVER_LEVEL_GET_REGISTRY_ACCESS == null ? LEVEL_GET_REGISTRY_ACCESS : SERVER_LEVEL_GET_REGISTRY_ACCESS;
    @Nullable
    static final MethodHandle REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY_ACCESS, (Integer)1, "registry", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_KEY);
    @Nullable
    static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
    @Nullable
    static final MethodHandle REGISTRY_GET_HOLDER = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getHolder", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION);
    @Nullable
    static final MethodHandle REGISTRY_GET_ID = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, (Integer)1, "getId", Integer.TYPE, Object.class);
    @Nullable
    static final MethodHandle DISGUISED_CHAT_PACKET_CONSTRUCTOR;
    @Nullable
    static final MethodHandle CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR;
    @Nullable
    static final MethodHandle CHAT_TYPE_BOUND_CONSTRUCTOR;
    static final Object CHAT_TYPE_RESOURCE_KEY;

    private CraftBukkitAccess$Chat1_19_3() {
    }

    static boolean isSupported() {
        return ACTUAL_GET_REGISTRY_ACCESS != null && REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL != null && REGISTRY_GET_OPTIONAL != null && (CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR != null || CHAT_TYPE_BOUND_CONSTRUCTOR != null) && DISGUISED_CHAT_PACKET_CONSTRUCTOR != null && CHAT_TYPE_RESOURCE_KEY != null;
    }

    static {
        MethodHandle methodHandle = null;
        MethodHandle methodHandle2 = null;
        MethodHandle methodHandle3 = null;
        Object object = null;
        try {
            MethodHandle methodHandle4;
            Object object2;
            Class<?> clazz;
            Object object3 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatType$BoundNetwork"));
            if (object3 == null && (clazz = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatMessageType"))) != null) {
                object2 = clazz.getClasses();
                int n2 = ((Class<?>[])object2).length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object object4 = object2[i2];
                    methodHandle = MinecraftReflection.findConstructor(object4, new Class[]{Integer.TYPE, CraftBukkitAccess.CLASS_CHAT_COMPONENT, CraftBukkitAccess.CLASS_CHAT_COMPONENT});
                    if (methodHandle == null) continue;
                    object3 = object4;
                    break;
                }
            }
            if ((clazz = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatType$BoundNetwork"))) == null && (object2 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatMessageType"))) != null) {
                for (Class<?> clazz2 : ((Class)object2).getClasses()) {
                    methodHandle2 = MinecraftReflection.findConstructor(clazz2, CraftBukkitAccess.CLASS_HOLDER, CraftBukkitAccess.CLASS_CHAT_COMPONENT, Optional.class);
                    if (methodHandle2 == null) continue;
                    clazz = clazz2;
                    break;
                }
            }
            if ((object2 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.protocol.game.ClientboundDisguisedChatPacket"))) != null) {
                if (object3 != null) {
                    methodHandle3 = MinecraftReflection.findConstructor(object2, new Class[]{CraftBukkitAccess.CLASS_CHAT_COMPONENT, object3});
                } else if (clazz != null) {
                    methodHandle3 = MinecraftReflection.findConstructor(object2, new Class[]{CraftBukkitAccess.CLASS_CHAT_COMPONENT, clazz});
                }
            }
            if (CraftBukkitAccess.NEW_RESOURCE_LOCATION != null && RESOURCE_KEY_CREATE != null && (methodHandle4 = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_RESOURCE_KEY, (Integer)9, "createRegistryKey", CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_LOCATION)) != null) {
                object = methodHandle4.invoke(CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke("minecraft", "chat_type"));
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to initialize 1.19.3 chat support", new Object[0]);
        }
        DISGUISED_CHAT_PACKET_CONSTRUCTOR = methodHandle3;
        CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR = methodHandle;
        CHAT_TYPE_BOUND_CONSTRUCTOR = methodHandle2;
        CHAT_TYPE_RESOURCE_KEY = object;
    }
}

