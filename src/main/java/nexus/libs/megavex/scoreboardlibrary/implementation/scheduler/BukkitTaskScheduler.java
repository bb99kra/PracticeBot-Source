package nexus.libs.megavex.scoreboardlibrary.implementation.scheduler;

import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

final class BukkitTaskScheduler implements TaskScheduler {
   private final Plugin plugin;

   public BukkitTaskScheduler(@NotNull Plugin var1) {
      this.plugin = var1;
   }

   @NotNull
   @Override
   public RunningTask runEveryTick(@NotNull Runnable var1) {
      BukkitTask var2 = this.plugin.getServer().getScheduler().runTaskTimerAsynchronously(this.plugin, var1, 1L, 1L);
      return var2::cancel;
   }

   @Override
   public void runNextTick(@NotNull Runnable var1) {
      this.plugin.getServer().getScheduler().runTaskLaterAsynchronously(this.plugin, var1, 1L);
   }
}
