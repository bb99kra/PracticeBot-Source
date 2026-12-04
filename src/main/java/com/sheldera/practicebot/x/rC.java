/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.block.Block;

final class rC
extends Record {
    private final boolean cQx;
    private final String cQy;
    private final Block cQz;

    private rC(boolean bl2, String string, Block block) {
        this.cQx = bl2;
        this.cQy = string;
        this.cQz = block;
    }

    static rC dW(String string) {
        return new rC(false, string, null);
    }

    static rC a(String string, Block block) {
        return new rC(true, string, block);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rC.class, "value;reason;base", "cQx", "cQy", "cQz"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rC.class, "value;reason;base", "cQx", "cQy", "cQz"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rC.class, "value;reason;base", "cQx", "cQy", "cQz"}, this, object);
    }

    public boolean Jl() {
        return this.cQx;
    }

    public String hk() {
        return this.cQy;
    }

    public Block Jk() {
        return this.cQz;
    }
}

