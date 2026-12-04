package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line;

import java.util.Collections;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LineRenderingStrategy;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class LocaleLineHandler {
   private final AbstractSidebar sidebar;
   private final Locale locale;
   private final SidebarLineHandler[] lineHandlers;

   public LocaleLineHandler(@NotNull AbstractSidebar var1, @NotNull Locale var2) {
      this.sidebar = var1;
      this.locale = var2;
      this.lineHandlers = new SidebarLineHandler[LineRenderingStrategy.values().length];
   }

   @NotNull
   public AbstractSidebar sidebar() {
      return this.sidebar;
   }

   @NotNull
   public Locale locale() {
      return this.locale;
   }

   public boolean hasPlayers() {
      for (SidebarLineHandler var4 : this.lineHandlers) {
         if (var4 != null && !var4.players().isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public void addPlayer(@NotNull Player var1) {
      LineRenderingStrategy var2 = this.sidebar.scoreboardLibrary().packetAdapter().lineRenderingStrategy(var1);
      this.lineHandler(var2).players().add(var1);
   }

   public void removePlayer(@NotNull Player var1) {
      for (SidebarLineHandler var5 : this.lineHandlers) {
         if (var5 != null && var5.players().remove(var1)) {
            return;
         }
      }
   }

   @NotNull
   public SidebarLineHandler lineHandler(@NotNull LineRenderingStrategy var1) {
      SidebarLineHandler var2 = this.lineHandlers[var1.ordinal()];
      if (var2 == null) {
         var2 = this.lineHandlers[var1.ordinal()] = new SidebarLineHandler(var1, this);
      }

      return var2;
   }

   public void updateScoreFormat(int var1) {
      SidebarLineHandler var2 = this.lineHandlers[LineRenderingStrategy.MODERN.ordinal()];
      if (var2 != null) {
         var2.updateScore(var1);
      }
   }

   public void updateLine(int var1, Component var2) {
      for (SidebarLineHandler var6 : this.lineHandlers) {
         if (var6 != null) {
            var6.setLine(var1, var2);
         }
      }
   }

   public void updateScores() {
      for (SidebarLineHandler var4 : this.lineHandlers) {
         if (var4 != null) {
            var4.updateScores();
         }
      }
   }

   public void show(Player var1) {
      for (SidebarLineHandler var5 : this.lineHandlers) {
         if (var5 != null && var5.players().contains(var1)) {
            var5.show(Collections.singleton(var1));
            return;
         }
      }
   }

   public void hide(Player var1) {
      for (SidebarLineHandler var5 : this.lineHandlers) {
         if (var5 != null && var5.players().contains(var1)) {
            var5.hide(Collections.singleton(var1));
            return;
         }
      }
   }

   public void hide() {
      for (SidebarLineHandler var4 : this.lineHandlers) {
         if (var4 != null) {
            var4.hide(var4.players());
         }
      }
   }
}
