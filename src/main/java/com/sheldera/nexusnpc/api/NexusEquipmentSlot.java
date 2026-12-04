/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.nL;

public final class NexusEquipmentSlot
extends Enum<NexusEquipmentSlot> {
    public static final /* enum */ NexusEquipmentSlot BODY;
    public static final /* enum */ NexusEquipmentSlot BOOTS;
    public static final /* enum */ NexusEquipmentSlot CHESTPLATE;
    public static final /* enum */ NexusEquipmentSlot HAND;
    public static final /* enum */ NexusEquipmentSlot HELMET;
    public static final /* enum */ NexusEquipmentSlot LEGGINGS;
    public static final /* enum */ NexusEquipmentSlot OFF_HAND;
    public static final /* enum */ NexusEquipmentSlot SADDLE;
    private static final /* synthetic */ NexusEquipmentSlot[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;
    private static final /* synthetic */ String $e$5;
    private static final /* synthetic */ String $e$6;
    private static final /* synthetic */ String $e$7;

    public static NexusEquipmentSlot[] values() {
        return (NexusEquipmentSlot[])$VALUES.clone();
    }

    public static NexusEquipmentSlot valueOf(String string) {
        return Enum.valueOf(NexusEquipmentSlot.class, string);
    }

    private static /* synthetic */ NexusEquipmentSlot[] $values() {
        return new NexusEquipmentSlot[]{BODY, BOOTS, CHESTPLATE, HAND, HELMET, LEGGINGS, OFF_HAND, SADDLE};
    }

    static {
        $e$0 = nL.h("0cM4lw==", -1144271786);
        $e$1 = nL.h("FrUldco=", 1834460496);
        $e$2 = nL.h("qYcmEl/mNFvXYQ==", 1177335703);
        $e$3 = nL.h("g5CcNw==", -1577781280);
        $e$4 = nL.h("F1fULVqt", 1900261701);
        $e$5 = nL.h("p6hjziDXm+E=", -826094174);
        $e$6 = nL.h("znGAuqQpXsg=", 1841712879);
        $e$7 = nL.h("r6jL4AMV", 981683702);
        BODY = new NexusEquipmentSlot();
        BOOTS = new NexusEquipmentSlot();
        CHESTPLATE = new NexusEquipmentSlot();
        HAND = new NexusEquipmentSlot();
        HELMET = new NexusEquipmentSlot();
        LEGGINGS = new NexusEquipmentSlot();
        OFF_HAND = new NexusEquipmentSlot();
        SADDLE = new NexusEquipmentSlot();
        $VALUES = NexusEquipmentSlot.$values();
    }
}

