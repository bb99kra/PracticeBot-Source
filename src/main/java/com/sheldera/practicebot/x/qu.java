/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class qu
extends Record {
    private final String cJl;
    private final String cJm;
    private final String cJn;
    private final UUID cJo;
    private final UUID cJp;
    private final double cJq;
    private final double cJr;
    private final String cJs;
    private final double cJt;
    private final double cJu;
    private final double cJv;
    private final String cJw;
    private final boolean cJx;

    qu(String string, String string2, String string3, UUID uUID, UUID uUID2, double d2, double d3, String string4, double d4, double d5, double d6, String string5, boolean bl2) {
        this.cJl = string;
        this.cJm = string2;
        this.cJn = string3;
        this.cJo = uUID;
        this.cJp = uUID2;
        this.cJq = d2;
        this.cJr = d3;
        this.cJs = string4;
        this.cJt = d4;
        this.cJu = d5;
        this.cJv = d6;
        this.cJw = string5;
        this.cJx = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qu.class, "label;type;template;owner;target;health;maxHealth;world;x;y;z;state;frozen", "cJl", "cJm", "cJn", "cJo", "cJp", "cJq", "cJr", "cJs", "cJt", "cJu", "cJv", "cJw", "cJx"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qu.class, "label;type;template;owner;target;health;maxHealth;world;x;y;z;state;frozen", "cJl", "cJm", "cJn", "cJo", "cJp", "cJq", "cJr", "cJs", "cJt", "cJu", "cJv", "cJw", "cJx"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qu.class, "label;type;template;owner;target;health;maxHealth;world;x;y;z;state;frozen", "cJl", "cJm", "cJn", "cJo", "cJp", "cJq", "cJr", "cJs", "cJt", "cJu", "cJv", "cJw", "cJx"}, this, object);
    }

    public String GD() {
        return this.cJl;
    }

    public String fX() {
        return this.cJm;
    }

    public String GF() {
        return this.cJn;
    }

    public UUID GT() {
        return this.cJo;
    }

    public UUID GI() {
        return this.cJp;
    }

    public double En() {
        return this.cJq;
    }

    public double GU() {
        return this.cJr;
    }

    public String GV() {
        return this.cJs;
    }

    public double x() {
        return this.cJt;
    }

    public double y() {
        return this.cJu;
    }

    public double z() {
        return this.cJv;
    }

    public String GE() {
        return this.cJw;
    }

    public boolean frozen() {
        return this.cJx;
    }
}

