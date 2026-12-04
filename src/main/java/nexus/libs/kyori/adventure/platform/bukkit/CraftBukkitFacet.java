package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.UUID;
import nexus.libs.kyori.adventure.platform.facet.FacetBase;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet<V extends CommandSender> extends FacetBase<V> {
   private static final Class<?> CLASS_NMS_ENTITY = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("Entity"), MinecraftReflection.findMcClassName("world.entity.Entity")
   );
   private static final Class<?> CLASS_CRAFT_ENTITY = MinecraftReflection.findCraftClass("entity.CraftEntity");
   private static final MethodHandle CRAFT_ENTITY_GET_HANDLE = MinecraftReflection.findMethod(CLASS_CRAFT_ENTITY, "getHandle", CLASS_NMS_ENTITY);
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

   protected CraftBukkitFacet(@Nullable Class<? extends V> var1) {
      super(var1);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   static {
      Class var0 = MinecraftReflection.findCraftClass("entity.CraftPlayer");
      Class var1 = MinecraftReflection.findClass(MinecraftReflection.findNmsClassName("Packet"), MinecraftReflection.findMcClassName("network.protocol.Packet"));
      MethodHandle var2 = null;
      MethodHandle var3 = null;
      MethodHandle var4 = null;
      if (var0 != null && var1 != null) {
         try {
            Method var5 = var0.getMethod("getHandle");
            Class var6 = var5.getReturnType();
            var2 = MinecraftReflection.lookup().unreflect(var5);
            Field var7 = MinecraftReflection.findField(var6, "playerConnection", "connection");
            Class var8 = null;
            if (var7 != null) {
               var3 = MinecraftReflection.lookup().unreflectGetter(var7);
               var8 = var7.getType();
            } else {
               Class var9 = MinecraftReflection.findClass(
                  MinecraftReflection.findNmsClassName("PlayerConnection"),
                  MinecraftReflection.findMcClassName("server.network.PlayerConnection"),
                  MinecraftReflection.findMcClassName("server.network.ServerGamePacketListenerImpl")
               );

               for (Field var13 : var6.getDeclaredFields()) {
                  int var14 = var13.getModifiers();
                  if (Modifier.isPublic(var14) && !Modifier.isFinal(var14) && (var9 == null || var13.getType().equals(var9))) {
                     var3 = MinecraftReflection.lookup().unreflectGetter(var13);
                     var8 = var13.getType();
                  }
               }
            }

            Class var20 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("server.network.ServerCommonPacketListenerImpl"));
            if (var20 != null) {
               var8 = var20;
            }

            var4 = MinecraftReflection.searchMethod(var8, 1, new String[]{"sendPacket", "send"}, void.class, var1);
         } catch (Throwable var16) {
            Knob.logError(var16, "Failed to initialize CraftBukkit sendPacket");
         }
      }

      CRAFT_PLAYER_GET_HANDLE = var2;
      ENTITY_PLAYER_GET_CONNECTION = var3;
      PLAYER_CONNECTION_SEND_PACKET = var4;
      SUPPORTED = Knob.isEnabled("craftbukkit", true)
         && MinecraftComponentSerializer.isSupported()
         && CRAFT_PLAYER_GET_HANDLE != null
         && ENTITY_PLAYER_GET_CONNECTION != null
         && PLAYER_CONNECTION_SEND_PACKET != null;
      CLASS_CHAT_COMPONENT = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("IChatBaseComponent"),
         MinecraftReflection.findMcClassName("network.chat.IChatBaseComponent"),
         MinecraftReflection.findMcClassName("network.chat.Component")
      );
      CLASS_MESSAGE_TYPE = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("ChatMessageType"),
         MinecraftReflection.findMcClassName("network.chat.ChatMessageType"),
         MinecraftReflection.findMcClassName("network.chat.ChatType")
      );
      if (CLASS_MESSAGE_TYPE != null && !CLASS_MESSAGE_TYPE.isEnum()) {
         MESSAGE_TYPE_CHAT = 0;
         MESSAGE_TYPE_SYSTEM = 1;
         MESSAGE_TYPE_ACTIONBAR = 2;
      } else {
         MESSAGE_TYPE_CHAT = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "CHAT", 0);
         MESSAGE_TYPE_SYSTEM = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "SYSTEM", 1);
         MESSAGE_TYPE_ACTIONBAR = MinecraftReflection.findEnum(CLASS_MESSAGE_TYPE, "GAME_INFO", 2);
      }

      MethodHandle var17 = null;
      MethodHandle var18 = null;

      try {
         if (CLASS_CHAT_COMPONENT != null) {
            Class var19 = MinecraftReflection.needClass(
               MinecraftReflection.findNmsClassName("PacketPlayOutChat"),
               MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutChat"),
               MinecraftReflection.findMcClassName("network.protocol.game.ClientboundChatPacket"),
               MinecraftReflection.findMcClassName("network.protocol.game.ClientboundSystemChatPacket")
            );
            if (MESSAGE_TYPE_CHAT == 0) {
               var18 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT, boolean.class);
            }

            if (var18 == null) {
               var18 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT, int.class);
            }

            if (var18 == null) {
               var18 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT);
            }

            if (var18 == null) {
               if (CLASS_MESSAGE_TYPE != null) {
                  var18 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT, CLASS_MESSAGE_TYPE, UUID.class);
               }
            } else if (MESSAGE_TYPE_CHAT == 0) {
               if (var18.type().parameterType(1).equals(boolean.class)) {
                  var18 = MethodHandles.insertArguments(var18, 1, Boolean.FALSE);
                  var18 = MethodHandles.dropArguments(var18, 1, Integer.class, UUID.class);
               } else {
                  var18 = MethodHandles.dropArguments(var18, 2, UUID.class);
               }
            } else {
               var18 = MethodHandles.dropArguments(var18, 1, CLASS_MESSAGE_TYPE == null ? Object.class : CLASS_MESSAGE_TYPE, UUID.class);
            }

            var17 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT, byte.class);
            if (var17 == null) {
               var17 = MinecraftReflection.findConstructor(var19, CLASS_CHAT_COMPONENT, int.class);
            }
         }
      } catch (Throwable var15) {
         Knob.logError(var15, "Failed to initialize ClientboundChatPacket constructor");
      }

      CHAT_PACKET_CONSTRUCTOR = var18;
      LEGACY_CHAT_PACKET_CONSTRUCTOR = var17;
      CLASS_TITLE_PACKET = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("PacketPlayOutTitle"), MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutTitle")
      );
      CLASS_TITLE_ACTION = MinecraftReflection.findClass(
         MinecraftReflection.findNmsClassName("PacketPlayOutTitle$EnumTitleAction"),
         MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutTitle$EnumTitleAction")
      );
      CONSTRUCTOR_TITLE_MESSAGE = MinecraftReflection.findConstructor(CLASS_TITLE_PACKET, CLASS_TITLE_ACTION, CLASS_CHAT_COMPONENT);
      CONSTRUCTOR_TITLE_TIMES = MinecraftReflection.findConstructor(CLASS_TITLE_PACKET, int.class, int.class, int.class);
      TITLE_ACTION_TITLE = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "TITLE", 0);
      TITLE_ACTION_SUBTITLE = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "SUBTITLE", 1);
      TITLE_ACTION_ACTIONBAR = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "ACTIONBAR");
      TITLE_ACTION_CLEAR = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "CLEAR");
      TITLE_ACTION_RESET = MinecraftReflection.findEnum(CLASS_TITLE_ACTION, "RESET");
   }
}
