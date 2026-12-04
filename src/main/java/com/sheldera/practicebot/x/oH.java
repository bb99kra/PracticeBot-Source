/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oE;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.util.Vector;

final class oH
extends Record {
    private final Vector cyD;
    private final double cyE;

    oH(Vector vector, double d2) {
        vector = vector.clone().setY(0.0).normalize();
        d2 = oE.d(d2, 0.8, 2.25);
        this.cyD = vector;
        this.cyE = d2;
    }

    public Vector Dp() {
        return this.cyD.clone();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oH.class, "lane;leadBlocks", "cyD", "cyE"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oH.class, "lane;leadBlocks", "cyD", "cyE"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oH.class, "lane;leadBlocks", "cyD", "cyE"}, this, object);
    }

    public double Dq() {
        return this.cyE;
    }
}

