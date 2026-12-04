/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.nL;

public final class ik
extends Enum<ik> {
    public static final /* enum */ ik GLOBAL_MAXIMUM_TIMES_USED;
    public static final /* enum */ ik MAXIMUM_TIMES_USED;
    public static final /* enum */ ik MISSING_EXPERIENCE;
    public static final /* enum */ ik MISSING_ITEM;
    public static final /* enum */ ik MISSING_MONEY;
    public static final /* enum */ ik NO_PERMISSION;
    public static final /* enum */ ik ON_COOLDOWN;
    public static final /* enum */ ik ON_GLOBAL_COOLDOWN;
    public final gw setting;
    private static final /* synthetic */ ik[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public static ik[] values() {
        return (ik[])$VALUES.clone();
    }

    public static ik valueOf(String string) {
        return Enum.valueOf(ik.class, string);
    }

    private ik(gw gw2) {
        this.setting = gw2;
    }

    private static /* synthetic */ ik[] $values() {
        return new ik[]{GLOBAL_MAXIMUM_TIMES_USED, MAXIMUM_TIMES_USED, MISSING_EXPERIENCE, MISSING_ITEM, MISSING_MONEY, NO_PERMISSION, ON_COOLDOWN, ON_GLOBAL_COOLDOWN};
    }

    static {
        $e$0 = nL.h("55l8ng6A+hARcRz7V7o5y8Ox3mvjGKM71g==", 1216161208);
        $e$1 = nL.h("CUCNUzNBb1gVOBn/KV3mMn1K", -1329120237);
        $e$2 = nL.h("czsIX1EH8Vfgdecqj7FVTddQ", -1819868934);
        $e$3 = nL.h("blBUJe6NMwrEaNXz", 1052636745);
        $e$4 = nL.h("A7XaktxK7tTJbUWCqA==", -242209475);
        $e$5 = nL.h("fpTT18qWGgRo05NV+g==", -1580194353);
        $e$6 = nL.h("YvG/IhX8pqvINkw=", 1701275355);
        $e$7 = nL.h("S24L72lQHp6B9s8VOV0uo27I", 1703726668);
        GLOBAL_MAXIMUM_TIMES_USED = new ik(gw.NPC_COMMAND_GLOBAL_MAXIMUM_TIMES_USED_MESSAGE);
        MAXIMUM_TIMES_USED = new ik(gw.NPC_COMMAND_MAXIMUM_TIMES_USED_MESSAGE);
        MISSING_EXPERIENCE = new ik(gw.NPC_COMMAND_NOT_ENOUGH_EXPERIENCE_MESSAGE);
        MISSING_ITEM = new ik(gw.NPC_COMMAND_MISSING_ITEM_MESSAGE);
        MISSING_MONEY = new ik(gw.NPC_COMMAND_NOT_ENOUGH_MONEY_MESSAGE);
        NO_PERMISSION = new ik(gw.NPC_COMMAND_NO_PERMISSION_MESSAGE);
        ON_COOLDOWN = new ik(gw.NPC_COMMAND_ON_COOLDOWN_MESSAGE);
        ON_GLOBAL_COOLDOWN = new ik(gw.NPC_COMMAND_ON_GLOBAL_COOLDOWN_MESSAGE);
        $VALUES = ik.$values();
    }
}

