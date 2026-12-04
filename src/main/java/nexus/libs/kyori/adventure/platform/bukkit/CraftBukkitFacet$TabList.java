package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import nexus.libs.kyori.adventure.platform.facet.Facet$TabList;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$TabList extends CraftBukkitFacet$PacketFacet<Player> implements Facet$TabList<Player, Object> {
   private static final Class<?> CLIENTBOUND_TAB_LIST_PACKET = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("PacketPlayOutPlayerListHeaderFooter"),
      MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutPlayerListHeaderFooter"),
      MinecraftReflection.findMcClassName("network.protocol.game.ClientboundTabListPacket")
   );
   @Nullable
   private static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17 = MinecraftReflection.findConstructor(CLIENTBOUND_TAB_LIST_PACKET);
   @Nullable
   protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_CTOR = MinecraftReflection.findConstructor(
      CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), CraftBukkitFacet.access$500()
   );
   @Nullable
   private static final Field CRAFT_PLAYER_TAB_LIST_HEADER = MinecraftReflection.findField(CLASS_CRAFT_PLAYER, "playerListHeader");
   @Nullable
   private static final Field CRAFT_PLAYER_TAB_LIST_FOOTER = MinecraftReflection.findField(CLASS_CRAFT_PLAYER, "playerListFooter");
   @Nullable
   protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER = first(
      MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, PaperFacet.NATIVE_COMPONENT_CLASS, "adventure$header")),
      MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), "header", "a"))
   );
   @Nullable
   protected static final MethodHandle CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER = first(
      MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, PaperFacet.NATIVE_COMPONENT_CLASS, "adventure$footer")),
      MinecraftReflection.findSetterOf(MinecraftReflection.findField(CLIENTBOUND_TAB_LIST_PACKET, CraftBukkitFacet.access$500(), "footer", "b"))
   );

   private static MethodHandle first(MethodHandle... var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         MethodHandle var2 = var0[var1];
         if (var2 != null) {
            return var2;
         }
      }

      return null;
   }

   @Override
   public boolean isSupported() {
      return (
            CLIENTBOUND_TAB_LIST_PACKET_CTOR != null
               || CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17 != null
                  && CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER != null
                  && CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER != null
         )
         && super.isSupported();
   }

   protected Object create117Packet(Player var1, @Nullable Object var2, @Nullable Object var3) {
      return (Object)CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke(
         (Object)(var2 == null ? this.createMessage(var1, Component.empty()) : var2),
         (Object)(var3 == null ? this.createMessage(var1, Component.empty()) : var3)
      );
   }

   public void send(Player var1, @Nullable Object var2, @Nullable Object var3) {
      try {
         if (CRAFT_PLAYER_TAB_LIST_HEADER != null && CRAFT_PLAYER_TAB_LIST_FOOTER != null) {
            if (var2 == null) {
               var2 = CRAFT_PLAYER_TAB_LIST_HEADER.get(var1);
            } else {
               CRAFT_PLAYER_TAB_LIST_HEADER.set(var1, var2);
            }

            if (var3 == null) {
               var3 = CRAFT_PLAYER_TAB_LIST_FOOTER.get(var1);
            } else {
               CRAFT_PLAYER_TAB_LIST_FOOTER.set(var1, var3);
            }
         }

         Object var4;
         if (CLIENTBOUND_TAB_LIST_PACKET_CTOR != null) {
            var4 = this.create117Packet(var1, var2, var3);
         } else {
            var4 = (Object)CLIENTBOUND_TAB_LIST_PACKET_CTOR_PRE_1_17.invoke();
            CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER.invoke((Object)var4, (Object)(var2 == null ? this.createMessage(var1, Component.empty()) : var2));
            CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER.invoke((Object)var4, (Object)(var3 == null ? this.createMessage(var1, Component.empty()) : var3));
         }

         this.sendPacket(var1, var4);
      } catch (Throwable var5) {
         Knob.logError(var5, "Failed to send tab list header and footer to %s", var1);
      }
   }
}
