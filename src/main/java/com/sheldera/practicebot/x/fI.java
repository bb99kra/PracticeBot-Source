package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCreateEvent;
import com.sheldera.nexusnpc.api.event.NPCRemoveEvent;
import com.sheldera.nexusnpc.api.event.NPCRenameEvent;
import com.sheldera.nexusnpc.api.event.NexusEnableEvent;
import com.sheldera.nexusnpc.api.event.NexusReloadEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class fI implements Listener {
   static final String anp = nL.h("08pFWwp7IPPI+mM=", 748254299);
   private final ConcurrentMap<String, Set<UUID>> anq = new ConcurrentHashMap<>();
   private final ConcurrentMap<String, UUID> anr = new ConcurrentHashMap<>();
   private final ConcurrentMap<UUID, NPC> ans = new ConcurrentHashMap<>();
   private final ConcurrentMap<UUID, fK> ant = new ConcurrentHashMap<>();
   private volatile boolean anu = true;
   private volatile boolean anv = true;

   fI(YamlConfiguration var1) {
      this.b(var1);
   }

   void hF() {
      for (NPCRegistry var2 : NexusCoreAPI.ik()) {
         if (var2 != null) {
            for (NPC var4 : var2) {
               this.t(var4);
            }
         }
      }
   }

   void clear() {
      this.anq.clear();
      this.anr.clear();
      this.ans.clear();
      this.ant.clear();
   }

   List<NPC> hG() {
      ArrayList var1 = new ArrayList<>(this.ans.values());
      Collections.sort(var1, Comparator.comparingInt(NPC::mY));
      return var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onNexusEnable(NexusEnableEvent var1) {
      this.hI();
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onNexusReload(NexusReloadEvent var1) {
      this.hI();
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onCreate(NPCCreateEvent var1) {
      this.t(var1.getNPC());
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onRemove(NPCRemoveEvent var1) {
      this.u(var1.getNPC());
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onRename(NPCRenameEvent var1) {
      this.b(var1.lB(), var1.getNPC().iE());
      this.a(var1.lA(), var1.getNPC().iE());
      this.v(var1.getNPC());
   }

   fJ bi(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         NPC var2 = this.bj(var1);
         if (var2 != null) {
            return fJ.w(var2);
         } else {
            try {
               NPC var3 = this.ans.get(UUID.fromString(var1));
               if (var3 != null) {
                  return fJ.w(var3);
               }
            } catch (IllegalArgumentException var4) {
            }

            return this.b(this.anq.get(this.normalize(var1)));
         }
      } else {
         return fJ.hJ();
      }
   }

   List<String> a(String var1, int var2) {
      String var3 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      LinkedHashSet var4 = new LinkedHashSet();

      for (NPC var6 : this.ans.values()) {
         String var7 = s(var6);
         String var8 = bk(var6.jx());
         if (this.anv && var7.toLowerCase(Locale.ROOT).startsWith(var3)) {
            var4.add(var7);
         }

         if (this.anu
            && !var8.isEmpty()
            && var8.indexOf(32) < 0
            && var8.indexOf(9) < 0
            && !var8.equalsIgnoreCase(var7)
            && var8.toLowerCase(Locale.ROOT).startsWith(var3)) {
            var4.add(var8);
         }
      }

      ArrayList var9 = new ArrayList(var4);
      Collections.sort(var9, String.CASE_INSENSITIVE_ORDER);
      return var9.size() > var2 ? new ArrayList<>(var9.subList(0, var2)) : var9;
   }

   void b(YamlConfiguration var1) {
      this.anv = var1 == null || var1.getBoolean(anw, true);
      this.anu = var1 == null || var1.getBoolean(anx, true);
   }

   List<fK> hH() {
      ArrayList var1 = new ArrayList<>(this.ant.values());
      Collections.sort(var1, Comparator.comparing(fK::hO, String.CASE_INSENSITIVE_ORDER));
      return var1;
   }

   NPC bj(String var1) {
      if (var1 == null) {
         return null;
      } else {
         UUID var2 = this.anr.get(this.normalize(var1));
         return var2 == null ? null : this.ans.get(var2);
      }
   }

   NPC h(UUID var1) {
      return var1 == null ? null : this.ans.get(var1);
   }

   boolean a(String var1, NPC var2) {
      NPC var3 = this.bj(var1);
      return var3 == null || var3 == var2;
   }

   void q(NPC var1) {
      if (var1 != null) {
         UUID var2 = var1.iE();

         for (Entry var4 : this.anr.entrySet()) {
            if (var2.equals(var4.getValue())) {
               this.anr.remove(var4.getKey(), var2);
            }
         }

         this.t(var1);
      }
   }

   boolean h(NPC var1, String var2) {
      String var3 = this.normalize(var2);
      if (var3.isEmpty()) {
         return false;
      } else {
         UUID var4 = var1.iE();
         UUID var5 = this.anr.putIfAbsent(var3, var4);
         if (var5 != null && !var4.equals(var5)) {
            return false;
         } else {
            try {
               var1.mU().f(any, var2);
            } catch (RuntimeException var8) {
               if (var5 == null) {
                  this.anr.remove(var3, var4);
               }

               throw var8;
            }

            for (Entry var7 : this.anr.entrySet()) {
               if (var4.equals(var7.getValue()) && !var3.equals(var7.getKey())) {
                  this.anr.remove(var7.getKey(), var4);
               }
            }

            this.v(var1);
            return true;
         }
      }
   }

   String r(NPC var1) {
      if (var1 == null) {
         return "";
      } else {
         fK var2 = this.ant.get(var1.iE());
         return var2 == null ? s(var1) : var2.hO();
      }
   }

   static String s(NPC var0) {
      String var1 = var0.mU().l1(any);
      if (var1 != null && !var1.trim().isEmpty()) {
         return var1.trim();
      } else {
         String var2 = bk(var0.jx()).replaceAll(anz, anA);
         return var2.isEmpty() ? anB + var0.mY() : var2;
      }
   }

   private <K> void a(ConcurrentMap<K, Set<UUID>> var1, K var2, UUID var3) {
      var1.computeIfAbsent(var2, var0 -> ConcurrentHashMap.newKeySet()).add(var3);
   }

   private void a(String var1, UUID var2) {
      String var3 = this.normalize(var1);
      if (!var3.isEmpty()) {
         this.a(this.anq, var3, var2);
      }

      String var4 = this.normalize(bk(var1));
      if (!var4.isEmpty() && !var4.equals(var3)) {
         this.a(this.anq, var4, var2);
      }
   }

   private String normalize(String var1) {
      return var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
   }

   private static String bk(String var0) {
      String var1 = ChatColor.stripColor(var0);
      return var1 == null ? "" : var1.trim();
   }

   private void t(NPC var1) {
      if (var1 != null) {
         UUID var2 = var1.iE();
         this.ans.put(var2, var1);
         this.a(var1.jx(), var2);
         String var3 = s(var1);
         String var4 = var3;
         int var5 = 2;

         for (UUID var6 = this.anr.putIfAbsent(this.normalize(var3), var2);
            var6 != null && !var2.equals(var6);
            var6 = this.anr.putIfAbsent(this.normalize(var4), var2)
         ) {
            var4 = var3 + anC + var5++;
         }

         if (!var4.equals(var1.mU().l1(any))) {
            var1.mU().f(any, var4);
         }

         this.v(var1);
      }
   }

   private void hI() {
      this.clear();
      this.hF();
   }

   private <K> void b(ConcurrentMap<K, Set<UUID>> var1, K var2, UUID var3) {
      Set var4 = (Set)var1.get(var2);
      if (var4 != null) {
         var4.remove(var3);
         if (var4.isEmpty()) {
            var1.remove(var2, var4);
         }
      }
   }

   private void b(String var1, UUID var2) {
      String var3 = this.normalize(var1);
      if (!var3.isEmpty()) {
         this.b(this.anq, var3, var2);
      }

      String var4 = this.normalize(bk(var1));
      if (!var4.isEmpty() && !var4.equals(var3)) {
         this.b(this.anq, var4, var2);
      }
   }

   private fJ b(Set<UUID> var1) {
      if (var1 != null && !var1.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (UUID var4 : var1) {
            NPC var5 = this.ans.get(var4);
            if (var5 != null) {
               var2.add(var5);
            }
         }

         if (var2.isEmpty()) {
            return fJ.hJ();
         } else {
            Collections.sort(var2, Comparator.comparingInt(NPC::mY));
            return var2.size() == 1 ? fJ.w((NPC)var2.get(0)) : fJ.b(var2);
         }
      } else {
         return fJ.hJ();
      }
   }

   private void u(NPC var1) {
      if (var1 != null) {
         UUID var2 = var1.iE();
         this.ans.remove(var2, var1);
         this.ant.remove(var2);
         this.b(var1.jx(), var2);

         for (Entry var4 : this.anr.entrySet()) {
            if (var2.equals(var4.getValue())) {
               this.anr.remove(var4.getKey(), var2);
            }
         }
      }
   }

   private void v(NPC var1) {
      MobType var2 = var1.n(MobType.class);
      EntityType var3 = var2 == null ? EntityType.PLAYER : var2.getType();
      this.ant.put(var1.iE(), new fK(var1.iE(), s(var1), bk(var1.jx()), var3));
   }
}
