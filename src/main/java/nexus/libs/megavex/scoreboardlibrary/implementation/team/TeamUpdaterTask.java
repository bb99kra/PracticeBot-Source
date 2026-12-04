/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.Iterator;
import java.util.logging.Level;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerImpl;
import org.jetbrains.annotations.NotNull;

public final class TeamUpdaterTask
implements Runnable {
    private final ScoreboardLibraryImpl scoreboardLibrary;
    private final RunningTask task;
    private final Object lock = new Object();

    public TeamUpdaterTask(@NotNull ScoreboardLibraryImpl scoreboardLibraryImpl) {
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
            Iterator<TeamManagerImpl> iterator = this.scoreboardLibrary.teamManagers().iterator();
            while (iterator.hasNext()) {
                boolean bl2;
                TeamManagerImpl teamManagerImpl = iterator.next();
                try {
                    bl2 = teamManagerImpl.tick();
                }
                catch (Exception exception) {
                    this.scoreboardLibrary.plugin().getLogger().log(Level.WARNING, "an error occurred while updating a TeamManager instance", exception);
                    continue;
                }
                if (bl2) continue;
                iterator.remove();
            }
        }
    }
}

