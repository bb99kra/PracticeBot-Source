/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tW;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.util.Vector;

public final class tU
extends Record {
    private final Vector dod;
    private final boolean doe;
    private final boolean dof;
    private final boolean dog;
    private final tW doh;

    public tU(Vector vector, boolean bl2, boolean bl3, boolean bl4, tW tW2) {
        Vector vector2 = vector = vector == null ? new Vector() : vector.clone().setY(0.0);
        if (vector.lengthSquared() > 1.0E-8) {
            vector.normalize();
        }
        this.dod = vector;
        this.doe = bl2;
        this.dof = bl3;
        this.dog = bl4;
        this.doh = tW2;
    }

    public tU(Vector vector, boolean bl2, boolean bl3, tW tW2) {
        this(vector, bl2, false, bl3, tW2);
    }

    public boolean NI() {
        return this.doh == tW.DIRECT;
    }

    public boolean NJ() {
        return this.dod.lengthSquared() > 1.0E-8;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tU.class, "direction;jump;controlledDrop;recovery;reason", "dod", "doe", "dof", "dog", "doh"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tU.class, "direction;jump;controlledDrop;recovery;reason", "dod", "doe", "dof", "dog", "doh"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tU.class, "direction;jump;controlledDrop;recovery;reason", "dod", "doe", "dof", "dog", "doh"}, this, object);
    }

    public Vector NK() {
        return this.dod;
    }

    public boolean NL() {
        return this.doe;
    }

    public boolean NM() {
        return this.dof;
    }

    public boolean NN() {
        return this.dog;
    }

    public tW NO() {
        return this.doh;
    }
}

