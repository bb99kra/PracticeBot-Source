package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$PacketFacet<V extends CommandSender> extends CraftBukkitFacet<V> implements Facet$Message<V, Object> {
   protected CraftBukkitFacet$PacketFacet() {
      super(CLASS_CRAFT_PLAYER);
   }

   public void sendPacket(@NotNull Player var1, @Nullable Object var2) {
      if (var2 != null) {
         try {
            CraftBukkitFacet.access$100()
               .invoke((Object)(Object)CraftBukkitFacet.access$000().invoke((Object)(Object)CRAFT_PLAYER_GET_HANDLE.invoke((Player)var1)), (Object)var2);
         } catch (Throwable var4) {
            Knob.logError(var4, "Failed to invoke CraftBukkit sendPacket: %s", var2);
         }
      }
   }

   public void sendMessage(@NotNull V var1, @Nullable Object var2) {
      this.sendPacket((Player)var1, var2);
   }

   @Nullable
   public Object createMessage(@NotNull V var1, @NotNull Component var2) {
      try {
         return MinecraftComponentSerializer.get().serialize(var2);
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to serialize net.minecraft.server IChatBaseComponent: %s", var2);
         return null;
      }
   }
}
