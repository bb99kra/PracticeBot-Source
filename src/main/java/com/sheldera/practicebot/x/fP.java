/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityTransformEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.fL;
import com.sheldera.practicebot.x.gh;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityTransformEvent;

class fP
implements Listener {
    final /* synthetic */ gh aPo;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    fP(fL fL2, gh gh2) {
        this.aPo = gh2;
    }

    @EventHandler
    public void onEntityTransform(EntityTransformEvent entityTransformEvent) {
        NPC nPC = this.aPo.il().e(entityTransformEvent.getEntity());
        if (nPC == null) {
            return;
        }
        if (nPC.nt()) {
            entityTransformEvent.setCancelled(true);
        }
    }
}

