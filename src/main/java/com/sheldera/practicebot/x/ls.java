package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Location;

public final class ls {
   private static final String bNR = nL.h("A4ZsoGMRw0IcdbYzB2xkK4oL0WZ1nlBUwKvEvokS", 850414922);
   private static final ConcurrentMap<UUID, AtomicInteger> bNS = new ConcurrentHashMap<>();
   private static final AtomicInteger bNT = new AtomicInteger();
   private static final AtomicLong bNU = new AtomicLong();
   private static volatile boolean enabled = true;
   private static volatile int akh = 128;
   private static volatile int aki = 8;
   private static volatile int bNV = 256;
   private static volatile int akk = 64;
   private static volatile int akl = 3;
   private static volatile int akm = 24;
   private static volatile int bNW;

   private ls() {
   }

   public static boolean c1(NPC var0) {
      if (enabled && !d1(var0)) {
         int var1 = e0(var0);
         int var2 = bNS.computeIfAbsent(var0.iE(), var0x -> new AtomicInteger()).incrementAndGet();
         if (Math.floorMod(var2, var1) != 0) {
            return false;
         } else {
            long var3 = System.nanoTime() / 50000000L;
            long var5 = bNU.get();
            if (var5 != var3 && bNU.compareAndSet(var5, var3)) {
               bNT.set(0);
            }

            return bNT.incrementAndGet() <= sX();
         }
      } else {
         return true;
      }
   }

   public static int d(NPC var0, int var1) {
      if (enabled && !d1(var0)) {
         int var2 = e0(var0);
         return Math.max(1, Math.min(1200, var1 * Math.max(1, var2 / 2)));
      } else {
         return var1;
      }
   }

   public static int d0(NPC var0) {
      return enabled && !d1(var0) ? Math.max(20, Math.min(100, e0(var0) * 20)) : 20;
   }

   public static void reset() {
      bNS.clear();
      bNW = 0;
      bNT.set(0);
      bNU.set(0L);
   }

   public static void a(boolean var0, int var1, int var2, int var3, int var4, int var5, int var6, Set<UUID> var7) {
      enabled = var0;
      akm = Math.max(4, var1);
      akk = Math.max(akm, var2);
      akh = Math.max(akk, var3);
      akl = Math.max(1, Math.min(20, var4));
      aki = Math.max(akl, Math.min(100, var5));
      bNV = Math.max(32, var6);
      bNW = var7 == null ? 0 : var7.size();
      if (var7 != null && !var7.isEmpty()) {
         bNS.keySet().removeIf(var1x -> !var7.contains(var1x));
      } else {
         bNS.clear();
      }
   }

   private static boolean d1(NPC var0) {
      boolean var1 = lt.e1(var0);
      return var1 && !var0.mU().has(bNX)
         ? true
         : var0.mU().b(bNX, false)
            || var0.jn().isNavigating()
            || var0.mU().a(NPC$Metadata.DAMAGE_OTHERS, false)
            || var0.mU().a(NPC$Metadata.USE_MINECRAFT_AI, false);
   }

   private static int sX() {
      return bNW <= 200 ? Math.max(bNV, bNW) : bNV;
   }

   private static int e0(NPC var0) {
      Location var1 = var0.nr();
      if (var1 != null && var1.getWorld() != null) {
         if (NexusCoreAPI.ii().b(var1, akm).iterator().hasNext()) {
            return 1;
         } else if (NexusCoreAPI.ii().b(var1, akk).iterator().hasNext()) {
            return akl;
         } else {
            return NexusCoreAPI.ii().b(var1, akh).iterator().hasNext() ? aki : Math.min(100, aki * 2);
         }
      } else {
         return aki;
      }
   }
}
