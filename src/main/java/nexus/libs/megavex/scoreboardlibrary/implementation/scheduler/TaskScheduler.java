package nexus.libs.megavex.scoreboardlibrary.implementation.scheduler;

import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public interface TaskScheduler {
   @NotNull
   static TaskScheduler create(@NotNull Plugin var0) {
      try {
         Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
         return new FoliaTaskScheduler(var0);
      } catch (ClassNotFoundException var2) {
         return new BukkitTaskScheduler(var0);
      }
   }

   @NotNull
   RunningTask runEveryTick(@NotNull Runnable var1);

   void runNextTick(@NotNull Runnable var1);
}
