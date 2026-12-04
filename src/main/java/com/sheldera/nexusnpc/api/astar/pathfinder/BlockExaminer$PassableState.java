/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.practicebot.x.nL;

public final class BlockExaminer$PassableState
extends Enum<BlockExaminer$PassableState> {
    public static final /* enum */ BlockExaminer$PassableState IGNORE;
    public static final /* enum */ BlockExaminer$PassableState IMPASSABLE;
    public static final /* enum */ BlockExaminer$PassableState PASSABLE;
    private static final /* synthetic */ BlockExaminer$PassableState[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static BlockExaminer$PassableState[] values() {
        return (BlockExaminer$PassableState[])$VALUES.clone();
    }

    public static BlockExaminer$PassableState valueOf(String string) {
        return Enum.valueOf(BlockExaminer$PassableState.class, string);
    }

    private static /* synthetic */ BlockExaminer$PassableState[] $values() {
        return new BlockExaminer$PassableState[]{IGNORE, IMPASSABLE, PASSABLE};
    }

    static {
        $e$0 = nL.h("ImOL/uct", -1938212503);
        $e$1 = nL.h("tTD5q4gaRxA5XQ==", -173578440);
        $e$2 = nL.h("yEtj14FkY6Y=", -1298280715);
        IGNORE = new BlockExaminer$PassableState();
        IMPASSABLE = new BlockExaminer$PassableState();
        PASSABLE = new BlockExaminer$PassableState();
        $VALUES = BlockExaminer$PassableState.$values();
    }
}

