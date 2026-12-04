package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCLeftClickEvent;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

final class eH implements Listener {
   private static final Decoder MY = Base64.getUrlDecoder();
   private static final Encoder MZ = Base64.getUrlEncoder().withoutPadding();
   private final eV Na;
   private final File Nb;
   private final ConcurrentMap<String, LongAdder> Nc = new ConcurrentHashMap<>();

   eH(fw var1, eV var2) {
      this.Na = var2;
      this.Nb = new File(var1.getDataFolder(), Nd);
      this.a(var2.a(this.Nb));
      lr.b((var1x, var2x) -> this.ae(var1x));
   }

   void fQ() {
      lr.b(null);
      this.Na.b(Ne, this.Nb, this::fZ);
      this.Nc.clear();
   }

   List<eI> w0(int var1) {
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : this.Nc.entrySet()) {
         String[] var5 = ((String)var4.getKey()).split(Nf, 3);
         if (var5.length == 3 && var5[0].equals(Ng)) {
            eJ var6 = var2.computeIfAbsent(var5[1], eJ::new);
            var6.b(var5[2], ((LongAdder)var4.getValue()).sum());
         }
      }

      ArrayList var7 = new ArrayList();

      for (eJ var9 : var2.values()) {
         var7.add(var9.gi());
      }

      var7.sort(Comparator.comparingLong(eI::gh).reversed());
      return var7.subList(0, Math.min(Math.max(0, var1), var7.size()));
   }

   void a(NPC var1, String var2) {
      this.a(this.b(var1, Nh + this.normalize(var2)), 1L);
   }

   void ae(String var1) {
      this.a(this.d(var1, Ni), 1L);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onLeftClick(NPCLeftClickEvent var1) {
      if (!lt.e1(var1.getNPC())) {
         this.a(this.b(var1.getNPC(), Nj), 1L);
         this.a(this.b(var1.getNPC(), Nk), 1L);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onRightClick(NPCRightClickEvent var1) {
      if (!lt.e1(var1.getNPC())) {
         this.a(this.b(var1.getNPC(), Nl), 1L);
         this.a(this.b(var1.getNPC(), Nk), 1L);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onShopPurchase(jg var1) {
      ja var2 = var1.qZ();
      this.a(this.d(var2.jx(), Nm), 1L);
      Optional var3 = var2.qK();
      if (var3.isPresent()) {
         this.a(this.b((NPC)var3.get(), Nn), 1L);
      }
   }

   eI c(NPC var1) {
      String var2 = var1.iE().toString();
      eJ var3 = new eJ(var2);
      String var4 = No + var2 + Np;

      for (Entry var6 : this.Nc.entrySet()) {
         if (((String)var6.getKey()).startsWith(var4)) {
            var3.b(((String)var6.getKey()).substring(var4.length()), ((LongAdder)var6.getValue()).sum());
         }
      }

      long var9 = this.af(this.d(var1.iE().toString(), Ni));
      long var7 = this.af(this.d(var1.iE().toString(), Nm));
      var3.Ny = var9;
      var3.Nz = Math.max(var3.Nz, var7);
      return var3.gi();
   }

   private void fY() {
      this.Na.a(Ne, this.Nb, this::fZ);
   }

   private void a(String var1, long var2) {
      this.Nc.computeIfAbsent(var1, var0 -> new LongAdder()).add(var2);
      this.fY();
   }

   private void a(YamlConfiguration var1) {
      ConfigurationSection var2 = var1.getConfigurationSection(Nq);
      if (var2 != null) {
         for (String var4 : var2.getKeys(false)) {
            try {
               String var5 = new String(MY.decode(var4), StandardCharsets.UTF_8);
               long var6 = var2.getLong(var4);
               if (var6 > 0L && var5.length() <= 256) {
                  LongAdder var8 = new LongAdder();
                  var8.add(var6);
                  this.Nc.put(var5, var8);
               }
            } catch (IllegalArgumentException var9) {
            }
         }
      }
   }

   private String normalize(String var1) {
      return var1 == null ? Nr : var1.toLowerCase(Locale.ROOT).replace('|', '_');
   }

   private String b(NPC var1, String var2) {
      return No + var1.iE() + Np + var2;
   }

   private String d(String var1, String var2) {
      return Ns + this.normalize(var1) + Np + var2;
   }

   private Map<String, Object> fZ() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(Nt, 1);
      LinkedHashMap var2 = new LinkedHashMap();
      ArrayList var3 = new ArrayList<>(this.Nc.keySet());
      Collections.sort(var3);

      for (String var5 : var3) {
         long var6 = this.Nc.get(var5).sum();
         if (var6 > 0L) {
            var2.put(MZ.encodeToString(var5.getBytes(StandardCharsets.UTF_8)), var6);
         }
      }

      var1.put(Nq, var2);
      return var1;
   }

   private long af(String var1) {
      LongAdder var2 = this.Nc.get(var1);
      return var2 == null ? 0L : var2.sum();
   }
}
