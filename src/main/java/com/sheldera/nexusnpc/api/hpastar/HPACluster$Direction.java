/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.practicebot.x.nL;

public final class HPACluster$Direction
extends Enum<HPACluster$Direction> {
    public static final /* enum */ HPACluster$Direction DOWN;
    public static final /* enum */ HPACluster$Direction EAST;
    public static final /* enum */ HPACluster$Direction NORTH;
    public static final /* enum */ HPACluster$Direction SOUTH;
    public static final /* enum */ HPACluster$Direction UP;
    public static final /* enum */ HPACluster$Direction WEST;
    private static final /* synthetic */ HPACluster$Direction[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;

    public static HPACluster$Direction[] values() {
        return (HPACluster$Direction[])$VALUES.clone();
    }

    public static HPACluster$Direction valueOf(String string) {
        return Enum.valueOf(HPACluster$Direction.class, string);
    }

    private static /* synthetic */ HPACluster$Direction[] $values() {
        return new HPACluster$Direction[]{DOWN, EAST, NORTH, SOUTH, UP, WEST};
    }

    static {
        $e$0 = nL.h("A4S+cw==", -70547515);
        $e$1 = nL.h("vBrSZg==", -1777682482);
        $e$2 = nL.h("Qen0CUc=", -1286177999);
        $e$3 = nL.h("ME3nDIk=", 2076484937);
        $e$4 = nL.h("PQM=", -766701553);
        $e$5 = nL.h("3kULkw==", 1899749537);
        DOWN = new HPACluster$Direction();
        EAST = new HPACluster$Direction();
        NORTH = new HPACluster$Direction();
        SOUTH = new HPACluster$Direction();
        UP = new HPACluster$Direction();
        WEST = new HPACluster$Direction();
        $VALUES = HPACluster$Direction.$values();
    }
}

