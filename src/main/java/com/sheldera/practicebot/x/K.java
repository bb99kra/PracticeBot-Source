/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class K {
    private static final String ee = System.lineSeparator();
    private final StringBuilder ef = new StringBuilder();

    public void b(String string) {
        this.ef.append(string);
    }

    public void c(String string) {
        this.ef.append(string).append(ee);
    }

    public void aT() {
        this.ef.append(ee);
    }

    public String toString() {
        return this.ef.toString();
    }
}

