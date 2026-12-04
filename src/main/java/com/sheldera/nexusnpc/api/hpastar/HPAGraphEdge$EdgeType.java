/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.practicebot.x.nL;

public final class HPAGraphEdge$EdgeType
extends Enum<HPAGraphEdge$EdgeType> {
    public static final /* enum */ HPAGraphEdge$EdgeType INTER;
    public static final /* enum */ HPAGraphEdge$EdgeType INTRA;
    private static final /* synthetic */ HPAGraphEdge$EdgeType[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static HPAGraphEdge$EdgeType[] values() {
        return (HPAGraphEdge$EdgeType[])$VALUES.clone();
    }

    public static HPAGraphEdge$EdgeType valueOf(String string) {
        return Enum.valueOf(HPAGraphEdge$EdgeType.class, string);
    }

    private static /* synthetic */ HPAGraphEdge$EdgeType[] $values() {
        return new HPAGraphEdge$EdgeType[]{INTER, INTRA};
    }

    static {
        $e$0 = nL.h("Ngdntjk=", -961928633);
        $e$1 = nL.h("rPcsdHU=", 115767511);
        INTER = new HPAGraphEdge$EdgeType();
        INTRA = new HPAGraphEdge$EdgeType();
        $VALUES = HPAGraphEdge$EdgeType.$values();
    }
}

