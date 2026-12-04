package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class PaperFacet$TabList extends CraftBukkitFacet$TabList {
   private static final boolean SUPPORTED = MinecraftReflection.hasField(CLASS_CRAFT_PLAYER, PaperFacet.NATIVE_COMPONENT_CLASS, "playerListHeader")
      && MinecraftReflection.hasField(CLASS_CRAFT_PLAYER, PaperFacet.NATIVE_COMPONENT_CLASS, "playerListFooter");
   private static final MethodHandle NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD_BOUND = createBoundNativeDeserializeMethodHandle();

   @Nullable
   private static MethodHandle createBoundNativeDeserializeMethodHandle() {
      if (SUPPORTED) {
         try {
            return PaperFacet.access$100().bindTo((Object)PaperFacet.access$000().invoke());
         } catch (Throwable var1) {
            Knob.logError(var1, "Failed to access native GsonComponentSerializer");
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean isSupported() {
      return SUPPORTED
         && super.isSupported()
         && (CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER != null && CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER != null || PaperFacet.access$200() != null);
   }

   @Override
   protected Object create117Packet(Player var1, @Nullable Object var2, @Nullable Object var3) {
      if (CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER == null && CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER == null) {
         return (Object)CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke(
            (Object)(Object)PaperFacet.access$200().invoke((Object)(var2 == null ? this.createMessage(var1, Component.empty()) : var2)),
            (Object)(Object)PaperFacet.access$200().invoke((Object)(var3 == null ? this.createMessage(var1, Component.empty()) : var3))
         );
      } else {
         Object var4 = (Object)CLIENTBOUND_TAB_LIST_PACKET_CTOR.invoke((Void)null, (Void)null);
         CLIENTBOUND_TAB_LIST_PACKET_SET_HEADER.invoke((Object)var4, (Object)(var2 == null ? this.createMessage(var1, Component.empty()) : var2));
         CLIENTBOUND_TAB_LIST_PACKET_SET_FOOTER.invoke((Object)var4, (Object)(var3 == null ? this.createMessage(var1, Component.empty()) : var3));
         return var4;
      }
   }

   @Nullable
   public Object createMessage(@NotNull Player var1, @NotNull Component var2) {
      try {
         return (Object)NATIVE_GSON_COMPONENT_SERIALIZER_DESERIALIZE_METHOD_BOUND.invoke((String)GsonComponentSerializer.gson().serialize(var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to create native Component message");
         return null;
      }
   }
}
