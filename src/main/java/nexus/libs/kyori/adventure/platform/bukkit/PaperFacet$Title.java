package nexus.libs.kyori.adventure.platform.bukkit;

import com.destroystokyo.paper.Title;
import com.destroystokyo.paper.Title.Builder;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class PaperFacet$Title extends SpigotFacet$Message<Player> implements Facet$Title<Player, BaseComponent[], Builder, Title> {
   private static final boolean SUPPORTED = MinecraftReflection.hasClass("com.destroystokyo.paper.Title");

   protected PaperFacet$Title() {
      super(Player.class);
   }

   @Override
   public boolean isSupported() {
      return super.isSupported() && SUPPORTED;
   }

   public Builder createTitleCollection() {
      return Title.builder();
   }

   public void contributeTitle(Builder var1, BaseComponent[] var2) {
      var1.title(var2);
   }

   public void contributeSubtitle(Builder var1, BaseComponent[] var2) {
      var1.subtitle(var2);
   }

   public void contributeTimes(Builder var1, int var2, int var3, int var4) {
      if (var2 > -1) {
         var1.fadeIn(var2);
      }

      if (var3 > -1) {
         var1.stay(var3);
      }

      if (var4 > -1) {
         var1.fadeOut(var4);
      }
   }

   @Nullable
   public Title completeTitle(Builder var1) {
      return var1.build();
   }

   public void showTitle(@NotNull Player var1, Title var2) {
      var1.sendTitle(var2);
   }

   public void clearTitle(@NotNull Player var1) {
      var1.hideTitle();
   }

   public void resetTitle(@NotNull Player var1) {
      var1.resetTitle();
   }
}
