package nexus.libs.megavex.scoreboardlibrary.api;

import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import nexus.libs.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.apache.commons.lang.RandomStringUtils;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface ScoreboardLibrary {
   @NotNull
   static ScoreboardLibrary loadScoreboardLibrary(@NotNull Plugin var0) {
      Class var1;
      try {
         var1 = Class.forName("nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl");
      } catch (ClassNotFoundException var4) {
         throw new IllegalStateException("scoreboard-library implementation is not shaded into the classpath");
      }

      try {
         return (ScoreboardLibrary)var1.getDeclaredConstructor(Plugin.class).newInstance(var0);
      } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | InstantiationException var5) {
         if (var5 instanceof InvocationTargetException) {
            Throwable var3 = ((InvocationTargetException)var5).getTargetException();
            if (var3 instanceof NoPacketAdapterAvailableException) {
               throw (NoPacketAdapterAvailableException)var3;
            }
         }

         throw new RuntimeException("failed to load scoreboard-library implementation", var5);
      }
   }

   @NotNull
   default Sidebar createSidebar() {
      return this.createSidebar(15);
   }

   @NotNull
   default Sidebar createSidebar(int var1) {
      return this.createSidebar(var1, null);
   }

   @NotNull
   default Sidebar createSidebar(int var1, @Nullable Locale var2) {
      return this.createSidebar(var1, var2, RandomStringUtils.randomAlphanumeric(16));
   }

   @NotNull
   Sidebar createSidebar(int var1, @Nullable Locale var2, @NotNull String var3);

   @NotNull
   TeamManager createTeamManager();

   @NotNull
   ObjectiveManager createObjectiveManager();

   void close();

   boolean closed();
}
