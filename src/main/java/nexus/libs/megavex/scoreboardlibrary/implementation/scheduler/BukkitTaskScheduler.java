/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitTask
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.scheduler;

import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.RunningTask;
import nexus.libs.megavex.scoreboardlibrary.implementation.scheduler.TaskScheduler;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

final class BukkitTaskScheduler
implements TaskScheduler {
    private final Plugin plugin;

    public BukkitTaskScheduler(@NotNull Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    @NotNull
    public RunningTask runEveryTick(@NotNull Runnable runnable) {
        BukkitTask bukkitTask = this.plugin.getServer().getScheduler().runTaskTimerAsynchronously(this.plugin, runnable, 1L, 1L);
        return () -> ((BukkitTask)bukkitTask).cancel();
    }

    @Override
    public void runNextTick(@NotNull Runnable runnable) {
        this.plugin.getServer().getScheduler().runTaskLaterAsynchronously(this.plugin, runnable, 1L);
    }
}

