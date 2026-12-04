/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.practicebot.x.nL;
import java.util.function.Consumer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

class InputMenus$1
implements Listener {
    final /* synthetic */ HumanEntity aBs;
    final /* synthetic */ Consumer aBt;
    final /* synthetic */ InventoryMenu aBu;
    private static final /* synthetic */ String aBv;
    private static final /* synthetic */ String aBw;
    private static final /* synthetic */ String aBx;

    InputMenus$1() {
        this.aBs = var1_1;
        this.aBt = var2_2;
        this.aBu = var3_3;
    }

    @EventHandler(ignoreCancelled=true)
    public void onPlayerChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!asyncPlayerChatEvent.getPlayer().equals((Object)this.aBs)) {
            return;
        }
        HandlerList.unregisterAll((Listener)this);
        String string = asyncPlayerChatEvent.getMessage();
        asyncPlayerChatEvent.setCancelled(true);
        NexusCoreAPI.in().a((Entity)asyncPlayerChatEvent.getPlayer(), () -> {
            if (string.equals(aBv) || string.equals(aBw) || string.equals(aBx)) {
                this.aBt.accept("");
            } else {
                this.aBt.accept(string);
            }
            this.aBu.c(this.aBs);
        });
    }

    static {
        aBv = nL.h("/HA=", -149223258);
        aBw = nL.h("0rY=", -67780739);
        aBx = nL.h("Tu1WTg==", -673732655);
    }
}

