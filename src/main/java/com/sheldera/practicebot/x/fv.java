package com.sheldera.practicebot.x;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

final class fv {
   final String ajr;
   final String ajs;
   final String ajt;
   final String aju;
   final String prefix;
   final Map<String, String> ajv;
   final String ajw;
   final Map<String, String> ajx;
   final String ajy;
   final String ajz;
   final String ajA;

   private fv(
      String var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      Map<String, String> var10,
      Map<String, String> var11
   ) {
      this.prefix = var1;
      this.ajt = var2;
      this.ajs = var3;
      this.ajr = var4;
      this.ajw = var5;
      this.aju = var6;
      this.ajz = var7;
      this.ajA = var8;
      this.ajy = var9;
      this.ajv = Collections.unmodifiableMap(var10);
      this.ajx = Collections.unmodifiableMap(var11);
   }

   static fv hv() {
      return new fv(ajB, ajC, ajD, ajE, ajF, ajG, ajH, ajI, ajJ, new LinkedHashMap<>(), new LinkedHashMap<>());
   }

   static fv c(YamlConfiguration var0) {
      fv var1 = hv();
      return new fv(
         var0.getString(ajK, var1.prefix),
         var0.getString(ajL, var1.ajt),
         var0.getString(ajM, var1.ajs),
         var0.getString(ajN, var1.ajr),
         var0.getString(ajO, var1.ajw),
         var0.getString(ajP, var1.aju),
         var0.getString(ajQ, var1.ajz),
         var0.getString(ajR, var1.ajA),
         var0.getString(ajS, var1.ajy),
         a(var0.getConfigurationSection(ajT)),
         a(var0.getConfigurationSection(ajU))
      );
   }

   private static Map<String, String> a(ConfigurationSection var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 == null) {
         return var1;
      } else {
         for (Entry var3 : var0.getValues(true).entrySet()) {
            if (!(var3.getValue() instanceof ConfigurationSection) && var3.getValue() != null) {
               var1.put((String)var3.getKey(), String.valueOf(var3.getValue()));
            }
         }

         return var1;
      }
   }
}
