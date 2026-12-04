/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.practicebot.x.nL;

public final class TargetType
extends Enum<TargetType> {
    public static final /* enum */ TargetType ENTITY;
    public static final /* enum */ TargetType LOCATION;
    public static final /* enum */ TargetType NONE;
    private static final /* synthetic */ TargetType[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public static TargetType[] values() {
        return (TargetType[])$VALUES.clone();
    }

    public static TargetType valueOf(String string) {
        return Enum.valueOf(TargetType.class, string);
    }

    private static /* synthetic */ TargetType[] $values() {
        return new TargetType[]{ENTITY, LOCATION, NONE};
    }

    static {
        $e$0 = nL.h("aij/5Efr", 2130891299);
        $e$1 = nL.h("wjRUedz+V1w=", -38032734);
        $e$2 = nL.h("ptQ98g==", 1475884666);
        ENTITY = new TargetType();
        LOCATION = new TargetType();
        NONE = new TargetType();
        $VALUES = TargetType.$values();
    }
}

