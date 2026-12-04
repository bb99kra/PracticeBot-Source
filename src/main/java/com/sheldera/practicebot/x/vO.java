/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vN;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.block.Block;

final class vO
extends Record {
    private final vN dDU;
    private final Block dDV;

    vO(vN vN2, Block block) {
        this.dDU = vN2;
        this.dDV = block;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vO.class, "action;block", "dDU", "dDV"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vO.class, "action;block", "dDU", "dDV"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vO.class, "action;block", "dDU", "dDV"}, this, object);
    }

    public vN Rm() {
        return this.dDU;
    }

    public Block JI() {
        return this.dDV;
    }
}

