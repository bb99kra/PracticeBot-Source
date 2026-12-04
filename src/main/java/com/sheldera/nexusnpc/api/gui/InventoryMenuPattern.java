/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.InventoryMenuTransition;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import java.util.List;

public class InventoryMenuPattern {
    private final MenuPattern aCs;
    private final List<InventoryMenuSlot> aCt;
    private final List<InventoryMenuTransition> aCu;

    public InventoryMenuPattern(MenuPattern menuPattern, List<InventoryMenuSlot> list, List<InventoryMenuTransition> list2) {
        this.aCs = menuPattern;
        this.aCt = list;
        this.aCu = list2;
    }

    public String me() {
        return this.aCs.value();
    }

    public List<InventoryMenuSlot> mf() {
        return this.aCt;
    }

    public List<InventoryMenuTransition> mg() {
        return this.aCu;
    }
}

