package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

public final class uD {
   private static final Pattern dqg = Pattern.compile("[a-z0-9_-]+");
   private static final long dqh = 20L;
   private final PracticeBotPlugin dqi;
   private final File dqj;
   private final Map<UUID, Map<String, Long>> dqk = new ConcurrentHashMap<>();
   private final AtomicBoolean dql = new AtomicBoolean();
   private volatile ScheduledTask dqm;

   public uD(PracticeBotPlugin var1) {
      this(var1, new File(var1.getDataFolder(), "template_kills.yml"));
   }

   uD(PracticeBotPlugin var1, File var2) {
      this.dqi = var1;
      this.dqj = var2;
   }

   public void rJ() {
      this.dqk.clear();
      if (this.dqj.isFile()) {
         YamlConfiguration var1 = YamlConfiguration.loadConfiguration(this.dqj);
         ConfigurationSection var2 = var1.getConfigurationSection("players");
         if (var2 != null) {
            for (String var4 : var2.getKeys(false)) {
               UUID var5;
               try {
                  var5 = UUID.fromString(var4);
               } catch (IllegalArgumentException var13) {
                  continue;
               }

               ConfigurationSection var6 = var2.getConfigurationSection(var4 + ".kills");
               if (var6 != null) {
                  ConcurrentHashMap var7 = new ConcurrentHashMap();

                  for (String var9 : var6.getKeys(false)) {
                     String var10 = normalizeTemplateKey(var9);
                     long var11 = Math.max(0L, var6.getLong(var9));
                     if (!var10.isEmpty() && var11 > 0L) {
                        var7.put(var10, var11);
                     }
                  }

                  if (!var7.isEmpty()) {
                     this.dqk.put(var5, var7);
                  }
               }
            }
         }
      }
   }

   public long f(UUID var1, String var2) {
      String var3 = normalizeTemplateKey(var2);
      if (var1 != null && !var3.isEmpty()) {
         Map var4 = this.dqk.get(var1);
         return var4 == null ? 0L : Math.max(0L, var4.getOrDefault(var3, 0L));
      } else {
         return 0L;
      }
   }

   public Map<String, Long> bg(UUID var1) {
      if (var1 == null) {
         return Map.of();
      } else {
         Map var2 = this.dqk.get(var1);
         if (var2 != null && !var2.isEmpty()) {
            LinkedHashMap var3 = new LinkedHashMap();
            var2.entrySet()
               .stream()
               .filter(var0 -> var0.getValue() != null && (Long)var0.getValue() > 0L)
               .sorted(Entry.comparingByKey())
               .forEach(var1x -> var3.put((String)var1x.getKey(), (Long)var1x.getValue()));
            return Collections.unmodifiableMap(var3);
         } else {
            return Map.of();
         }
      }
   }

   public boolean a(UUID var1, String var2, long var3) {
      String var5 = normalizeTemplateKey(var2);
      if (var1 != null && !var5.isEmpty() && var3 >= 0L) {
         if (var3 == 0L) {
            Map var6 = this.dqk.get(var1);
            if (var6 != null) {
               var6.remove(var5);
               if (var6.isEmpty()) {
                  this.dqk.remove(var1, var6);
               }
            }
         } else {
            this.dqk.computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>()).put(var5, var3);
         }

         this.Ov();
         return true;
      } else {
         return false;
      }
   }

   public boolean g(UUID var1, String var2) {
      String var3 = normalizeTemplateKey(var2);
      if (var1 != null && !var3.isEmpty()) {
         Map var4 = this.dqk.get(var1);
         if (var4 != null && var4.remove(var3) != null) {
            if (var4.isEmpty()) {
               this.dqk.remove(var1, var4);
            }

            this.Ov();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public int bh(UUID var1) {
      if (var1 == null) {
         return 0;
      } else {
         Map var2 = this.dqk.remove(var1);
         if (var2 != null && !var2.isEmpty()) {
            this.Ov();
            return var2.size();
         } else {
            return 0;
         }
      }
   }

   public int Os() {
      int var1 = this.dqk.values().stream().mapToInt(Map::size).sum();
      if (var1 > 0) {
         this.dqk.clear();
         this.Ov();
      }

      return var1;
   }

   public int eO(String var1) {
      String var2 = normalizeTemplateKey(var1);
      if (var2.isEmpty()) {
         return 0;
      } else {
         int var3 = 0;

         for (Entry var5 : this.dqk.entrySet()) {
            Map var6 = (Map)var5.getValue();
            if (var6.remove(var2) != null) {
               var3++;
            }

            if (var6.isEmpty()) {
               this.dqk.remove(var5.getKey(), var6);
            }
         }

         if (var3 > 0) {
            this.Ov();
         }

         return var3;
      }
   }

   public int Ot() {
      return this.dqk.size();
   }

   public int Ou() {
      return this.dqk.values().stream().mapToInt(Map::size).sum();
   }

   public void h(UUID var1, String var2) {
      String var3 = normalizeTemplateKey(var2);
      if (var1 != null && !var3.isEmpty()) {
         this.dqk
            .computeIfAbsent(var1, var0 -> new ConcurrentHashMap<>())
            .compute(var3, (var0, var1x) -> var1x == null ? 1L : (var1x == Long.MAX_VALUE ? Long.MAX_VALUE : var1x + 1L));
         this.Ov();
      }
   }

   public void shutdown() {
      ScheduledTask var1 = this.dqm;
      if (var1 != null) {
         var1.cancel();
         this.dqm = null;
      }

      this.dql.set(false);
      this.Ow();
   }

   private void Ov() {
      if (this.dqi != null && this.dqi.BD() != null && this.dql.compareAndSet(false, true)) {
         this.dqm = this.dqi.BD().d(() -> {
            this.dqm = null;
            this.dql.set(false);
            this.Ow();
         }, 20L);
      }
   }

   synchronized void Ow() {
      YamlConfiguration var1 = new YamlConfiguration();
      var1.set("data-version", 1);

      for (Entry var3 : this.dqk.entrySet()) {
         String var4 = "players." + var3.getKey() + ".kills.";

         for (Entry var6 : ((Map)var3.getValue()).entrySet()) {
            long var7 = Math.max(0L, (Long)var6.getValue());
            if (var7 > 0L) {
               var1.set(var4 + (String)var6.getKey(), var7);
            }
         }
      }

      File var12 = this.dqj.getParentFile();
      if (var12 != null && !var12.exists() && !var12.mkdirs() && !var12.isDirectory()) {
         this.eP("Could not create the template kill statistics directory.");
      } else {
         File var13 = new File(this.dqj.getParentFile(), this.dqj.getName() + ".tmp");

         try {
            Files.writeString(var13.toPath(), var1.saveToString(), StandardCharsets.UTF_8);

            try {
               Files.move(var13.toPath(), this.dqj.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var10) {
               Files.move(var13.toPath(), this.dqj.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var11) {
            this.eP("Could not save template kill statistics: " + var11.getMessage());

            try {
               Files.deleteIfExists(var13.toPath());
            } catch (IOException var9) {
            }
         }
      }
   }

   static String normalizeTemplateKey(String var0) {
      String var1 = var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
      return dqg.matcher(var1).matches() ? var1 : "";
   }

   private void eP(String var1) {
      if (this.dqi != null) {
         this.dqi.getLogger().warning(var1);
      }
   }
}
