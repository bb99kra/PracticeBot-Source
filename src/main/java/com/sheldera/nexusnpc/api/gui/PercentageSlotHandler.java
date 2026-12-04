/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import java.util.function.Consumer;
import java.util.function.Function;

public class PercentageSlotHandler
implements Consumer<NexusInventoryClickEvent> {
    private int aCN;
    private final Function<Integer, String> aCO;

    public PercentageSlotHandler(Function<Integer, String> function) {
        this(function, 100);
    }

    public PercentageSlotHandler(Function<Integer, String> function, int n2) {
        this.aCO = function;
        this.aCN = n2;
    }

    public void a(NexusInventoryClickEvent nexusInventoryClickEvent) {
        int n2;
        int n3 = n2 = nexusInventoryClickEvent.isShiftClick() ? 1 : 10;
        if (nexusInventoryClickEvent.isRightClick()) {
            n2 *= -1;
        }
        this.aCN += n2;
        if (this.aCN < 0) {
            this.aCN = 0;
        } else if (this.aCN > 100) {
            this.aCN = 100;
        }
        nexusInventoryClickEvent.r1(this.aCO.apply(this.aCN));
        nexusInventoryClickEvent.setCancelled(true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((NexusInventoryClickEvent)((Object)object));
    }
}

