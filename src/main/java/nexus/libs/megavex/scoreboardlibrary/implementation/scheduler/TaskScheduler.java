/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.scheduler;

import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.BukkitTaskScheduler;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.FoliaTaskScheduler;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public interface TaskScheduler {
    @NotNull
    public static TaskScheduler create(@NotNull Plugin plugin) {
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            return new FoliaTaskScheduler(plugin);
        }
        catch (ClassNotFoundException classNotFoundException) {
            return new BukkitTaskScheduler(plugin);
        }
    }

    @NotNull
    public RunningTask runEveryTick(@NotNull Runnable var1);

    public void runNextTick(@NotNull Runnable var1);
}

