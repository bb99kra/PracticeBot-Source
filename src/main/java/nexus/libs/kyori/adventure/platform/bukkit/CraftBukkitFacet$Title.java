package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$Title extends CraftBukkitFacet$PacketFacet<Player> implements Facet$Title<Player, Object, List<Object>, List<?>> {
   @Override
   public boolean isSupported() {
      return super.isSupported() && CraftBukkitFacet.access$700() != null && CraftBukkitFacet.access$1200() != null;
   }

   @NotNull
   public List<Object> createTitleCollection() {
      return new ArrayList<>();
   }

   public void contributeTitle(@NotNull List<Object> var1, @NotNull Object var2) {
      try {
         var1.add((Object)CraftBukkitFacet.access$700().invoke((Object)CraftBukkitFacet.access$1300(), (Object)var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke title packet constructor");
      }
   }

   public void contributeSubtitle(@NotNull List<Object> var1, @NotNull Object var2) {
      try {
         var1.add((Object)CraftBukkitFacet.access$700().invoke((Object)CraftBukkitFacet.access$1400(), (Object)var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke subtitle packet constructor");
      }
   }

   public void contributeTimes(@NotNull List<Object> var1, int var2, int var3, int var4) {
      try {
         var1.add((Object)CraftBukkitFacet.access$1200().invoke((int)var2, (int)var3, (int)var4));
      } catch (Throwable var6) {
         Knob.logError(var6, "Failed to invoke title animations packet constructor");
      }
   }

   @Nullable
   public List<?> completeTitle(@NotNull List<Object> var1) {
      return var1;
   }

   public void showTitle(@NotNull Player var1, @NotNull List<?> var2) {
      for (Object var4 : var2) {
         this.sendMessage(var1, var4);
      }
   }

   public void clearTitle(@NotNull Player var1) {
      try {
         if (CraftBukkitFacet.access$1500() != null) {
            this.sendPacket(var1, (Object)CraftBukkitFacet.access$700().invoke((Object)CraftBukkitFacet.access$1500(), (Void)null));
         } else {
            var1.sendTitle("", "", -1, -1, -1);
         }
      } catch (Throwable var3) {
         Knob.logError(var3, "Failed to clear title");
      }
   }

   public void resetTitle(@NotNull Player var1) {
      try {
         if (CraftBukkitFacet.access$1600() != null) {
            this.sendPacket(var1, (Object)CraftBukkitFacet.access$700().invoke((Object)CraftBukkitFacet.access$1600(), (Void)null));
         } else {
            var1.resetTitle();
         }
      } catch (Throwable var3) {
         Knob.logError(var3, "Failed to clear title");
      }
   }
}
