/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.practicebot.x.nL;

public final class InputMenus$Choice$Type
extends Enum<InputMenus$Choice$Type> {
    public static final /* enum */ InputMenus$Choice$Type PICKER;
    public static final /* enum */ InputMenus$Choice$Type TOGGLE;
    private static final /* synthetic */ InputMenus$Choice$Type[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public static InputMenus$Choice$Type[] values() {
        return (InputMenus$Choice$Type[])$VALUES.clone();
    }

    public static InputMenus$Choice$Type valueOf(String string) {
        return Enum.valueOf(InputMenus$Choice$Type.class, string);
    }

    private static /* synthetic */ InputMenus$Choice$Type[] $values() {
        return new InputMenus$Choice$Type[]{PICKER, TOGGLE};
    }

    static {
        $e$0 = nL.h("DOUmFiju", 1217895279);
        $e$1 = nL.h("HCeionX1", -1442765575);
        PICKER = new InputMenus$Choice$Type();
        TOGGLE = new InputMenus$Choice$Type();
        $VALUES = InputMenus$Choice$Type.$values();
    }
}

