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

public class kH
implements kN {
    @Persist
    private float speed = 1.0f;
    private static final /* synthetic */ String bxX;

    public kH() {
    }

    public kH(float f2) {
        this.speed = f2;
    }

    @Override
    public String fM() {
        return String.format(bxX, Float.valueOf(this.speed));
    }

    public float sw() {
        return this.speed;
    }

    @Override
    public void g(NPC nPC, Location location) {
        nPC.jn().iI().g(this.speed);
    }

    static {
        bxX = nL.h("1PAzjb/G2tiPUqqf06kENJZghKZVOQ==", 856430487);
    }
}

