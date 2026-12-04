package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale.LegacyLocaleLine;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale.LocaleLine;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale.ModernLocaleLine;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale.PostModernLocaleLine;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class SidebarLineHandler {
   private final LineRenderingStrategy strategy;
   private final LocaleLineHandler localeLineHandler;
   private final Set<Player> players = new HashSet<>(1);
   private final LocaleLine[] lines;

   public SidebarLineHandler(@NotNull LineRenderingStrategy var1, @NotNull LocaleLineHandler var2) {
      this.strategy = var1;
      this.localeLineHandler = var2;
      this.lines = new LocaleLine[var2.sidebar().maxLines()];

      for (GlobalLineInfo var6 : var2.sidebar().lines()) {
         if (var6 != null) {
            Component var7 = var6.value();
            if (var7 != null) {
               this.setLine(var6.line(), GlobalTranslator.render(var7, var2.locale()));
            }
         }
      }
   }

   @NotNull
   public LocaleLineHandler localeLineHandler() {
      return this.localeLineHandler;
   }

   @NotNull
   public Set<Player> players() {
      return this.players;
   }

   public void updateScores() {
      for (LocaleLine var4 : this.lines) {
         if (var4 != null && var4.info().updateScore()) {
            var4.sendScore(this.players);
         }
      }
   }

   public void updateScore(int var1) {
      LocaleLine var2 = this.lines[var1];
      if (var2 != null) {
         var2.sendScore(this.players);
      }
   }

   public void setLine(int var1, Component var2) {
      LocaleLine var3 = this.lines[var1];
      if (var2 != null || var3 != null) {
         boolean var4 = false;
         if (var3 == null) {
            this.lines[var1] = var3 = this.createLine(this.strategy, this.localeLineHandler.sidebar().lines()[var1]);
            var4 = true;
         }

         if (var2 == null) {
            this.lines[var1] = null;
         } else {
            var3.value(var2);
         }

         if (var2 == null) {
            var3.hide(this.players);
         } else if (var4) {
            var3.resetOldPlayer();
            var3.show(this.players);
         } else {
            var3.updateTeam();
         }
      }
   }

   public void show(Collection<Player> var1) {
      for (LocaleLine var5 : this.lines) {
         if (var5 != null) {
            var5.show(var1);
         }
      }
   }

   public void hide(Collection<Player> var1) {
      for (LocaleLine var5 : this.lines) {
         if (var5 != null) {
            var5.hide(var1);
         }
      }
   }

   @NotNull
   private LocaleLine createLine(@NotNull LineRenderingStrategy var1, @NotNull GlobalLineInfo var2) {
      switch (var1) {
         case LEGACY:
            return new LegacyLocaleLine(var2, this);
         case MODERN:
            return new ModernLocaleLine(var2, this);
         case POST_MODERN:
            return new PostModernLocaleLine(var2, this);
         default:
            throw new IllegalArgumentException();
      }
   }
}
