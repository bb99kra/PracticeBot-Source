/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Locale;

public final class il
extends Enum<il> {
    public static final /* enum */ il CYCLE;
    public static final /* enum */ il LINEAR;
    public static final /* enum */ il RANDOM;
    public static final /* enum */ il SEQUENTIAL;
    private static final /* synthetic */ il[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static il[] values() {
        return (il[])$VALUES.clone();
    }

    public static il valueOf(String string) {
        return Enum.valueOf(il.class, string);
    }

    public String toString() {
        return this.name().charAt(0) + this.name().substring(1).toLowerCase(Locale.ROOT);
    }

    private static /* synthetic */ il[] $values() {
        return new il[]{CYCLE, LINEAR, RANDOM, SEQUENTIAL};
    }

    static {
        $e$0 = nL.h("hpuRCPM=", -944947516);
        $e$1 = nL.h("5gL7EO0T", 284109632);
        $e$2 = nL.h("gm4862ST", -12007459);
        $e$3 = nL.h("hK+hMXkEsLMN3g==", 646285957);
        CYCLE = new il();
        LINEAR = new il();
        RANDOM = new il();
        SEQUENTIAL = new il();
        $VALUES = il.$values();
    }
}

