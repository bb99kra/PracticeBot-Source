/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.practicebot.x.nL;

public final class BlockExaminer$StandableState
extends Enum<BlockExaminer$StandableState> {
    public static final /* enum */ BlockExaminer$StandableState IGNORE;
    public static final /* enum */ BlockExaminer$StandableState NOT_STANDABLE;
    public static final /* enum */ BlockExaminer$StandableState STANDABLE;
    private static final /* synthetic */ BlockExaminer$StandableState[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static BlockExaminer$StandableState[] values() {
        return (BlockExaminer$StandableState[])$VALUES.clone();
    }

    public static BlockExaminer$StandableState valueOf(String string) {
        return Enum.valueOf(BlockExaminer$StandableState.class, string);
    }

    private static /* synthetic */ BlockExaminer$StandableState[] $values() {
        return new BlockExaminer$StandableState[]{IGNORE, NOT_STANDABLE, STANDABLE};
    }

    static {
        $e$0 = nL.h("r7IYBJmN", -340792632);
        $e$1 = nL.h("uOl01ZjtQPH/EQbM9w==", 273190089);
        $e$2 = nL.h("kBO4vVq2KKZl", -764986682);
        IGNORE = new BlockExaminer$StandableState();
        NOT_STANDABLE = new BlockExaminer$StandableState();
        STANDABLE = new BlockExaminer$StandableState();
        $VALUES = BlockExaminer$StandableState.$values();
    }
}

