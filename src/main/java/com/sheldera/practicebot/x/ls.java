/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.lt;
import com.sheldera.practicebot.x.nL;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Location;

public final class ls {
    private static final String bNR = nL.h("A4ZsoGMRw0IcdbYzB2xkK4oL0WZ1nlBUwKvEvokS", 850414922);
    private static final ConcurrentMap<UUID, AtomicInteger> bNS;
    private static final AtomicInteger bNT;
    private static final AtomicLong bNU;
    private static volatile boolean enabled;
    private static volatile int akh;
    private static volatile int aki;
    private static volatile int bNV;
    private static volatile int akk;
    private static volatile int akl;
    private static volatile int akm;
    private static volatile int bNW;
    private static final /* synthetic */ String bNX;

    private ls() {
    }

    public static boolean c1(NPC nPC) {
        if (!enabled || ls.d1(nPC)) {
            return true;
        }
        int n2 = ls.e0(nPC);
        int n3 = bNS.computeIfAbsent(nPC.iE(), uUID -> new AtomicInteger()).incrementAndGet();
        if (Math.floorMod(n3, n2) != 0) {
            return false;
        }
        long l2 = System.nanoTime() / 50000000L;
        long l3 = bNU.get();
        if (l3 != l2 && bNU.compareAndSet(l3, l2)) {
            bNT.set(0);
        }
        return bNT.incrementAndGet() <= ls.sX();
    }

    public static int d(NPC nPC, int n2) {
        if (!enabled || ls.d1(nPC)) {
            return n2;
        }
        int n3 = ls.e0(nPC);
        return Math.max(1, Math.min(1200, n2 * Math.max(1, n3 / 2)));
    }

    public static int d0(NPC nPC) {
        if (!enabled || ls.d1(nPC)) {
            return 20;
        }
        return Math.max(20, Math.min(100, ls.e0(nPC) * 20));
    }

    public static void reset() {
        bNS.clear();
        bNW = 0;
        bNT.set(0);
        bNU.set(0L);
    }

    public static void a(boolean bl2, int n2, int n3, int n4, int n5, int n6, int n7, Set<UUID> set) {
        enabled = bl2;
        akm = Math.max(4, n2);
        akk = Math.max(akm, n3);
        akh = Math.max(akk, n4);
        akl = Math.max(1, Math.min(20, n5));
        aki = Math.max(akl, Math.min(100, n6));
        bNV = Math.max(32, n7);
        int n8 = bNW = set == null ? 0 : set.size();
        if (set == null || set.isEmpty()) {
            bNS.clear();
        } else {
            bNS.keySet().removeIf(uUID -> !set.contains(uUID));
        }
    }

    private static boolean d1(NPC nPC) {
        boolean bl2 = lt.e1(nPC);
        if (bl2 && !nPC.mU().has(bNX)) {
            return true;
        }
        return nPC.mU().b(bNX, false) != false || nPC.jn().isNavigating() || nPC.mU().a(NPC$Metadata.DAMAGE_OTHERS, false) != false || nPC.mU().a(NPC$Metadata.USE_MINECRAFT_AI, false) != false;
    }

    private static int sX() {
        if (bNW <= 200) {
            return Math.max(bNV, bNW);
        }
        return bNV;
    }

    private static int e0(NPC nPC) {
        Location location = nPC.nr();
        if (location == null || location.getWorld() == null) {
            return aki;
        }
        if (NexusCoreAPI.ii().b(location, (double)akm).iterator().hasNext()) {
            return 1;
        }
        if (NexusCoreAPI.ii().b(location, (double)akk).iterator().hasNext()) {
            return akl;
        }
        if (NexusCoreAPI.ii().b(location, (double)akh).iterator().hasNext()) {
            return aki;
        }
        return Math.min(100, aki * 2);
    }

    static {
        bNX = nL.h("x+xyiGH86MYO2evB4iFfwMp2HjYhTNhvkiPty1M6", -198088274);
        bNS = new ConcurrentHashMap<UUID, AtomicInteger>();
        bNT = new AtomicInteger();
        bNU = new AtomicLong();
        enabled = true;
        akh = 128;
        aki = 8;
        bNV = 256;
        akk = 64;
        akl = 3;
        akm = 24;
    }
}

