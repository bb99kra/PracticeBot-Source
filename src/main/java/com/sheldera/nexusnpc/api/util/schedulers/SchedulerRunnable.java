/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable$FoliaSchedulerRunnableImpl;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable$SpigotSchedulerRunnableImpl;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class SchedulerRunnable
implements Runnable {
    private SchedulerTask QF;
    private static final /* synthetic */ String aNY;

    public void cancel() {
        this.oM();
        this.QF.cancel();
    }

    private void oM() {
        if (this.QF == null) {
            throw new IllegalStateException(aNY);
        }
    }

    public SchedulerTask oN() {
        this.oM();
        return this.QF;
    }

    public int oO() {
        this.oM();
        return this.QF.oP().hashCode();
    }

    public boolean isCancelled() {
        this.oM();
        return this.QF.isCancelled();
    }

    @Override
    public abstract void run();

    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, entity, runnable) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, entity, runnable);
    }

    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, entity, runnable, l2) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, entity, runnable, l2);
    }

    public SchedulerTask a(Plugin plugin, Entity entity, Runnable runnable, long l2, long l3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, entity, runnable, l2, l3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, entity, runnable, l2, l3);
    }

    public SchedulerTask a(Plugin plugin, Location location) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, location) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, location);
    }

    public SchedulerTask a(Plugin plugin, World world, int n2, int n3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, world, n2, n3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, world, n2, n3);
    }

    public SchedulerTask a(Plugin plugin, Location location, long l2) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, location, l2) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, location, l2);
    }

    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, world, n2, n3, l2) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, world, n2, n3, l2);
    }

    public SchedulerTask a(Plugin plugin, Location location, long l2, long l3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, location, l2, l3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, location, l2, l3);
    }

    public SchedulerTask a(Plugin plugin, World world, int n2, int n3, long l2, long l3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, world, n2, n3, l2, l3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, world, n2, n3, l2, l3);
    }

    public SchedulerTask b(Plugin plugin) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(plugin) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(plugin);
    }

    public SchedulerTask c(Plugin plugin) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).c(plugin) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).c(plugin);
    }

    public SchedulerTask a(Plugin plugin, long l2) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, l2) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, l2);
    }

    public SchedulerTask b(Plugin plugin, long l2) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(plugin, l2) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(plugin, l2);
    }

    public SchedulerTask a(Plugin plugin, long l2, long l3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(plugin, l2, l3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(plugin, l2, l3);
    }

    public SchedulerTask b(Plugin plugin, long l2, long l3) {
        return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(plugin, l2, l3) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(plugin, l2, l3);
    }

    protected SchedulerTask a(SchedulerTask schedulerTask) {
        this.QF = schedulerTask;
        return schedulerTask;
    }

    static {
        aNY = nL.h("rECC3S4BOi7IZZbyXpv+gjaeE7GgkQ==", -2045287129);
    }
}

