package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

final class fA {
   private static final Decoder akn = Base64.getUrlDecoder();
   private static final Encoder ako = Base64.getUrlEncoder().withoutPadding();
   private static final Pattern akp = Pattern.compile(fA.akE, 2);
   private static final Pattern akq = Pattern.compile(fA.akF);
   private final eV akr;
   private final File aks;
   private final ConcurrentMap<UUID, ConcurrentMap<String, String>> akt = new ConcurrentHashMap<>();

   fA(fw var1, eV var2) {
      this.akr = var2;
      this.aks = new File(var1.getDataFolder(), aku);
      this.a(var2.a(this.aks));
   }

   void a(UUID var1, NPC var2, String var3) {
      ConcurrentMap var4 = this.akt.get(var1);
      if (var4 != null) {
         if (var3 != null && !var3.isEmpty()) {
            var4.remove(this.c(var2, this.bd(var3)));
         } else {
            String var5 = this.c(var2, "");
            var4.keySet().removeIf(var1x -> var1x.startsWith(var5));
         }

         if (var4.isEmpty()) {
            this.akt.remove(var1, var4);
         }

         this.fY();
      }
   }

   String a(String var1, Player var2, NPC var3) {
      if (var1 != null && !var1.isEmpty()) {
         Matcher var4 = akp.matcher(var1);
         StringBuffer var5 = new StringBuffer();

         while (var4.find()) {
            String var6 = this.a(var2.getUniqueId(), var3, var4.group(1), "");
            var4.appendReplacement(var5, Matcher.quoteReplacement(var6));
         }

         var4.appendTail(var5);
         return var5.toString();
      } else {
         return var1 == null ? "" : var1;
      }
   }

   String a(UUID var1, NPC var2, String var3, String var4) {
      ConcurrentMap var5 = this.akt.get(var1);
      return var5 == null ? var4 : var5.getOrDefault(this.c(var2, this.bd(var3)), var4);
   }

   int a(UUID var1, NPC var2, String var3, int var4) {
      try {
         return Integer.parseInt(this.a(var1, var2, var3, Integer.toString(var4)));
      } catch (NumberFormatException var6) {
         return var4;
      }
   }

   long a(UUID var1, NPC var2, String var3, long var4) {
      String var6 = this.c(var2, this.bd(var3));
      ConcurrentMap var7 = this.akt.computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>());
      long[] var8 = new long[1];
      var7.compute(var6, (var3x, var4x) -> {
         long var5;
         try {
            var5 = Long.parseLong(var4x == null ? akD : var4x);
         } catch (NumberFormatException var8x) {
            var5 = 0L;
         }

         var8[0] = var5 + var4;
         return Long.toString(var8[0]);
      });
      this.fY();
      return var8[0];
   }

   boolean bc(String var1) {
      return var1 != null && akq.matcher(var1).matches();
   }

   void b(UUID var1, NPC var2, String var3, String var4) {
      String var5 = this.bd(var3);
      if (!this.bc(var5)) {
         throw new IllegalArgumentException(akv);
      } else if (var4 == null) {
         this.a(var1, var2, var5);
      } else {
         this.akt.computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>()).put(this.c(var2, var5), var4);
         this.fY();
      }
   }

   private void fY() {
      this.akr.a(akw, this.aks, this::fZ);
   }

   private void a(YamlConfiguration var1) {
      ConfigurationSection var2 = var1.getConfigurationSection(akx);
      if (var2 != null) {
         for (String var4 : var2.getKeys(false)) {
            UUID var5;
            try {
               var5 = UUID.fromString(var4);
            } catch (IllegalArgumentException var13) {
               continue;
            }

            ConfigurationSection var6 = var2.getConfigurationSection(var4 + aky);
            if (var6 != null) {
               ConcurrentHashMap var7 = new ConcurrentHashMap();

               for (String var9 : var6.getKeys(false)) {
                  try {
                     String var10 = new String(akn.decode(var9), StandardCharsets.UTF_8);
                     Object var11 = var6.get(var9);
                     if (var11 != null && this.be(var10)) {
                        var7.put(var10, var11.toString());
                     }
                  } catch (IllegalArgumentException var12) {
                  }
               }

               if (!var7.isEmpty()) {
                  this.akt.put(var5, var7);
               }
            }
         }
      }
   }

   private String bd(String var1) {
      return var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
   }

   private String c(NPC var1, String var2) {
      return akz + var1.iE() + akA + var2;
   }

   private boolean be(String var1) {
      return var1 != null && var1.length() <= 160 && var1.startsWith(akz);
   }

   private Map<String, Object> fZ() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(akB, 1);
      LinkedHashMap var2 = new LinkedHashMap();

      for (Entry var4 : this.akt.entrySet()) {
         LinkedHashMap var5 = new LinkedHashMap();

         for (Entry var7 : ((ConcurrentMap)var4.getValue()).entrySet()) {
            var5.put(ako.encodeToString(((String)var7.getKey()).getBytes(StandardCharsets.UTF_8)), var7.getValue());
         }

         LinkedHashMap var8 = new LinkedHashMap();
         var8.put(akC, var5);
         var2.put(((UUID)var4.getKey()).toString(), var8);
      }

      var1.put(akx, var2);
      return var1;
   }
}
