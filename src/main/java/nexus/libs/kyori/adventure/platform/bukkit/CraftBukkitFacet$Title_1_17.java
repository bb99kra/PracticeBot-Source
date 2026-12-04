package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$Title_1_17 extends CraftBukkitFacet$PacketFacet<Player> implements Facet$Title<Player, Object, List<Object>, List<?>> {
   private static final Class<?> PACKET_SET_TITLE = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetTitleTextPacket");
   private static final Class<?> PACKET_SET_SUBTITLE = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetSubtitleTextPacket");
   private static final Class<?> PACKET_SET_TITLE_ANIMATION = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetTitlesAnimationPacket");
   private static final Class<?> PACKET_CLEAR_TITLES = MinecraftReflection.findMcClass("network.protocol.game.ClientboundClearTitlesPacket");
   private static final MethodHandle CONSTRUCTOR_SET_TITLE = MinecraftReflection.findConstructor(PACKET_SET_TITLE, CraftBukkitFacet.access$500());
   private static final MethodHandle CONSTRUCTOR_SET_SUBTITLE = MinecraftReflection.findConstructor(PACKET_SET_SUBTITLE, CraftBukkitFacet.access$500());
   private static final MethodHandle CONSTRUCTOR_SET_TITLE_ANIMATION = MinecraftReflection.findConstructor(
      PACKET_SET_TITLE_ANIMATION, int.class, int.class, int.class
   );
   private static final MethodHandle CONSTRUCTOR_CLEAR_TITLES = MinecraftReflection.findConstructor(PACKET_CLEAR_TITLES, boolean.class);

   @Override
   public boolean isSupported() {
      return super.isSupported()
         && CONSTRUCTOR_SET_TITLE != null
         && CONSTRUCTOR_SET_SUBTITLE != null
         && CONSTRUCTOR_SET_TITLE_ANIMATION != null
         && CONSTRUCTOR_CLEAR_TITLES != null;
   }

   @NotNull
   public List<Object> createTitleCollection() {
      return new ArrayList<>();
   }

   public void contributeTitle(@NotNull List<Object> var1, @NotNull Object var2) {
      try {
         var1.add((Object)CONSTRUCTOR_SET_TITLE.invoke((Object)var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke title packet constructor");
      }
   }

   public void contributeSubtitle(@NotNull List<Object> var1, @NotNull Object var2) {
      try {
         var1.add((Object)CONSTRUCTOR_SET_SUBTITLE.invoke((Object)var2));
      } catch (Throwable var4) {
         Knob.logError(var4, "Failed to invoke subtitle packet constructor");
      }
   }

   public void contributeTimes(@NotNull List<Object> var1, int var2, int var3, int var4) {
      try {
         var1.add((Object)CONSTRUCTOR_SET_TITLE_ANIMATION.invoke((int)var2, (int)var3, (int)var4));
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
         if (CONSTRUCTOR_CLEAR_TITLES != null) {
            this.sendPacket(var1, (Object)CONSTRUCTOR_CLEAR_TITLES.invoke((boolean)false));
         } else {
            var1.sendTitle("", "", -1, -1, -1);
         }
      } catch (Throwable var3) {
         Knob.logError(var3, "Failed to clear title");
      }
   }

   public void resetTitle(@NotNull Player var1) {
      try {
         if (CONSTRUCTOR_CLEAR_TITLES != null) {
            this.sendPacket(var1, (Object)CONSTRUCTOR_CLEAR_TITLES.invoke((boolean)true));
         } else {
            var1.resetTitle();
         }
      } catch (Throwable var3) {
         Knob.logError(var3, "Failed to clear title");
      }
   }
}
