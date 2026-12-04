/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.kN;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;

public class kF
implements kN {
    @Persist
    private int delay = 0;
    private static final /* synthetic */ String bxT;

    public kF() {
    }

    public kF(int n2) {
        this.delay = n2;
    }

    @Override
    public String fM() {
        return String.format(bxT, this.delay);
    }

    public int sk() {
        return this.delay;
    }

    @Override
    public void g(NPC nPC, Location location) {
    }

    static {
        bxT = nL.h("fR3SIOuulch6wHkrYeJfj76Bc37A4vGmwRY=", -1343409768);
    }
}

