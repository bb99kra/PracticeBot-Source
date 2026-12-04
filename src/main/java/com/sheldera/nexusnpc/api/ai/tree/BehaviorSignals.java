package com.sheldera.nexusnpc.api.ai.tree;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BehaviorSignals {
   private final Map<UUID, Multimap<String, BehaviorSignals$SignalListener>> arX = new ConcurrentHashMap<>();

   public void ac(NPC var1) {
      this.arX.remove(var1.iE());
   }

   public void j(NPC var1, String var2) {
      this.d(var1.iE(), var2);
   }

   public void bt(String var1) {
      for (Multimap var3 : this.arX.values()) {
         Collection var4 = var3.get(var1);
         if (var4 != null) {
            for (BehaviorSignals$SignalListener var6 : var4) {
               var6.signal();
            }
         }
      }
   }

   public void d(UUID var1, String var2) {
      Multimap var3 = this.arX.get(var1);
      if (var3 != null) {
         Collection var4 = var3.get(var2);
         if (var4 != null) {
            for (BehaviorSignals$SignalListener var6 : var4) {
               var6.signal();
            }
         }
      }
   }

   public void a(NPC var1, String var2, BehaviorSignals$SignalListener var3) {
      this.arX.computeIfAbsent(var1.iE(), var0 -> HashMultimap.create()).put(var2, var3);
   }

   public void b(NPC var1, String var2, BehaviorSignals$SignalListener var3) {
      Multimap var4 = this.arX.get(var1.iE());
      if (var4 != null) {
         Collection var5 = var4.get(var2);
         if (var5 != null) {
            var5.remove(var3);
         }

         if (var4.isEmpty()) {
            this.arX.remove(var1.iE());
         }
      }
   }
}
