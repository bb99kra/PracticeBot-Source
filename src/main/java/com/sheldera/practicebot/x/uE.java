package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public final class uE {
   private static final String dqn = "kill-taunts";
   private static final int dqo = 1200;
   private static final long dqp = 3600000L;
   private final PracticeBotPlugin dqq;
   private final Map<UUID, Long> dqr = new ConcurrentHashMap<>();

   public uE(PracticeBotPlugin var1) {
      this.dqq = var1;
   }

   public void r(ud var1, Player var2, nM var3) {
      if (var1 != null && var2 != null && var3 != null) {
         String var4 = this.dqq.BE().y(var1);
         uG var5 = this.eQ(var4);
         if (var5.dqs && !var5.dqz.isEmpty() && ay(var5.dqt)) {
            UUID var6 = var1.iE();
            long var7 = System.currentTimeMillis();
            long var9 = this.dqr.getOrDefault(var6, 0L);
            if (var5.dqw <= 0L || var7 - var9 >= var5.dqw) {
               this.dqr.put(var6, var7);
               this.bz(var7);
               String var11 = var5.dqz.get(ThreadLocalRandom.current().nextInt(var5.dqz.size()));
               String var12 = wc.cO(
                  a(var5.dqy, var11, this.dqq.BE().k(var1), var2.getName(), var4 == null ? "none" : var4, var3.tp().name().toLowerCase(Locale.ROOT))
               );
               UUID var13 = var2.getUniqueId();
               UUID var14 = var2.getWorld().getUID();
               long var15 = am(var5.dqu, var5.dqv);
               this.dqq.BD().b(var2, () -> this.a(var5.dqx, var13, var14, var12), var15);
            }
         }
      }
   }

   public void shutdown() {
      this.dqr.clear();
   }

   private uG eQ(String var1) {
      FileConfiguration var2 = this.dqq.Bs().xl();
      boolean var3 = var2.getBoolean("kill-taunts.enabled", true);
      double var4 = d(var2.getDouble("kill-taunts.chance-percent", 5.0), 0.0, 100.0);
      List var6 = p(var2.getStringList("kill-taunts.messages"));
      if (var1 != null && !var1.isBlank()) {
         String var7 = "kill-taunts.template-overrides." + var1;
         var3 = var2.getBoolean(var7 + ".enabled", var3);
         var4 = d(var2.getDouble(var7 + ".chance-percent", var4), 0.0, 100.0);
         List var8 = p(var2.getStringList(var7 + ".messages"));
         if (!var8.isEmpty()) {
            var6 = var8;
         }
      }

      int var15 = ad(var2.getInt("kill-taunts.delay.min-ticks", 10), 0, 1200);
      int var16 = ad(var2.getInt("kill-taunts.delay.max-ticks", 30), var15, 1200);
      long var9 = Math.min(3600L, Math.max(0L, var2.getLong("kill-taunts.cooldown-seconds", 15L)));
      long var11 = var9 * 1000L;
      uF var13 = uF.parse(var2.getString("kill-taunts.audience", "WORLD"));
      String var14 = var2.getString("kill-taunts.format", "&7[&b{bot}&7] &f{message}");
      return new uG(var3, var4, var15, var16, var11, var13, var14 == null ? "{message}" : var14, List.copyOf(var6));
   }

   private void a(uF var1, UUID var2, UUID var3, String var4) {
      if (this.dqq.isEnabled()) {
         if (var1 == uF.VICTIM) {
            Player var7 = Bukkit.getPlayer(var2);
            if (var7 != null) {
               this.dqq.BD().c(var7, () -> var7.sendMessage(var4));
            }
         } else {
            for (Player var6 : Bukkit.getOnlinePlayers()) {
               this.dqq.BD().c(var6, () -> {
                  if (var6.isOnline()) {
                     if (var1 == uF.WORLD) {
                        World var4x = var6.getWorld();
                        if (!var4x.getUID().equals(var3)) {
                           return;
                        }
                     }

                     var6.sendMessage(var4);
                  }
               });
            }
         }
      }
   }

   private void bz(long var1) {
      if (this.dqr.size() >= 512) {
         this.dqr.entrySet().removeIf(var2 -> var1 - var2.getValue() > 3600000L);
      }
   }

   static String a(String var0, String var1, String var2, String var3, String var4, String var5) {
      String var6 = var1 == null ? "" : var1;
      return (var0 == null ? "{message}" : var0)
         .replace("{message}", var6)
         .replace("{bot}", ay(var2))
         .replace("{player}", ay(var3))
         .replace("{template}", ay(var4))
         .replace("{type}", ay(var5));
   }

   private static boolean ay(double var0) {
      return var0 >= 100.0 || var0 > 0.0 && ThreadLocalRandom.current().nextDouble(100.0) < var0;
   }

   private static long am(int var0, int var1) {
      return var0 >= var1 ? var0 : ThreadLocalRandom.current().nextLong(var0, var1 + 1L);
   }

   private static List<String> p(List<String> var0) {
      return var0 == null ? List.of() : var0.stream().filter(var0x -> var0x != null && !var0x.isBlank()).toList();
   }

   private static String ay(String var0) {
      return var0 == null ? "" : var0;
   }

   private static int ad(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
