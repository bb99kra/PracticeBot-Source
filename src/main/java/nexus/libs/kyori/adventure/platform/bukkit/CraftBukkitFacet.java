/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.constant.Constable;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.UUID;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet<V extends CommandSender>
extends FacetBase<V> {
    private static final Class<?> CLASS_NMS_ENTITY = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("Entity"), MinecraftReflection.findMcClassName("world.entity.Entity"));
    private static final Class<?> CLASS_CRAFT_ENTITY = MinecraftReflection.findCraftClass("entity.CraftEntity");
    private static final MethodHandle CRAFT_ENTITY_GET_HANDLE = MinecraftReflection.findMethod(CLASS_CRAFT_ENTITY, "getHandle", CLASS_NMS_ENTITY, new Class[0]);
    @Nullable
    static final Class<? extends Player> CLASS_CRAFT_PLAYER = MinecraftReflection.findCraftClass("entity.CraftPlayer", Player.class);
    @Nullable
    static final MethodHandle CRAFT_PLAYER_GET_HANDLE;
    @Nullable
    private static final MethodHandle ENTITY_PLAYER_GET_CONNECTION;
    @Nullable
    private static final MethodHandle PLAYER_CONNECTION_SEND_PACKET;
    private static final boolean SUPPORTED;
    @Nullable
    private static final Class<?> CLASS_CHAT_COMPONENT;
    @Nullable
    private static final Class<?> CLASS_MESSAGE_TYPE;
    @Nullable
    private static final Object MESSAGE_TYPE_CHAT;
    @Nullable
    private static final Object MESSAGE_TYPE_SYSTEM;
    @Nullable
    private static final Object MESSAGE_TYPE_ACTIONBAR;
    @Nullable
    private static final MethodHandle LEGACY_CHAT_PACKET_CONSTRUCTOR;
    @Nullable
    private static final MethodHandle CHAT_PACKET_CONSTRUCTOR;
    @Nullable
    private static final Class<?> CLASS_TITLE_PACKET;
    @Nullable
    private static final Class<?> CLASS_TITLE_ACTION;
    private static final MethodHandle CONSTRUCTOR_TITLE_MESSAGE;
    @Nullable
    private static final MethodHandle CONSTRUCTOR_TITLE_TIMES;
    @Nullable
    private static final Object TITLE_ACTION_TITLE;
    @Nullable
    private static final Object TITLE_ACTION_SUBTITLE;
    @Nullable
    private static final Object TITLE_ACTION_ACTIONBAR;
    @Nullable
    private static final Object TITLE_ACTION_CLEAR;
    @Nullable
    private static final Object TITLE_ACTION_RESET;

    protected CraftBukkitFacet(@Nullable Class<? extends V> clazz) {
        super(clazz);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    static /* synthetic */ MethodHandle access$000() {
        return ENTITY_PLAYER_GET_CONNECTION;
    }

    static /* synthetic */ MethodHandle access$100() {
        return PLAYER_CONNECTION_SEND_PACKET;
    }

    static /* synthetic */ MethodHandle access$200() {
        return CHAT_PACKET_CONSTRUCTOR;
    }

    static /* synthetic */ Object access$300() {
        return MESSAGE_TYPE_CHAT;
    }

    static /* synthetic */ Object access$400() {
        return MESSAGE_TYPE_SYSTEM;
    }

    static /* synthetic */ Class access$500() {
        return CLASS_CHAT_COMPONENT;
    }

    static /* synthetic */ Object access$600() {
        return TITLE_ACTION_ACTIONBAR;
    }

    static /* synthetic */ MethodHandle access$700() {
        return CONSTRUCTOR_TITLE_MESSAGE;
    }

    static /* synthetic */ MethodHandle access$800() {
        return LEGACY_CHAT_PACKET_CONSTRUCTOR;
    }

    static /* synthetic */ Class access$900() {
        return CLASS_CRAFT_ENTITY;
    }

    static /* synthetic */ MethodHandle access$1000() {
        return CRAFT_ENTITY_GET_HANDLE;
    }

    static /* synthetic */ Class access$1100() {
        return CLASS_NMS_ENTITY;
    }

    static /* synthetic */ MethodHandle access$1200() {
        return CONSTRUCTOR_TITLE_TIMES;
    }

    static /* synthetic */ Object access$1300() {
        return TITLE_ACTION_TITLE;
    }

    static /* synthetic */ Object access$1400() {
        return TITLE_ACTION_SUBTITLE;
    }

    static /* synthetic */ Object access$1500() {
        return TITLE_ACTION_CLEAR;
    }

    static /* synthetic */ Object access$1600() {
        return TITLE_ACTION_RESET;
    }

    static {
        Constable constable = MinecraftReflection.findCraftClass("entity.CraftPlayer");
        Constable constable2 = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("Packet"), MinecraftReflection.findMcClassName("network.protocol.Packet"));
        Constable constable3 = null;
        MethodHandle methodHandle = null;
        MethodHandle methodHandle2 = null;
        if (constable != null && constable2 != null) {
            try {
                Class<?> clazz;
                Method method = constable.getMethod("getHandle", new Class[0]);
                Class<?> clazz2 = method.getReturnType();
                constable3 = MinecraftReflection.lookup().unreflect(method);
                Field field = MinecraftReflection.findField(clazz2, "playerConnection", "connection");
                Class<?> clazz3 = null;
                if (field != null) {
                    methodHandle = MinecraftReflection.lookup().unreflectGetter(field);
                    clazz3 = field.getType();
                } else {
                    clazz = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PlayerConnection"), MinecraftReflection.findMcClassName("server.network.PlayerConnection"), MinecraftReflection.findMcClassName("server.network.ServerGamePacketListenerImpl"));
                    for (Field field2 : clazz2.getDeclaredFields()) {
                        int n2 = field2.getModifiers();
                        if (!Modifier.isPublic(n2) || Modifier.isFinal(n2) || clazz != null && !field2.getType().equals(clazz)) continue;
                        methodHandle = MinecraftReflection.lookup().unreflectGetter(field2);
                        clazz3 = field2.getType();
                    }
                }
                clazz = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("server.network.ServerCommonPacketListenerImpl"));
                if (clazz != null) {
                    clazz3 = clazz;
                }
                methodHandle2 = MinecraftReflection.searchMethod(clazz3, (Integer)1, new String[]{"sendPacket", "send"}, Void.TYPE, new Class[]{constable2});
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed to initialize CraftBukkit sendPacket", new Object[0]);
            }
        }
        CRAFT_PLAYER_GET_HANDLE = constable3;
        ENTITY_PLAYER_GET_CONNECTION = methodHandle;
        PLAYER_CONNECTION_SEND_PACKET = methodHandle2;
        SUPPORTED = Knob.isEnabled("craftbukkit", true) && MinecraftComponentSerializer.isSupported() && CRAFT_PLAYER_GET_HANDLE != null && ENTITY_PLAYER_GET_CONNECTION != null && PLAYER_CONNECTION_SEND_PACKET != null;
        CLASS_CHAT_COMPONENT = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("IChatBaseComponent"), MinecraftReflection.findMcClassName("network.chat.IChatBaseComponent"), MinecraftReflection.findMcClassName("network.chat.Component"));
        CLASS_MESSAGE_TYPE = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("ChatMessageType"), MinecraftReflection.findMcClassName("network.chat.ChatMessageType"), MinecraftReflection.findMcClassName("network.chat.ChatType"));
        if (CLASS_MESSAGE_TYPE != null && !CLASS_MESSAGE_TYPE.isEnum()) {
            MESSAGE_TYPE_CHAT = 0;
            MESSAGE_TYPE_SYSTEM = 1;
            MESSAGE_TYPE_ACTIONBAR = 2;
        } else {
            MESSAGE_TYPE_CHAT = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "CHAT", 0);
            MESSAGE_TYPE_SYSTEM = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "SYSTEM", 1);
            MESSAGE_TYPE_ACTIONBAR = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "GAME_INFO", 2);
        }
        constable = null;
        constable2 = null;
        try {
            if (CLASS_CHAT_COMPONENT != null) {
                constable3 = MinecraftReflection.needClass(MinecraftReflection.findNmsClassName("PacketPlayOutChat"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutChat"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundChatPacket"), MinecraftReflection.findMcClassName("network.protocol.game.ClientboundSystemChatPacket"));
                if (MESSAGE_TYPE_CHAT == Integer.valueOf(0)) {
                    constable2 = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT, Boolean.TYPE});
                }
                if (constable2 == null) {
                    constable2 = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT, Integer.TYPE});
                }
                if (constable2 == null) {
                    constable2 = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT});
                }
                if (constable2 == null) {
                    if (CLASS_MESSAGE_TYPE != null) {
                        constable2 = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT, CLASS_MESSAGE_TYPE, UUID.class});
                    }
                } else if (MESSAGE_TYPE_CHAT == Integer.valueOf(0)) {
                    if (((MethodHandle)constable2).type().parameterType(1).equals(Boolean.TYPE)) {
                        constable2 = MethodHandles.insertArguments(constable2, 1, new Object[]{Boolean.FALSE});
                        constable2 = MethodHandles.dropArguments(constable2, 1, new Class[]{Integer.class, UUID.class});
                    } else {
                        constable2 = MethodHandles.dropArguments(constable2, 2, new Class[]{UUID.class});
                    }
                } else {
                    constable2 = MethodHandles.dropArguments(constable2, 1, new Class[]{CLASS_MESSAGE_TYPE == null ? Object.class : CLASS_MESSAGE_TYPE, UUID.class});
                }
                if ((constable = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT, Byte.TYPE})) == null) {
                    constable = MinecraftReflection.findConstructor(constable3, new Class[]{CLASS_CHAT_COMPONENT, Integer.TYPE});
                }
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to initialize ClientboundChatPacket constructor", new Object[0]);
        }
        CHAT_PACKET_CONSTRUCTOR = constable2;
        LEGACY_CHAT_PACKET_CONSTRUCTOR = constable;
        CLASS_TITLE_PACKET = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutTitle"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutTitle"));
        CLASS_TITLE_ACTION = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("PacketPlayOutTitle$EnumTitleAction"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutTitle$EnumTitleAction"));
        CONSTRUCTOR_TITLE_MESSAGE = MinecraftReflection.findConstructor(CLASS_TITLE_PACKET, CLASS_TITLE_ACTION, CLASS_CHAT_COMPONENT);
        CONSTRUCTOR_TITLE_TIMES = MinecraftReflection.findConstructor(CLASS_TITLE_PACKET, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        TITLE_ACTION_TITLE = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "TITLE", 0);
        TITLE_ACTION_SUBTITLE = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "SUBTITLE", 1);
        TITLE_ACTION_ACTIONBAR = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "ACTIONBAR");
        TITLE_ACTION_CLEAR = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "CLEAR");
        TITLE_ACTION_RESET = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "RESET");
    }
}

