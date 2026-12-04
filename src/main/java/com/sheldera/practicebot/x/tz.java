/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.ud;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.entity.Player;

final class tz
extends Record {
    private final ud dkQ;
    private final nM dkR;
    private final Player dkS;

    tz(ud ud2, nM nM2, Player player) {
        this.dkQ = ud2;
        this.dkR = nM2;
        this.dkS = player;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tz.class, "npc;trait;player", "dkQ", "dkR", "dkS"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tz.class, "npc;trait;player", "dkQ", "dkR", "dkS"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tz.class, "npc;trait;player", "dkQ", "dkR", "dkS"}, this, object);
    }

    public ud Hn() {
        return this.dkQ;
    }

    public nM Nn() {
        return this.dkR;
    }

    public Player player() {
        return this.dkS;
    }
}

