/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;

public interface SchedulerAdapter {
    default public void a(Entity entity, Runnable runnable) {
        if (this.i(entity)) {
            runnable.run();
        } else {
            this.b(entity, runnable);
        }
    }

    default public void a(Location location, Runnable runnable) {
        if (this.k(location)) {
            runnable.run();
        } else {
            this.b(location, runnable);
        }
    }

    public boolean e(Block var1);

    public boolean i(Entity var1);

    public boolean k(Location var1);

    public boolean b(World var1, int var2, int var3);

    public SchedulerTask b(Entity var1, Runnable var2);

    default public SchedulerTask a(Entity entity, Runnable runnable, Runnable runnable2) {
        return this.b(entity, runnable);
    }

    public SchedulerTask a(Entity var1, Runnable var2, long var3);

    public SchedulerTask a(Entity var1, Runnable var2, long var3, long var5);

    default public SchedulerTask a(Entity entity, Runnable runnable, Runnable runnable2, long l2, long l3) {
        return this.a(entity, runnable, l2, l3);
    }

    public SchedulerTask b(Location var1, Runnable var2);

    public SchedulerTask a(World var1, int var2, int var3, Runnable var4);

    public SchedulerTask a(Location var1, Runnable var2, long var3);

    public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5);

    public SchedulerTask a(Location var1, Runnable var2, long var3, long var5);

    public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5, long var7);

    public SchedulerTask i(Runnable var1);

    public SchedulerTask j(Runnable var1);

    public SchedulerTask a(Runnable var1, long var2);

    public SchedulerTask b(Runnable var1, long var2);

    public SchedulerTask a(Runnable var1, long var2, long var4);

    public SchedulerTask b(Runnable var1, long var2, long var4);
}

