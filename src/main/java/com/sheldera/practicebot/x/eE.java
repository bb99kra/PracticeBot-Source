/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.eD;

final class eE {
    private final String MW;
    private final String value;

    eE(String string, String string2) {
        this.MW = eD.normalize(string);
        this.value = string2 == null ? "" : string2;
    }

    String fX() {
        return this.MW;
    }

    String value() {
        return this.value;
    }
}

