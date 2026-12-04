/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class ew {
    private final List<String> tW;
    private final String description;
    private final String tX;
    private final String name;
    private final String tY;
    private final String tZ;

    ew(String string, String string2, String string3, String string4, String string5, List<String> list) {
        this.name = string;
        this.tZ = string2;
        this.description = string3;
        this.tY = string4;
        this.tX = string5;
        this.tW = Collections.unmodifiableList(new ArrayList<String>(list));
    }

    List<String> fL() {
        return this.tW;
    }

    String fM() {
        return this.description;
    }

    String fN() {
        return this.tX;
    }

    String name() {
        return this.name;
    }

    String fO() {
        return this.tY;
    }

    String fP() {
        return this.tZ;
    }
}

