/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.event.entity.EntityKnockbackByEntityEvent
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 */
package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityKnockbackByEntityEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

public class nZ
implements Listener {
    private final PracticeBotPlugin cqo;

    public nZ(PracticeBotPlugin practiceBotPlugin) {
        this.cqo = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onEntityKnockback(EntityKnockbackByEntityEvent entityKnockbackByEntityEvent) {
        if (!this.cqo.Bf()) {
            return;
        }
        if (!this.cqo.Br()) {
            return;
        }
        if (!uk.Oa().f((Entity)entityKnockbackByEntityEvent.getEntity())) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)entityKnockbackByEntityEvent.getEntity());
        if (ud2 == null || !ud2.o(nM.class)) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return;
        }
        if (nM2.tL()) {
            entityKnockbackByEntityEvent.setCancelled(true);
            return;
        }
        if (nM2.uc()) {
            nM2.wX();
            nM2.cew = false;
            nM2.cev = 0L;
            ud2.NX().cancelNavigation();
            entityKnockbackByEntityEvent.setCancelled(true);
            return;
        }
        if (!nZ.d(nM2)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (nM2.tO() && !nM2.ut() && !nM2.uu() && nM2.ceg) {
            nM2.z0(true);
        }
        nM2.l(l2, nM2.us() ? 150L : 500L);
        ud2.NX().cancelNavigation();
        Entity entity = ud2.jw();
        if (entity instanceof Player) {
            Player player = (Player)entity;
            this.a(ud2, player, nM2);
        }
    }

    static boolean d(nM nM2) {
        return nM2 != null && (!nM2.uu() || nM2.vy());
    }

    private void a(ud ud2, Player player, nM nM2) {
        if (nM2.wP()) {
            this.b(ud2);
            this.cqo.Bv().r(player, nM2.tK());
            return;
        }
        if (nM2.us()) {
            Player player2 = nM2.tK();
            ud2.NX().cancelNavigation();
            ud2.NZ();
            if (player2 != null && this.cqo.Bx() != null) {
                this.cqo.Bx().a(player, nM2, player2);
            }
            return;
        }
        if (nM2.uu()) {
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.tO()) {
            this.cqo.BF().Db().a(ud2, player, nM2.tK());
        }
    }

    private void b(ud ud2) {
        if (ud2 == null) {
            return;
        }
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        ud2.NZ();
    }
}

