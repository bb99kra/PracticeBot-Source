/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.util.Locale;

final class eO
extends Enum<eO> {
    public static final /* enum */ eO MESSAGE;
    public static final /* enum */ eO PLAYER_COMMAND;
    public static final /* enum */ eO CONSOLE_COMMAND;
    public static final /* enum */ eO TELEPORT;
    public static final /* enum */ eO SEND_TO_SERVER;
    public static final /* enum */ eO PLAY_SOUND;
    public static final /* enum */ eO WAIT;
    public static final /* enum */ eO SET_STATE;
    public static final /* enum */ eO ADD_STATE;
    public static final /* enum */ eO CLEAR_STATE;
    public static final /* enum */ eO OPEN_SHOP;
    public static final /* enum */ eO CONDITION_PERMISSION;
    public static final /* enum */ eO CONDITION_ITEM;
    public static final /* enum */ eO CONDITION_STATE_EQUALS;
    public static final /* enum */ eO CONDITION_STATE_AT_LEAST;
    public static final /* enum */ eO CONDITION_CHANCE;
    public static final /* enum */ eO LOOP;
    public static final /* enum */ eO END;
    private static final /* synthetic */ eO[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;
    private static final /* synthetic */ String $e$8;
    private static final /* synthetic */ String $e$9;
    private static final /* synthetic */ String $e$a;
    private static final /* synthetic */ String $e$b;
    private static final /* synthetic */ String $e$c;
    private static final /* synthetic */ String $e$d;
    private static final /* synthetic */ String $e$e;
    private static final /* synthetic */ String $e$f;
    private static final /* synthetic */ String $e$10;
    private static final /* synthetic */ String $e$11;
    private static final /* synthetic */ String $e$12;
    private static final /* synthetic */ String $e$13;
    private static final /* synthetic */ String $e$14;
    private static final /* synthetic */ String $e$15;
    private static final /* synthetic */ String $e$16;

    public static eO[] values() {
        return (eO[])$VALUES.clone();
    }

    public static eO valueOf(String string) {
        return Enum.valueOf(eO.class, string);
    }

    static eO fromLegacy(String string) {
        String string2 = string.toUpperCase(Locale.ROOT);
        if (string2.equals($e$0)) {
            return CONDITION_PERMISSION;
        }
        if (string2.equals($e$1)) {
            return CONDITION_ITEM;
        }
        if (string2.equals($e$2)) {
            return SEND_TO_SERVER;
        }
        if (string2.equals($e$3) || string2.equals($e$4)) {
            return END;
        }
        try {
            return eO.valueOf(string2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return END;
        }
    }

    boolean isCondition() {
        return this.name().startsWith($e$5);
    }

    private static /* synthetic */ eO[] $values() {
        return new eO[]{MESSAGE, PLAYER_COMMAND, CONSOLE_COMMAND, TELEPORT, SEND_TO_SERVER, PLAY_SOUND, WAIT, SET_STATE, ADD_STATE, CLEAR_STATE, OPEN_SHOP, CONDITION_PERMISSION, CONDITION_ITEM, CONDITION_STATE_EQUALS, CONDITION_STATE_AT_LEAST, CONDITION_CHANCE, LOOP, END};
    }

    static {
        $e$0 = nL.h("cMutceRfqVKClM58MoQt", 699824594);
        $e$1 = nL.h("/YbaQMWWxVf1", 1954034087);
        $e$2 = nL.h("mAEDoaXTMGLAV/HzYbM=", 1057745649);
        $e$3 = nL.h("v5hurL9vG1R7TnJ5jyvFzQ==", 1060393551);
        $e$4 = nL.h("E5Kqt2CMDrCO6+M9jX5GO9HPCSkF", 579383325);
        $e$5 = nL.h("bDVmJPPWXVFa5w==", -1172559620);
        $e$6 = nL.h("WT3KEWCH2Q==", 703894300);
        $e$7 = nL.h("dahD7PG2/GbnVCKC/f0=", 1486094040);
        $e$8 = nL.h("QnRR6/tV1BcGxXwjEoeO", -1110318321);
        $e$9 = nL.h("/a6wfUwqeIs=", -1942314169);
        $e$a = nL.h("FCw5Z3Ryz4AWtA==", 1640752091);
        $e$b = nL.h("Kqk1Nw==", 1193074953);
        $e$c = nL.h("kLFIuezM6SuK", -1361780258);
        $e$d = nL.h("dbZktCxBfa8n", 1959145563);
        $e$e = nL.h("4Rb7v2XbOd5GhpM=", 1314911726);
        $e$f = nL.h("oSg8k7uLeIb3", 837208050);
        $e$10 = nL.h("vYfuG4wgJZ3hpGs45M6bjgJjidc=", 2082134271);
        $e$11 = nL.h("4u/IEQ9toohzwBLtCkk=", 543141696);
        $e$12 = nL.h("a04IcU7XGeBrFvFhD29NuGdQNf2nHg==", 1964011410);
        $e$13 = nL.h("KyFTlAPb1Ef7Cbr/1zoLeLZGu1FzgiLR", 658180551);
        $e$14 = nL.h("f8cXTStQfJ46IhL7k1pAxw==", -1456103425);
        $e$15 = nL.h("QtYBIg==", 193396461);
        $e$16 = nL.h("Lw2i", 925480798);
        MESSAGE = new eO();
        PLAYER_COMMAND = new eO();
        CONSOLE_COMMAND = new eO();
        TELEPORT = new eO();
        SEND_TO_SERVER = new eO();
        PLAY_SOUND = new eO();
        WAIT = new eO();
        SET_STATE = new eO();
        ADD_STATE = new eO();
        CLEAR_STATE = new eO();
        OPEN_SHOP = new eO();
        CONDITION_PERMISSION = new eO();
        CONDITION_ITEM = new eO();
        CONDITION_STATE_EQUALS = new eO();
        CONDITION_STATE_AT_LEAST = new eO();
        CONDITION_CHANCE = new eO();
        LOOP = new eO();
        END = new eO();
        $VALUES = eO.$values();
    }
}

