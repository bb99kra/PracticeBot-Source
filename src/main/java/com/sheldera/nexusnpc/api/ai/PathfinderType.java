/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.practicebot.x.nL;

public final class PathfinderType
extends Enum<PathfinderType> {
    public static final /* enum */ PathfinderType NEXUS;
    public static final /* enum */ PathfinderType NEXUS_ASYNC;
    public static final /* enum */ PathfinderType MINECRAFT;
    public static final /* enum */ PathfinderType PLUGIN;
    private static final /* synthetic */ PathfinderType[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static PathfinderType[] values() {
        return (PathfinderType[])$VALUES.clone();
    }

    public static PathfinderType valueOf(String string) {
        return Enum.valueOf(PathfinderType.class, string);
    }

    public boolean isNexus() {
        return this == NEXUS;
    }

    private static /* synthetic */ PathfinderType[] $values() {
        return new PathfinderType[]{NEXUS, NEXUS_ASYNC, MINECRAFT, PLUGIN};
    }

    static {
        $e$0 = nL.h("79nATcw=", -217391561);
        $e$1 = nL.h("RtYpwH7jZXIyuSE=", 1917125894);
        $e$2 = nL.h("uWYK9LQA/kxD", 1846118220);
        $e$3 = nL.h("uk/YSYoZ", -337844114);
        NEXUS = new PathfinderType();
        NEXUS_ASYNC = new PathfinderType();
        MINECRAFT = new PathfinderType();
        PLUGIN = new PathfinderType();
        $VALUES = PathfinderType.$values();
    }
}

