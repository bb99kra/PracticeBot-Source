/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class tE
extends Record {
    private final Player dlh;
    private final Vector dli;

    tE(Player player, Vector vector) {
        this.dlh = player;
        this.dli = vector;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tE.class, "bot;position", "dlh", "dli"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tE.class, "bot;position", "dlh", "dli"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tE.class, "bot;position", "dlh", "dli"}, this, object);
    }

    public Player Nq() {
        return this.dlh;
    }

    public Vector Nr() {
        return this.dli;
    }
}

