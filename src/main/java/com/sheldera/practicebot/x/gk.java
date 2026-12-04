/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.event.Event
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.event.NexusEnableEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.gn;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lk;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;

class gk
implements Runnable {
    final /* synthetic */ gh aTl;
    private static final /* synthetic */ String aTm;
    private static final /* synthetic */ String aTn;
    private static final /* synthetic */ String aTo;

    gk(gh gh2) {
        this.aTl = gh2;
    }

    @Override
    public void run() {
        if (this.aTl.aRA) {
            try {
                this.aTl.aRB = new gn(this.aTl);
            }
            catch (Throwable throwable) {
                Messaging.f(aTm);
                throwable.printStackTrace();
            }
        }
        this.aTl.aRE.b(this.aTl.aRz);
        this.aTl.shops.rJ();
        Messaging.a(aTn, Iterables.size((Iterable)this.aTl.aRz), aTo);
        this.aTl.pm();
        this.aTl.V(gw.SAVE_TASK_FREQUENCY.asTicks());
        Bukkit.getPluginManager().callEvent((Event)new NexusEnableEvent());
        this.aTl.aRC = new lk().a((Plugin)this.aTl, 0L, 1L);
        this.aTl.enabled = true;
    }

    static {
        aTm = nL.h("kG8iIHZ6TA0EKd6ojhEpEt8y65f2n9Qt146FFPiMveCQkFoxjt1WxOtBxarPlXujTL60bAMe+M8=", 415170259);
        aTn = nL.h("/FdYXKYtKFqkoO/hmPk18H8E70EHNrrehWa4ab0DCgRacg==", -385309568);
        aTo = nL.h("5A==", 215998326);
    }
}

