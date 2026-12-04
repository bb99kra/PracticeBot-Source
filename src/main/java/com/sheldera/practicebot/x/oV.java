/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.AbstractArrow
 *  org.bukkit.entity.minecart.ExplosiveMinecart
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.minecart.ExplosiveMinecart;

final class oV
extends Record {
    private final List<ExplosiveMinecart> cCP;
    private final List<AbstractArrow> cCQ;

    oV(List<ExplosiveMinecart> list, List<AbstractArrow> list2) {
        this.cCP = list;
        this.cCQ = list2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oV.class, "carts;arrows", "cCP", "cCQ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oV.class, "carts;arrows", "cCP", "cCQ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oV.class, "carts;arrows", "cCP", "cCQ"}, this, object);
    }

    public List<ExplosiveMinecart> Ea() {
        return this.cCP;
    }

    public List<AbstractArrow> Eb() {
        return this.cCQ;
    }
}

