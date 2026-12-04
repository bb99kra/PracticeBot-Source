package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;

final class fl {
   private static final int aet = 50;
   private final eV aeu;
   private final Map<UUID, Deque<fm>> aev = new LinkedHashMap<>();
   private final File aew;
   private final fI aex;
   private final AtomicLong aey = new AtomicLong();
   private final Map<UUID, fm> aez = new LinkedHashMap<>();

   fl(fw var1, eV var2, fI var3) {
      this.aeu = var2;
      this.aex = var3;
      this.aew = new File(var1.getDataFolder(), aeA);
      this.a(var2.a(this.aew));
   }

   synchronized fm a(NPC var1, CommandSender var2, String var3) {
      MemoryDataKey var4 = new MemoryDataKey();
      var1.save(var4);
      Map var5 = this.a(var4.on());
      Deque var6 = this.aev.computeIfAbsent(var1.iE(), var0 -> new ArrayDeque<>());
      fm var7 = (fm)var6.peekLast();
      if (var7 != null && var7.aeX.equals(var5)) {
         return var7;
      } else {
         fm var8 = new fm(this.aey.incrementAndGet(), System.currentTimeMillis(), this.h(var2), var3, var5);
         var6.addLast(var8);

         while (var6.size() > 50) {
            var6.removeFirst();
         }

         this.fY();
         return var8;
      }
   }

   synchronized void a(NPC var1, CommandSender var2) {
      fm var3 = this.aez.remove(var1.iE());
      if (var3 == null) {
         throw new IllegalStateException(aeB);
      } else {
         this.a(var1, var2, aeC + var3.aeY);
         this.fY();
      }
   }

   synchronized boolean g(NPC var1) {
      return this.aez.containsKey(var1.iE());
   }

   synchronized List<fm> h(NPC var1) {
      Deque var2 = this.aev.get(var1.iE());
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList(var2);
         Collections.reverse(var3);
         return Collections.unmodifiableList(var3);
      }
   }

   synchronized fm a(NPC var1, long var2, CommandSender var4) {
      Deque var5 = this.aev.get(var1.iE());
      if (var5 == null) {
         return null;
      } else {
         for (fm var7 : var5) {
            if (var7.aeZ == var2) {
               this.a(var1, var4, aeD + var2);
               this.a(var1, var7);
               this.fY();
               return var7;
            }
         }

         return null;
      }
   }

   synchronized void b(NPC var1, CommandSender var2, String var3) {
      MemoryDataKey var4 = new MemoryDataKey();
      var1.save(var4);
      this.aez
         .put(var1.iE(), new fm(0L, System.currentTimeMillis(), this.h(var2), var3 != null && !var3.trim().isEmpty() ? var3.trim() : aeE, this.a(var4.on())));
      this.fY();
   }

   synchronized fm b(NPC var1, CommandSender var2) {
      Deque var3 = this.aev.get(var1.iE());
      if (var3 != null && !var3.isEmpty()) {
         fm var4 = (fm)var3.removeLast();
         this.a(var1, var4);
         this.fY();
         return var4;
      } else {
         return null;
      }
   }

   synchronized fm i(NPC var1) {
      fm var2 = this.aez.remove(var1.iE());
      if (var2 == null) {
         return null;
      } else {
         this.a(var1, var2);
         this.fY();
         return var2;
      }
   }

   private String h(CommandSender var1) {
      if (var1 == null) {
         return aeF;
      } else {
         return var1 instanceof Entity ? var1.getName() + aeG + ((Entity)var1).getUniqueId() : var1.getName();
      }
   }

   private Map<String, Object> a(Map<String, Object> var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : var1.entrySet()) {
         Object var5 = var4.getValue();
         if (var5 instanceof Map) {
            var5 = this.a((Map<String, Object>)var5);
         } else if (var5 instanceof List) {
            var5 = this.a((List<Object>)var5);
         }

         var2.put((String)var4.getKey(), var5);
      }

      return var2;
   }

   private List<Object> a(List<Object> var1) {
      ArrayList var2 = new ArrayList();

      for (Object var4 : var1) {
         if (var4 instanceof Map) {
            var4 = this.a((Map<String, Object>)var4);
         } else if (var4 instanceof List) {
            var4 = this.a((List<Object>)var4);
         }

         var2.add(var4);
      }

      return var2;
   }

   private void fY() {
      this.aeu.a(aeH, this.aew, this::fZ);
   }

   private void a(YamlConfiguration var1) {
      this.aey.set(Math.max(0L, var1.getLong(aeI, 0L)));
      ConfigurationSection var2 = var1.getConfigurationSection(aeJ);
      if (var2 != null) {
         Iterator var3 = var2.getKeys(false).iterator();

         label69:
         while (true) {
            String var4;
            UUID var5;
            while (true) {
               if (!var3.hasNext()) {
                  break label69;
               }

               var4 = (String)var3.next();

               try {
                  var5 = UUID.fromString(var4);
                  break;
               } catch (IllegalArgumentException var14) {
               }
            }

            List var6 = var2.getMapList(var4 + aeK);
            ArrayDeque var7 = new ArrayDeque();

            for (Map var9 : var6) {
               Object var10 = var9.get(aeL);
               if (var10 instanceof Map) {
                  long var11 = this.q(var9.get(aeM));
                  this.aey.accumulateAndGet(var11, Math::max);
                  var7.addLast(new fm(var11, this.q(var9.get(aeN)), this.r(var9.get(aeO)), this.r(var9.get(aeP)), this.a((Map<String, Object>)var10)));
               }
            }

            while (var7.size() > 50) {
               var7.removeFirst();
            }

            if (!var7.isEmpty()) {
               this.aev.put(var5, var7);
            }
         }
      }

      ConfigurationSection var15 = var1.getConfigurationSection(aeQ);
      if (var15 != null) {
         for (String var17 : var15.getKeys(false)) {
            try {
               UUID var18 = UUID.fromString(var17);
               ConfigurationSection var19 = var15.getConfigurationSection(var17);
               if (var19 != null && var19.get(aeL) instanceof Map) {
                  this.aez
                     .put(
                        var18,
                        new fm(0L, var19.getLong(aeN), var19.getString(aeO, aeF), var19.getString(aeP, aeE), this.a((Map<String, Object>)var19.get(aeL)))
                     );
               }
            } catch (IllegalArgumentException var13) {
            }
         }
      }
   }

   private long q(Object var1) {
      return var1 instanceof Number ? ((Number)var1).longValue() : 0L;
   }

   private void a(NPC var1, fm var2) {
      boolean var3 = var1.nv();
      if (var3) {
         var1.a(DespawnReason.RELOAD);
      }

      MemoryDataKey var4 = new MemoryDataKey(this.a(var2.aeX));
      HashSet var5 = new HashSet();
      String var6 = var4.getString(aeR);
      if (!var6.isEmpty()) {
         for (String var10 : var6.split(aeS)) {
            if (!var10.isEmpty()) {
               var5.add(var10);
            }
         }
      }

      ArrayList var11 = new ArrayList();

      for (Trait var14 : var1.nd()) {
         var11.add(var14);
      }

      for (Trait var15 : var11) {
         if (!var5.contains(var15.getName())) {
            var1.p((Class<? extends Trait>)var15.getClass());
         }
      }

      var1.load(var4);
      this.aex.q(var1);
   }

   private Map<String, Object> fZ() {
      synchronized (this) {
         LinkedHashMap var2 = new LinkedHashMap();
         var2.put(aeT, 1);
         var2.put(aeI, this.aey.get());
         LinkedHashMap var3 = new LinkedHashMap();

         for (Entry var5 : this.aev.entrySet()) {
            ArrayList var6 = new ArrayList();

            for (fm var8 : (Deque)var5.getValue()) {
               var6.add(var8.hm());
            }

            LinkedHashMap var14 = new LinkedHashMap();
            var14.put(aeU, var6);
            var3.put(((UUID)var5.getKey()).toString(), var14);
         }

         var2.put(aeJ, var3);
         LinkedHashMap var11 = new LinkedHashMap();

         for (Entry var13 : this.aez.entrySet()) {
            var11.put(((UUID)var13.getKey()).toString(), ((fm)var13.getValue()).hm());
         }

         var2.put(aeQ, var11);
         return var2;
      }
   }

   private String r(Object var1) {
      return var1 == null ? "" : var1.toString();
   }
}
