package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.Iterator;
import java.util.logging.Level;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import org.jetbrains.annotations.NotNull;

public final class TeamUpdaterTask implements Runnable {
   private final ScoreboardLibraryImpl scoreboardLibrary;
   private final RunningTask task;
   private final Object lock = new Object();

   public TeamUpdaterTask(@NotNull ScoreboardLibraryImpl var1) {
      this.scoreboardLibrary = var1;
      this.task = var1.taskScheduler().runEveryTick(this);
   }

   @NotNull
   public RunningTask task() {
      return this.task;
   }

   @NotNull
   public Object lock() {
      return this.lock;
   }

   @Override
   public void run() {
      synchronized (this.lock) {
         Iterator var2 = this.scoreboardLibrary.teamManagers().iterator();

         while (var2.hasNext()) {
            TeamManagerImpl var3 = (TeamManagerImpl)var2.next();

            boolean var4;
            try {
               var4 = var3.tick();
            } catch (Exception var7) {
               this.scoreboardLibrary.plugin().getLogger().log(Level.WARNING, "an error occurred while updating a TeamManager instance", (Throwable)var7);
               continue;
            }

            if (!var4) {
               var2.remove();
            }
         }
      }
   }
}
