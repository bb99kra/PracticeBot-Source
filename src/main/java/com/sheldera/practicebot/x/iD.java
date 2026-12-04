/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;

public final class iD
extends Enum<iD> {
    public static final /* enum */ iD CROAKING;
    public static final /* enum */ iD CROUCHING;
    public static final /* enum */ iD DIGGING;
    public static final /* enum */ iD DYING;
    public static final /* enum */ iD EMERGING;
    public static final /* enum */ iD FALL_FLYING;
    public static final /* enum */ iD INHALING;
    public static final /* enum */ iD LONG_JUMPING;
    public static final /* enum */ iD ROARING;
    public static final /* enum */ iD SHOOTING;
    public static final /* enum */ iD SITTING;
    public static final /* enum */ iD SLEEPING;
    public static final /* enum */ iD SLIDING;
    public static final /* enum */ iD SNIFFING;
    public static final /* enum */ iD SPIN_ATTACK;
    public static final /* enum */ iD STANDING;
    public static final /* enum */ iD SWIMMING;
    public static final /* enum */ iD USING_TONGUE;
    private final int id;
    private static final /* synthetic */ iD[] $VALUES;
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

    public static iD[] values() {
        return (iD[])$VALUES.clone();
    }

    public static iD valueOf(String string) {
        return Enum.valueOf(iD.class, string);
    }

    private iD(int n3) {
        this.id = n3;
    }

    @Deprecated
    public int id() {
        return this.id;
    }

    private static /* synthetic */ iD[] $values() {
        return new iD[]{CROAKING, CROUCHING, DIGGING, DYING, EMERGING, FALL_FLYING, INHALING, LONG_JUMPING, ROARING, SHOOTING, SITTING, SLEEPING, SLIDING, SNIFFING, SPIN_ATTACK, STANDING, SWIMMING, USING_TONGUE};
    }

    static {
        $e$0 = nL.h("Lng8xaY1nNc=", -1630759754);
        $e$1 = nL.h("H969p92t9izL", -1824434614);
        $e$2 = nL.h("pY0ZGcJ/Ug==", 616163957);
        $e$3 = nL.h("t9TIJg8=", 1696453645);
        $e$4 = nL.h("7NSKFkKFdZA=", -1247436907);
        $e$5 = nL.h("kxstfVrDZ6JFJQA=", 1499384296);
        $e$6 = nL.h("rcwyF0Nlm10=", -730196195);
        $e$7 = nL.h("ap6yzrW9PsZMewOm", 1332760414);
        $e$8 = nL.h("i4osqx/brQ==", -1087298094);
        $e$9 = nL.h("Ei1gkKlVJVQ=", 303409729);
        $e$a = nL.h("N7viIxqeaw==", 1567437898);
        $e$b = nL.h("KYN4we1dNFs=", 964274149);
        $e$c = nL.h("UlSLSwXfhQ==", 732651431);
        $e$d = nL.h("ol6fLgPCatQ=", -575778112);
        $e$e = nL.h("4Zsh6j9phMvYZ9o=", -6601307);
        $e$f = nL.h("lqLkNev9J54=", -1082886587);
        $e$10 = nL.h("8jjw4tj0wUQ=", 1176597004);
        $e$11 = nL.h("fNzwmnr91Y8UcQpf", 1133995698);
        CROAKING = new iD(8);
        CROUCHING = new iD(5);
        DIGGING = new iD(14);
        DYING = new iD(7);
        EMERGING = new iD(13);
        FALL_FLYING = new iD(1);
        INHALING = new iD(17);
        LONG_JUMPING = new iD(6);
        ROARING = new iD(11);
        SHOOTING = new iD(16);
        SITTING = new iD(10);
        SLEEPING = new iD(2);
        SLIDING = new iD(15);
        SNIFFING = new iD(12);
        SPIN_ATTACK = new iD(4);
        STANDING = new iD(0);
        SWIMMING = new iD(3);
        USING_TONGUE = new iD(9);
        $VALUES = iD.$values();
    }
}

