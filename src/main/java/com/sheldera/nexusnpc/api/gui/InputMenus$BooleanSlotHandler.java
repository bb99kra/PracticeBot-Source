/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;

public class InputMenus$BooleanSlotHandler
implements Consumer<NexusInventoryClickEvent> {
    private final Function<Boolean, String> aBy;
    private boolean aBz;

    public InputMenus$BooleanSlotHandler(Function<Boolean, String> function) {
        this(function, false);
    }

    public InputMenus$BooleanSlotHandler(Function<Boolean, String> function, boolean bl2) {
        this.aBy = function;
        this.aBz = bl2;
    }

    public void a(NexusInventoryClickEvent nexusInventoryClickEvent) {
        this.aBz = !this.aBz;
        for (HumanEntity humanEntity : nexusInventoryClickEvent.getViewers()) {
            humanEntity.getWorld().playSound((Entity)humanEntity, Sound.UI_BUTTON_CLICK, 1.0f, 0.0f);
        }
        nexusInventoryClickEvent.r1(this.aBy.apply(this.aBz));
        nexusInventoryClickEvent.setCancelled(true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((NexusInventoryClickEvent)((Object)object));
    }
}

