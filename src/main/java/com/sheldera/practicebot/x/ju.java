/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scoreboard.Team$OptionStatus
 */
package com.sheldera.practicebot.x;

import org.bukkit.scoreboard.Team;

public interface ju<P> {
    public Team.OptionStatus getBukkitValue();

    public P getFoliaValue();

    public static <E extends ju<?>> E a(E[] EArray, Team.OptionStatus optionStatus) {
        for (E e2 : EArray) {
            if (e2.getBukkitValue() != optionStatus) continue;
            return e2;
        }
        return EArray[0];
    }

    public static <E extends ju<P>, P> E a(E[] EArray, P p2) {
        for (E e2 : EArray) {
            if (!e2.getFoliaValue().equals(p2)) continue;
            return e2;
        }
        return EArray[0];
    }
}

