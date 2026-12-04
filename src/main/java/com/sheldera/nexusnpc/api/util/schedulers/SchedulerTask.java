/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.util.schedulers;

import org.bukkit.plugin.Plugin;

public interface SchedulerTask {
    public void cancel();

    public Object oP();

    public Plugin im();

    public boolean isCancelled();

    public boolean oQ();
}

