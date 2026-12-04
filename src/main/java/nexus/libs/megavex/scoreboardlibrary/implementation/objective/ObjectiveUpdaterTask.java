package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import java.util.Iterator;
import java.util.logging.Level;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveUpdaterTask implements Runnable {
   private final ScoreboardLibraryImpl scoreboardLibrary;
   private final RunningTask task;
   private final Object lock = new Object();

   public ObjectiveUpdaterTask(@NotNull ScoreboardLibraryImpl var1) {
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
         Iterator var2 = this.scoreboardLibrary.objectiveManagers().iterator();

         while (var2.hasNext()) {
            ObjectiveManagerImpl var3 = (ObjectiveManagerImpl)var2.next();

            boolean var4;
            try {
               var4 = var3.tick();
            } catch (Exception var7) {
               this.scoreboardLibrary.plugin().getLogger().log(Level.WARNING, "an error occurred while updating an ObjectiveManager instance", (Throwable)var7);
               continue;
            }

            if (!var4) {
               var2.remove();
            }
         }
      }
   }
}
