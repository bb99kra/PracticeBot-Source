/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import org.bukkit.util.Vector;

public interface ht {
    public CancelReason getCancelReason();

    public Iterable<Vector> getPath();

    public void stop();

    public boolean update();
}

