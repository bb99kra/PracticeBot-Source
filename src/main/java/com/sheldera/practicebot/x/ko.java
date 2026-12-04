/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.event.Event
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.practicebot.x.kl;
import com.sheldera.practicebot.x.kp;
import com.sheldera.practicebot.x.kq;
import com.sheldera.practicebot.x.kr;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.lp;
import java.util.ListIterator;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.Event;
import org.bukkit.util.Vector;

class ko
implements Behavior {
    boolean bwg = true;
    private final Location bwh = new Location(null, 0.0, 0.0, 0.0);
    kv bwi;
    private ListIterator<kv> bwj;
    private boolean apl;
    final /* synthetic */ kl bwk;

    ko(kl kl2) {
        this.bwk = kl2;
    }

    private void sd() {
        if (this.bwj == null) {
            this.bwj = this.sf();
        } else if (!this.bwj.hasNext()) {
            this.bwj = this.se();
        }
    }

    private Navigator jn() {
        return this.bwk.npc.jn();
    }

    private ListIterator<kv> se() {
        kr kr2 = new kr(this.bwk, this.sf());
        Bukkit.getPluginManager().callEvent((Event)kr2);
        return kr2.si();
    }

    private ListIterator<kv> sf() {
        this.bwg = !this.bwk.cycle || !this.bwg;
        return new kp(this);
    }

    public boolean iH() {
        return this.apl;
    }

    public void rT() {
        this.bwj = this.sf();
        if (this.bwi != null && this.bwk.npc != null && this.bwk.npc.jn().isNavigating()) {
            this.bwk.npc.jn().cancelNavigation();
        }
    }

    @Override
    public void reset() {
        this.bwi = null;
    }

    @Override
    public BehaviorStatus run() {
        if (this.apl || !this.jn().isNavigating()) {
            return BehaviorStatus.SUCCESS;
        }
        return BehaviorStatus.RUNNING;
    }

    public void q(boolean bl2) {
        this.apl = bl2;
        if (bl2 && this.bwi != null) {
            if (this.bwk.npc != null && this.bwk.npc.jn().isNavigating()) {
                this.bwk.npc.jn().cancelNavigation();
            }
            this.bwj.previous();
        }
    }

    @Override
    public boolean shouldExecute() {
        Object object;
        Iterable<Vector> iterable;
        if (this.apl || this.bwi != null || !this.bwk.npc.nv() || this.jn().isNavigating()) {
            return false;
        }
        this.sd();
        boolean bl2 = this.bwj.hasNext();
        if (!bl2) {
            return false;
        }
        kv kv2 = this.bwj.next();
        Location location = this.bwk.npc.jw().getLocation(this.bwh);
        if (location.getWorld() != kv2.getLocation().getWorld() || this.bwk.npc.jn().iK().a(location, kv2.getLocation())) {
            return false;
        }
        this.bwi = kv2;
        if (this.bwk.cachePaths && (iterable = this.bwk.bvB.get(object = new kq(location, this.bwi))) != null) {
            if (Iterables.size(iterable) == 0 || !((kq)object).a(location.getWorld(), iterable)) {
                this.bwk.bvB.remove(object);
            } else {
                this.jn().a(iterable);
            }
        }
        if (!this.jn().isNavigating()) {
            if (this.bwk.pathfind) {
                this.jn().d(lp.g(this.bwi.getLocation().getBlock()));
            } else {
                this.jn().setTarget(lp.g(this.bwi.getLocation().getBlock()));
            }
        }
        object = this.jn().iL();
        this.jn().iK().a(arg_0 -> this.a((PathStrategy)object, location, arg_0));
        return true;
    }

    private /* synthetic */ void a(PathStrategy pathStrategy, Location location, CancelReason cancelReason) {
        Iterable<Vector> iterable;
        kv kv2 = this.bwi;
        if (cancelReason != null || kv2 == null) {
            return;
        }
        kv2.by(this.bwk.npc);
        if (this.bwk.cachePaths && pathStrategy != null && pathStrategy.getPath() != null && Iterables.size(iterable = pathStrategy.getPath()) > 0) {
            this.bwk.bvB.put(new kq(location, kv2), iterable);
        }
    }
}

