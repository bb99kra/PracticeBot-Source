/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Locale;

enum uF {
    VICTIM,
    WORLD,
    GLOBAL;


    static uF parse(String string) {
        try {
            return uF.valueOf(string == null ? "WORLD" : string.trim().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return WORLD;
        }
    }
}

