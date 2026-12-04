/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.InventoryAction
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import java.lang.annotation.Annotation;
import org.bukkit.event.inventory.InventoryAction;

class InventoryMenu$InventoryMenuInfo$1
implements ClickHandler {
    final /* synthetic */ MenuSlot aCm;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    InventoryMenu$InventoryMenuInfo$1() {
        void var2_-1;
        this.aCm = var2_-1;
    }

    @Override
    public Class<? extends Annotation> annotationType() {
        return ClickHandler.class;
    }

    @Override
    public InventoryAction[] lW() {
        return new InventoryAction[0];
    }

    @Override
    public int[] lX() {
        return this.aCm.lX();
    }
}

