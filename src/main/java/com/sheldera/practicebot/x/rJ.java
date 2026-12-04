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

public final class rJ
extends Record {
    private final Block cRI;
    private final Block cRJ;
    private final double cRK;
    private final String cRL;
    private final boolean cRM;

    public rJ(Block block, Block block2, double d2, String string, boolean bl2) {
        this.cRI = block;
        this.cRJ = block2;
        this.cRK = d2;
        this.cRL = string;
        this.cRM = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{rJ.class, "candidate;rejectedCandidate;bestScore;failureReason;selfDamageUnsafe", "cRI", "cRJ", "cRK", "cRL", "cRM"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{rJ.class, "candidate;rejectedCandidate;bestScore;failureReason;selfDamageUnsafe", "cRI", "cRJ", "cRK", "cRL", "cRM"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{rJ.class, "candidate;rejectedCandidate;bestScore;failureReason;selfDamageUnsafe", "cRI", "cRJ", "cRK", "cRL", "cRM"}, this, object);
    }

    public Block JE() {
        return this.cRI;
    }

    public Block JF() {
        return this.cRJ;
    }

    public double JG() {
        return this.cRK;
    }

    public String JH() {
        return this.cRL;
    }

    public boolean JD() {
        return this.cRM;
    }
}

