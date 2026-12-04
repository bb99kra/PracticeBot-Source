/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.util.Vector;

final class oI
extends Record {
    private final boolean cyF;
    private final Vector cyG;
    private final boolean cyH;
    private final int cyI;

    oI(boolean bl2, Vector vector, boolean bl3, int n2) {
        this.cyF = bl2;
        this.cyG = vector;
        this.cyH = bl3;
        this.cyI = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oI.class, "trapped;escapeDirection;requiresJump;surroundingWalls", "cyF", "cyG", "cyH", "cyI"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oI.class, "trapped;escapeDirection;requiresJump;surroundingWalls", "cyF", "cyG", "cyH", "cyI"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oI.class, "trapped;escapeDirection;requiresJump;surroundingWalls", "cyF", "cyG", "cyH", "cyI"}, this, object);
    }

    public boolean Dr() {
        return this.cyF;
    }

    public Vector Ds() {
        return this.cyG;
    }

    public boolean Dt() {
        return this.cyH;
    }

    public int Du() {
        return this.cyI;
    }
}

