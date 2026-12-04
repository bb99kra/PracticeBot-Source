/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.objective;

import java.util.Iterator;
import java.util.logging.Level;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.objective.ObjectiveManagerImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveUpdaterTask
implements Runnable {
    private final ScoreboardLibraryImpl scoreboardLibrary;
    private final RunningTask task;
    private final Object lock = new Object();

    public ObjectiveUpdaterTask(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl) {
        this.scoreboardLibrary = scoreboardLibraryImpl;
        this.task = scoreboardLibraryImpl.taskScheduler().runEveryTick(this);
    }

    @NotNull
    public RunningTask task() {
        return this.task;
    }

    @NotNull
    public Object lock() {
        return this.lock;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        Object object = this.lock;
        synchronized (object) {
            Iterator<ObjectiveManagerImpl> iterator = this.scoreboardLibrary.objectiveManagers().iterator();
            while (iterator.hasNext()) {
                boolean bl2;
                ObjectiveManagerImpl objectiveManagerImpl = iterator.next();
                try {
                    bl2 = objectiveManagerImpl.tick();
                }
                catch (Exception exception) {
                    this.scoreboardLibrary.plugin().getLogger().log(Level.WARNING, "an error occurred while updating an ObjectiveManager instance", exception);
                    continue;
                }
                if (bl2) continue;
                iterator.remove();
            }
        }
    }
}

