package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.List;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.inventory.ItemStack;

final class CraftBukkitAccess$Book_1_20_5 {
   static final Class<?> CLASS_CRAFT_ITEMSTACK = MinecraftReflection.findCraftClass("inventory.CraftItemStack");
   static final Class<?> CLASS_MC_ITEMSTACK = MinecraftReflection.findMcClass("world.item.ItemStack");
   static final Class<?> CLASS_MC_DATA_COMPONENT_TYPE = MinecraftReflection.findMcClass("core.component.DataComponentType");
   static final Class<?> CLASS_MC_BOOK_CONTENT = MinecraftReflection.findMcClass("world.item.component.WrittenBookContent");
   static final Class<?> CLASS_MC_FILTERABLE = MinecraftReflection.findMcClass("server.network.Filterable");
   static final Class<?> CLASS_CRAFT_REGISTRY = MinecraftReflection.findCraftClass("CraftRegistry");
   static final MethodHandle CREATE_FILTERABLE = MinecraftReflection.searchMethod(CLASS_MC_FILTERABLE, 9, "passThrough", CLASS_MC_FILTERABLE, Object.class);
   static final MethodHandle GET_REGISTRY = MinecraftReflection.findStaticMethod(
      CLASS_CRAFT_REGISTRY, "getMinecraftRegistry", CraftBukkitAccess.CLASS_REGISTRY, CraftBukkitAccess.CLASS_RESOURCE_KEY
   );
   static final MethodHandle CREATE_REGISTRY_KEY = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_RESOURCE_KEY, 9, "createRegistryKey", CraftBukkitAccess.CLASS_RESOURCE_KEY, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   static final MethodHandle NEW_BOOK_CONTENT = MinecraftReflection.findConstructor(
      CLASS_MC_BOOK_CONTENT, CLASS_MC_FILTERABLE, String.class, int.class, List.class, boolean.class
   );
   static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   static final Class<?> CLASS_ENUM_HAND = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("EnumHand"),
      MinecraftReflection.findMcClassName("world.EnumHand"),
      MinecraftReflection.findMcClassName("world.InteractionHand")
   );
   static final Object HAND_MAIN = MinecraftReflection.findEnum(CLASS_ENUM_HAND, "MAIN_HAND", 0);
   static final MethodHandle MC_ITEMSTACK_SET = MinecraftReflection.searchMethod(
      CLASS_MC_ITEMSTACK, 1, "set", Object.class, CLASS_MC_DATA_COMPONENT_TYPE, Object.class
   );
   static final MethodHandle CRAFT_ITEMSTACK_NMS_COPY = MinecraftReflection.findStaticMethod(
      CLASS_CRAFT_ITEMSTACK, "asNMSCopy", CLASS_MC_ITEMSTACK, ItemStack.class
   );
   static final MethodHandle CRAFT_ITEMSTACK_CRAFT_MIRROR = MinecraftReflection.findStaticMethod(
      CLASS_CRAFT_ITEMSTACK, "asCraftMirror", CLASS_CRAFT_ITEMSTACK, CLASS_MC_ITEMSTACK
   );
   static final Object WRITTEN_BOOK_COMPONENT_TYPE;
   static final Class<?> PACKET_OPEN_BOOK = MinecraftReflection.findClass(
      MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutOpenBook"),
      MinecraftReflection.findMcClassName("network.protocol.game.ClientboundOpenBookPacket")
   );
   static final MethodHandle NEW_PACKET_OPEN_BOOK = MinecraftReflection.findConstructor(PACKET_OPEN_BOOK, CLASS_ENUM_HAND);

   static boolean isSupported() {
      return WRITTEN_BOOK_COMPONENT_TYPE != null
         && CREATE_FILTERABLE != null
         && NEW_BOOK_CONTENT != null
         && CRAFT_ITEMSTACK_NMS_COPY != null
         && MC_ITEMSTACK_SET != null
         && CRAFT_ITEMSTACK_CRAFT_MIRROR != null
         && NEW_PACKET_OPEN_BOOK != null
         && HAND_MAIN != null;
   }

   static {
      Object var0 = null;
      Object var1 = null;

      try {
         if (GET_REGISTRY != null && CREATE_REGISTRY_KEY != null && CraftBukkitAccess.NEW_RESOURCE_LOCATION != null && REGISTRY_GET_OPTIONAL != null) {
            Object var2 = (Object)CREATE_REGISTRY_KEY.invoke(
               (Object)(Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)"minecraft", (String)"data_component_type")
            );

            try {
               var0 = (Object)GET_REGISTRY.invoke((Object)var2);
            } catch (Exception var4) {
            }

            if (var0 != null) {
               var1 = (Optional)REGISTRY_GET_OPTIONAL.invoke(
                     (Object)var0, (Object)(Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)"minecraft", (String)"written_book_content")
                  )
                  .orElse(null);
            }
         }
      } catch (Throwable var5) {
         Knob.logError(var5, "Failed to initialize Book_1_20_5 CraftBukkit facet");
      }

      WRITTEN_BOOK_COMPONENT_TYPE = var1;
   }
}
