/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.og;
import com.sheldera.practicebot.x.ok;
import com.sheldera.practicebot.x.oo;
import com.sheldera.practicebot.x.os;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BooleanSupplier;
import org.bukkit.Location;

final class ol
extends Record {
    final String cvA;
    final Location cvB;
    final ok cvC;
    final oo cvD;
    final og cvE;
    final boolean cvF;
    final os cvG;
    final BooleanSupplier cvH;

    ol(String string, Location location, ok ok2, oo oo2, og og2, boolean bl2, os os2, BooleanSupplier booleanSupplier) {
        this.cvA = string;
        this.cvB = location;
        this.cvC = ok2;
        this.cvD = oo2;
        this.cvE = og2;
        this.cvF = bl2;
        this.cvG = os2;
        this.cvH = booleanSupplier;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ol.class, "npcName;spawnLocation;skinData;traitInitializer;afterSpawn;editorPreview;nameplate;spawnAllowed", "cvA", "cvB", "cvC", "cvD", "cvE", "cvF", "cvG", "cvH"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ol.class, "npcName;spawnLocation;skinData;traitInitializer;afterSpawn;editorPreview;nameplate;spawnAllowed", "cvA", "cvB", "cvC", "cvD", "cvE", "cvF", "cvG", "cvH"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ol.class, "npcName;spawnLocation;skinData;traitInitializer;afterSpawn;editorPreview;nameplate;spawnAllowed", "cvA", "cvB", "cvC", "cvD", "cvE", "cvF", "cvG", "cvH"}, this, object);
    }

    public String CL() {
        return this.cvA;
    }

    public Location spawnLocation() {
        return this.cvB;
    }

    public ok CM() {
        return this.cvC;
    }

    public oo CN() {
        return this.cvD;
    }

    public og CO() {
        return this.cvE;
    }

    public boolean CP() {
        return this.cvF;
    }

    public os CQ() {
        return this.cvG;
    }

    public BooleanSupplier CR() {
        return this.cvH;
    }
}

