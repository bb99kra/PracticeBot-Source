package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class nY {
   private static JavaPlugin cql;
   private static FileConfiguration cqm;
   private static String prefix = "";
   private static final String cqn = "&cMessage not found: ";

   private static void a(JavaPlugin var0, String var1) {
      if (var0 instanceof PracticeBotPlugin var2) {
         var2.cj(var1);
      }
   }

   public static void b(JavaPlugin var0) {
      cql = var0;
      File var1 = new File(var0.getDataFolder(), "messages.yml");
      cqm = wd.a(var0, var1, "messages.yml");
      prefix = cO(cqm.getString("prefix", "&7[&bPracticeBot&7] "));
      a(var0, "Messages loaded successfully.");
   }

   public static void hs() {
      if (cql == null) {
         throw new IllegalStateException("MessageManager not initialized. Call load() first.");
      } else {
         b(cql);
      }
   }

   public static String cK(String var0) {
      String var1 = cqm.getString(var0);
      return var1 == null ? prefix + cO("&cMessage not found: " + var0) : prefix + cO(var1);
   }

   public static String d(String var0, String... var1) {
      String var2 = cqm.getString(var0);
      if (var2 == null) {
         return prefix + cO("&cMessage not found: " + var0);
      } else {
         var2 = g(var2, var1);
         return prefix + cO(var2);
      }
   }

   public static String cL(String var0) {
      String var1 = cqm.getString(var0);
      return var1 == null ? cO("&cMessage not found: " + var0) : cO(var1);
   }

   public static String e(String var0, String... var1) {
      String var2 = cqm.getString(var0);
      if (var2 == null) {
         return cO("&cMessage not found: " + var0);
      } else {
         var2 = g(var2, var1);
         return cO(var2);
      }
   }

   public static List<String> cM(String var0) {
      return !cqm.isList(var0) ? Collections.emptyList() : cqm.getStringList(var0).stream().map(nY::cO).collect(Collectors.toList());
   }

   public static List<String> f(String var0, String... var1) {
      return !cqm.isList(var0) ? Collections.emptyList() : cqm.getStringList(var0).stream().map(var1x -> cO(g(var1x, var1))).collect(Collectors.toList());
   }

   public static String Ax() {
      return prefix;
   }

   public static boolean cN(String var0) {
      return cqm.contains(var0);
   }

   public static String y(String var0, String var1) {
      return cqm.getString(var0, var1);
   }

   public static String z(String var0, String var1) {
      if (var0 != null && !var0.isBlank()) {
         String var2 = cqm == null ? null : cqm.getString("placeholder-labels." + var0);
         return cO(var2 == null ? var1 : var2);
      } else {
         return cO(var1 == null ? "" : var1);
      }
   }

   private static String g(String var0, String... var1) {
      if (var1 != null && var1.length >= 2) {
         for (byte var2 = 0; var2 < var1.length - 1; var2 += 2) {
            String var3 = var1[var2];
            String var4 = var1[var2 + 1];
            if (var3 != null && var4 != null) {
               var0 = var0.replace(var3, var4);
            }
         }

         return var0;
      } else {
         return var0;
      }
   }

   private static String cO(String var0) {
      return wc.cO(var0);
   }
}
