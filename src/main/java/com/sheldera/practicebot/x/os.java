/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class os
extends Record {
    private final String cwz;
    private final String cwA;
    private final String suffix;
    private final String cwB;
    private final boolean cwC;

    public os(String string, String string2, String string3) {
        this(string, string2, string3, (string2 == null ? "" : string2) + string + (string3 == null ? "" : string3), false);
    }

    public os(String string, String string2, String string3, String string4, boolean bl2) {
        if (string == null || string.isBlank() || string.length() > 16) {
            throw new IllegalArgumentException("Profile name must contain 1-16 visible characters");
        }
        string2 = string2 == null ? "" : string2;
        string3 = string3 == null ? "" : string3;
        string4 = string4 == null ? string2 + string + string3 : string4;
        this.cwz = string;
        this.cwA = string2;
        this.suffix = string3;
        this.cwB = string4;
        this.cwC = bl2;
    }

    public boolean CW() {
        return this.cwC || !this.cwA.isEmpty() || !this.suffix.isEmpty();
    }

    public String displayName() {
        return this.cwA + this.cwz + this.suffix;
    }

    os dh(String string) {
        return new os(this.cwz, this.cwA, this.suffix, string, true);
    }

    os di(String string) {
        return new os(this.cwz, this.cwA, this.suffix, string, this.cwC);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{os.class, "profileName;prefix;suffix;textDisplayName;usesTextDisplay", "cwz", "cwA", "suffix", "cwB", "cwC"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{os.class, "profileName;prefix;suffix;textDisplayName;usesTextDisplay", "cwz", "cwA", "suffix", "cwB", "cwC"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{os.class, "profileName;prefix;suffix;textDisplayName;usesTextDisplay", "cwz", "cwA", "suffix", "cwB", "cwC"}, this, object);
    }

    public String CX() {
        return this.cwz;
    }

    public String prefix() {
        return this.cwA;
    }

    public String suffix() {
        return this.suffix;
    }

    public String CY() {
        return this.cwB;
    }

    public boolean CZ() {
        return this.cwC;
    }
}

