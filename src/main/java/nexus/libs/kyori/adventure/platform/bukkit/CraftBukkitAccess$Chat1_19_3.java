package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$Chat1_19_3 {
   @Nullable
   static final MethodHandle RESOURCE_KEY_CREATE = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_RESOURCE_KEY,
      9,
      "create",
      CraftBukkitAccess.CLASS_RESOURCE_KEY,
      CraftBukkitAccess.CLASS_RESOURCE_KEY,
      CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   @Nullable
   static final MethodHandle SERVER_PLAYER_GET_LEVEL = MinecraftReflection.searchMethod(
      CraftBukkitFacet.CRAFT_PLAYER_GET_HANDLE.type().returnType(), 1, "getLevel", CraftBukkitAccess.CLASS_SERVER_LEVEL
   );
   @Nullable
   static final MethodHandle SERVER_LEVEL_GET_REGISTRY_ACCESS = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_SERVER_LEVEL, 1, "registryAccess", CraftBukkitAccess.CLASS_REGISTRY_ACCESS
   );
   @Nullable
   static final MethodHandle LEVEL_GET_REGISTRY_ACCESS = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_LEVEL, 1, "registryAccess", CraftBukkitAccess.CLASS_REGISTRY_ACCESS
   );
   @Nullable
   static final MethodHandle ACTUAL_GET_REGISTRY_ACCESS = SERVER_LEVEL_GET_REGISTRY_ACCESS == null
      ? LEVEL_GET_REGISTRY_ACCESS
      : SERVER_LEVEL_GET_REGISTRY_ACCESS;
   @Nullable
   static final MethodHandle REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY_ACCESS, 1, "registry", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_KEY
   );
   @Nullable
   static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   @Nullable
   static final MethodHandle REGISTRY_GET_HOLDER = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "getHolder", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   @Nullable
   static final MethodHandle REGISTRY_GET_ID = MinecraftReflection.searchMethod(CraftBukkitAccess.CLASS_REGISTRY, 1, "getId", int.class, Object.class);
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
      return ACTUAL_GET_REGISTRY_ACCESS != null
         && REGISTRY_ACCESS_GET_REGISTRY_OPTIONAL != null
         && REGISTRY_GET_OPTIONAL != null
         && (CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR != null || CHAT_TYPE_BOUND_CONSTRUCTOR != null)
         && DISGUISED_CHAT_PACKET_CONSTRUCTOR != null
         && CHAT_TYPE_RESOURCE_KEY != null;
   }

   static {
      MethodHandle var0 = null;
      MethodHandle var1 = null;
      MethodHandle var2 = null;
      Object var3 = null;

      try {
         Class var4 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatType$BoundNetwork"));
         if (var4 == null) {
            Class var5 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatMessageType"));
            if (var5 != null) {
               for (Class var9 : var5.getClasses()) {
                  var0 = MinecraftReflection.findConstructor(var9, int.class, CraftBukkitAccess.CLASS_CHAT_COMPONENT, CraftBukkitAccess.CLASS_CHAT_COMPONENT);
                  if (var0 != null) {
                     var4 = var9;
                     break;
                  }
               }
            }
         }

         Class var12 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatType$BoundNetwork"));
         if (var12 == null) {
            Class var13 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.chat.ChatMessageType"));
            if (var13 != null) {
               for (Class var10 : var13.getClasses()) {
                  var1 = MinecraftReflection.findConstructor(var10, CraftBukkitAccess.CLASS_HOLDER, CraftBukkitAccess.CLASS_CHAT_COMPONENT, Optional.class);
                  if (var1 != null) {
                     var12 = var10;
                     break;
                  }
               }
            }
         }

         Class var14 = MinecraftReflection.findClass(MinecraftReflection.findMcClassName("network.protocol.game.ClientboundDisguisedChatPacket"));
         if (var14 != null) {
            if (var4 != null) {
               var2 = MinecraftReflection.findConstructor(var14, CraftBukkitAccess.CLASS_CHAT_COMPONENT, var4);
            } else if (var12 != null) {
               var2 = MinecraftReflection.findConstructor(var14, CraftBukkitAccess.CLASS_CHAT_COMPONENT, var12);
            }
         }

         if (CraftBukkitAccess.NEW_RESOURCE_LOCATION != null && RESOURCE_KEY_CREATE != null) {
            MethodHandle var16 = MinecraftReflection.searchMethod(
               CraftBukkitAccess.CLASS_RESOURCE_KEY, 9, "createRegistryKey", CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
            );
            if (var16 != null) {
               var3 = (Object)var16.invoke((Object)(Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)"minecraft", (String)"chat_type"));
            }
         }
      } catch (Throwable var11) {
         Knob.logError(var11, "Failed to initialize 1.19.3 chat support");
      }

      DISGUISED_CHAT_PACKET_CONSTRUCTOR = var2;
      CHAT_TYPE_BOUND_NETWORK_CONSTRUCTOR = var0;
      CHAT_TYPE_BOUND_CONSTRUCTOR = var1;
      CHAT_TYPE_RESOURCE_KEY = var3;
   }
}
