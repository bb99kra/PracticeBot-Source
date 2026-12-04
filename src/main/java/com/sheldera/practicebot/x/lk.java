/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.npc.AbstractNPC;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.ll;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class lk
extends SchedulerRunnable {
    private final List<ll> bMi = new ArrayList<ll>();
    private final Set<UUID> bMj = Sets.newHashSet();
    private static final Queue<Entity> bMk;
    private static final Queue<UUID> bMl;
    private static final /* synthetic */ String bMm;

    @Override
    public void cancel() {
        super.cancel();
        for (ll ll2 : this.bMi) {
            ll2.cancel();
        }
        this.bMj.clear();
        this.bMi.clear();
        bMk.clear();
        bMl.clear();
    }

    @Override
    public void run() {
        if (bMl.size() > 0) {
            this.bMi.removeIf(ll2 -> {
                if (!bMl.contains(ll2.bMn.getUniqueId())) {
                    return false;
                }
                ll2.cancel();
                return true;
            });
            for (UUID object : bMl) {
                this.bMj.remove(object);
            }
            bMl.clear();
        }
        for (Entity entity : bMk) {
            NPC nPC = ((hz)entity).getNPC();
            if (this.bMj.contains(entity.getUniqueId())) {
                ll ll3 = null;
                Object object = this.bMi.iterator();
                while (object.hasNext()) {
                    ll ll4 = object.next();
                    if (!ll4.bMn.getUniqueId().equals(entity.getUniqueId())) continue;
                    ll3 = ll4;
                    object.remove();
                    ll4.cancel();
                    this.bMj.remove(ll4.bMn.getUniqueId());
                    break;
                }
                if ((object = ((hz)ll3.bMn).getNPC()) != nPC) {
                    Messaging.f(bMm, ll3.bMn.getUniqueId());
                }
                if (ll3.bMn instanceof Player) {
                    lc.removeFromWorld(ll3.bMn);
                    lc.remove(ll3.bMn);
                } else {
                    ll3.bMn.remove();
                }
            }
            if (nPC.o(PacketNPC.class)) {
                this.bMi.add(new ll(entity, () -> ((AbstractNPC)nPC).update()));
            } else {
                this.bMi.add(new ll(entity, lc.af((Player)entity)));
            }
            this.bMj.add(entity.getUniqueId());
        }
        bMk.clear();
        if (!SpigotUtil.oF()) {
            for (ll ll5 : this.bMi) {
                ll5.run();
            }
        }
    }

    public static void w(Entity entity) {
        bMk.remove(entity);
        bMl.add(entity.getUniqueId());
    }

    public static void x(Entity entity) {
        bMl.remove(entity.getUniqueId());
        bMk.add(entity);
    }

    static {
        bMm = nL.h("TtsgyhwChmvHek+JDIV3gp+95J9w4Sfh3NU8lvi/ftdfUP0Nv9bi9eDhWX/DOvBZbKnO/w==", 628096565);
        bMk = new ConcurrentLinkedQueue<Entity>();
        bMl = new ConcurrentLinkedQueue<UUID>();
    }
}

