package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

final class qF {
   private final PracticeBotPlugin cKe;

   qF(PracticeBotPlugin var1) {
      this.cKe = var1;
   }

   boolean f(CommandSender var1, String[] var2) {
      if (var2.length >= 2 && !var2[1].equalsIgnoreCase("help")) {
         String var3 = var2[1].toLowerCase(Locale.ROOT);

         return switch (var3) {
            case "get" -> this.ac(var1, var2);
            case "set" -> this.ad(var1, var2);
            case "reset" -> this.ae(var1, var2);
            default -> this.ab(var1);
         };
      } else {
         this.y(var1);
         return true;
      }
   }

   List<String> h(String[] var1) {
      if (var1.length == 2) {
         return this.a(List.of("get", "set", "reset"), var1[1]);
      } else if (var1.length == 3) {
         ArrayList var3 = new ArrayList();
         if (var1[1].equalsIgnoreCase("reset")) {
            var3.add("*");
         }

         Bukkit.getOnlinePlayers().stream().map(Player::getName).forEach(var3::add);
         return this.a(var3, var1[2]);
      } else if (var1.length == 4) {
         ArrayList var2 = new ArrayList();
         if (var1[1].equalsIgnoreCase("reset")) {
            var2.add("*");
         }

         var2.addAll(this.cKe.BJ().Qy());
         return this.a(var2, var1[3]);
      } else {
         return var1.length == 5 && var1[1].equalsIgnoreCase("reset") && var1[2].equals("*") ? this.a(List.of("confirm"), var1[4]) : List.of();
      }
   }

   private boolean ac(CommandSender var1, String[] var2) {
      if (var2.length >= 3 && var2.length <= 4) {
         qG var3 = this.dx(var2[2]);
         if (var3 == null) {
            var1.sendMessage(nY.d("stats-admin.player-not-found", "{player}", var2[2]));
            return true;
         } else {
            uD var4 = this.cKe.BK();
            if (var2.length == 4) {
               String var6 = this.dw(var2[3]);
               if (var6 == null) {
                  var1.sendMessage(nY.d("stats-admin.template-not-found", "{template}", var2[3]));
                  return true;
               } else {
                  var1.sendMessage(
                     nY.d("stats-admin.value", "{player}", var3.name(), "{template}", var6, "{amount}", String.valueOf(var4.f(var3.uuid(), var6)))
                  );
                  return true;
               }
            } else {
               Map var5 = var4.bg(var3.uuid());
               var1.sendMessage(nY.d("stats-admin.header", "{player}", var3.name(), "{count}", String.valueOf(var5.size())));
               if (var5.isEmpty()) {
                  var1.sendMessage(nY.cL("stats-admin.none"));
               } else {
                  var5.forEach((var1x, var2x) -> var1.sendMessage(nY.e("stats-admin.entry", "{template}", var1x, "{amount}", String.valueOf(var2x))));
               }

               return true;
            }
         }
      } else {
         return this.ab(var1);
      }
   }

   private boolean ad(CommandSender var1, String[] var2) {
      if (var2.length != 5) {
         return this.ab(var1);
      } else {
         qG var3 = this.dx(var2[2]);
         if (var3 == null) {
            var1.sendMessage(nY.d("stats-admin.player-not-found", "{player}", var2[2]));
            return true;
         } else {
            String var4 = this.dw(var2[3]);
            if (var4 == null) {
               var1.sendMessage(nY.d("stats-admin.template-not-found", "{template}", var2[3]));
               return true;
            } else {
               Long var5 = dy(var2[4]);
               if (var5 == null) {
                  var1.sendMessage(nY.cK("stats-admin.invalid-amount"));
                  return true;
               } else {
                  this.cKe.BK().a(var3.uuid(), var4, var5);
                  var1.sendMessage(nY.d("stats-admin.set", "{player}", var3.name(), "{template}", var4, "{amount}", String.valueOf(var5)));
                  return true;
               }
            }
         }
      }
   }

   private boolean ae(CommandSender var1, String[] var2) {
      if (var2.length >= 3 && var2.length <= 5) {
         boolean var3 = var2[2].equals("*");
         String var4 = var2.length >= 4 ? var2[3] : "*";
         boolean var5 = var4.equals("*");
         if (!var3 || var2.length == 5 && var2[4].equalsIgnoreCase("confirm")) {
            String var6 = var5 ? null : this.dw(var4);
            if (!var5 && var6 == null) {
               var1.sendMessage(nY.d("stats-admin.template-not-found", "{template}", var4));
               return true;
            } else {
               uD var7 = this.cKe.BK();
               int var8;
               String var9;
               if (var3) {
                  var8 = var5 ? var7.Os() : var7.eO(var6);
                  var9 = "*";
               } else {
                  qG var10 = this.dx(var2[2]);
                  if (var10 == null) {
                     var1.sendMessage(nY.d("stats-admin.player-not-found", "{player}", var2[2]));
                     return true;
                  }

                  var8 = var5 ? var7.bh(var10.uuid()) : (var7.g(var10.uuid(), var6) ? 1 : 0);
                  var9 = var10.name();
               }

               var1.sendMessage(nY.d("stats-admin.reset", "{player}", var9, "{template}", var5 ? "*" : var6, "{count}", String.valueOf(var8)));
               return true;
            }
         } else {
            var1.sendMessage(nY.cK("stats-admin.confirm-all"));
            return true;
         }
      } else {
         return this.ab(var1);
      }
   }

   private String dw(String var1) {
      String var2 = this.cKe.BJ().normalizeTemplateKey(var1);
      return this.cKe.BJ().eT(var2) ? var2 : null;
   }

   private qG dx(String var1) {
      Player var2 = Bukkit.getPlayerExact(var1);
      if (var2 != null) {
         return new qG(var2.getUniqueId(), var2.getName());
      } else {
         try {
            UUID var6 = UUID.fromString(var1);
            OfflinePlayer var4 = Bukkit.getOfflinePlayer(var6);
            return new qG(var6, var4.getName() == null ? var6.toString() : var4.getName());
         } catch (IllegalArgumentException var5) {
            OfflinePlayer var3 = Bukkit.getOfflinePlayerIfCached(var1);
            return var3 != null ? new qG(var3.getUniqueId(), var3.getName() == null ? var1 : var3.getName()) : null;
         }
      }
   }

   private void y(CommandSender var1) {
      var1.sendMessage(nY.cK("stats-admin.help-header"));
      nY.cM("stats-admin.help-lines").forEach(var1::sendMessage);
   }

   private boolean ab(CommandSender var1) {
      var1.sendMessage(nY.cK("invalid-usage.stats-admin"));
      return true;
   }

   private List<String> a(Collection<String> var1, String var2) {
      String var3 = var2 == null ? "" : var2.toLowerCase(Locale.ROOT);
      return var1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var3)).toList();
   }

   static Long dy(String var0) {
      try {
         long var1 = Long.parseLong(var0);
         return var1 >= 0L ? var1 : null;
      } catch (NumberFormatException var3) {
         return null;
      }
   }
}
