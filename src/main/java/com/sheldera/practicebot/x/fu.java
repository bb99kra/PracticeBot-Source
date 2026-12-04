package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;

final class fu {
   private static final String aiV = nL.h("mI1pJA0zOqidjYn/UAbCy78mialjjj6rtSq+EchOCh+ANCHzTn6SWOK9l2F91rr9HsX3aqsFL1ytDjA=", -633268642);
   private static final String aiW = nL.h("j7EY0ZowE3xPc8lKFF29ZYjSxU/xD35RfLAJE398p4c=", 1217072352);
   private static final String aiX = nL.h("W2BQBpdjenNPSz9J", 636708750);
   private final File aiY;
   private final fw aiZ;
   private volatile fv aja = fv.hv();

   fu(fw var1) {
      this.aiZ = var1;
      this.aiY = new File(var1.getDataFolder(), ajb);
      this.hs();
   }

   String az(String var1) {
      String var2 = var1 == null ? "" : var1;
      if (var2.length() > 45) {
         var2 = var2.substring(0, 45);
      }

      String var3 = this.a(this.aja.ajs, Collections.singletonMap(ajc, bb(var2)));
      return ChatColor.translateAlternateColorCodes('&', this.ba(var3));
   }

   String p(String var1) {
      return this.a(this.aja.ajt, Collections.singletonMap(ajc, bb(var1)));
   }

   String prefix() {
      return this.aja.prefix;
   }

   void hs() {
      try {
         if (!this.aiY.exists()) {
            this.ht();
         }

         YamlConfiguration var1 = YamlConfiguration.loadConfiguration(this.aiY);

         try (InputStream var2 = this.hu()) {
            if (var2 != null) {
               YamlConfiguration var3 = YamlConfiguration.loadConfiguration(new InputStreamReader(var2, StandardCharsets.UTF_8));
               var1.setDefaults(var3);
               var1.options().copyDefaults(true);
               var1.save(this.aiY);
            }
         }

         this.aja = fv.c(var1);
      } catch (RuntimeException | IOException var7) {
         this.aiZ.getLogger().warning(ajd + var7.getMessage());
      }
   }

   private void ht() {
      try (InputStream var1 = this.hu()) {
         if (var1 == null) {
            throw new IOException(aje);
         }

         Files.createDirectories(this.aiY.toPath().getParent());
         Files.copy(var1, this.aiY.toPath(), StandardCopyOption.REPLACE_EXISTING);
      }
   }

   private InputStream hu() {
      InputStream var1 = this.aiZ.getResource(ajf);
      return var1 != null ? var1 : this.aiZ.getResource(ajb);
   }

   String ba(String var1) {
      String var2 = var1 == null ? "" : var1;

      for (Entry var4 : this.aja.ajv.entrySet()) {
         var2 = var2.replace((CharSequence)var4.getKey(), (CharSequence)var4.getValue());
      }

      return var2;
   }

   void g(CommandSender var1, String var2) {
      Messaging.a(var1, this.ba(var2));
   }

   void a(CommandSender var1, String var2) {
      LinkedHashMap var3 = new LinkedHashMap();
      var3.put(ajg, this.aja.prefix);
      var3.put(ajh, var2 == null ? "" : var2);
      this.g(var1, this.a(this.aja.ajr, var3));
   }

   void c(CommandSender var1, String var2, String var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(aji, bb(var2));
      var4.put(ajj, bb(var3));
      this.g(var1, this.a(this.aja.aju, var4));
   }

   void a(CommandSender var1, NPC var2, String var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(ajg, this.aja.prefix);
      var4.put(ajk, bb(fI.s(var2)));
      var4.put(ajh, var3 == null ? "" : var3);
      this.g(var1, this.a(this.aja.ajw, var4));
   }

   void d(CommandSender var1, String var2, String var3) {
      LinkedHashMap var4 = new LinkedHashMap();
      var4.put(ajg, this.aja.prefix);
      var4.put(ajl, var2 == null ? "" : var2);
      var4.put(ajm, var3 == null ? "" : var3);
      this.g(var1, this.a(this.aja.ajz, var4));
      this.g(var1, this.a(this.aja.ajA, var4));
      this.g(var1, this.a(this.aja.ajy, var4));
   }

   String a(String var1, String var2, Map<String, String> var3) {
      String var4 = this.aja.ajx.get(var1);
      return this.a(var4 == null ? var2 : var4, var3 == null ? Collections.emptyMap() : var3);
   }

   private String a(String var1, Map<String, String> var2) {
      String var3 = var1 == null ? "" : var1;

      for (Entry var5 : var2.entrySet()) {
         var3 = var3.replace(ajn + (String)var5.getKey() + ajo, (CharSequence)var5.getValue());
      }

      return this.ba(var3);
   }

   private static String bb(String var0) {
      String var1 = ChatColor.stripColor(var0 == null ? "" : var0);
      return var1 == null ? "" : var1.replace(ajp, "").replace(ajq, "");
   }
}
