package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

public class qM implements CommandExecutor, TabCompleter {
   private final PracticeBotPlugin cKV;
   private static final String cKW = "practicebot.spawn.normal";
   private static final String cKX = "practicebot.spawn.cpvp";
   private static final String cKY = "practicebot.spawn.mace";
   private static final String cKZ = "practicebot.spawn.cart";
   private static final String cLa = "practicebot.spawn.uhc";

   public qM(PracticeBotPlugin var1) {
      this.cKV = var1;
   }

   @Override
   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      if (var1 instanceof Player var5) {
         if (!this.cKV.Bf()) {
            var5.sendMessage(this.cKV.Bo());
            return true;
         } else if (!this.cKV.Br()) {
            var5.sendMessage(nY.cK("npc-engine-not-ready"));
            return true;
         } else {
            boolean var6 = this.ai(var5);
            boolean var7 = this.aj(var5);
            boolean var8 = this.ak(var5);
            boolean var9 = this.al(var5);
            boolean var10 = this.am(var5);
            if (!var6 && !var7 && !var8 && !var9 && !var10) {
               var5.sendMessage(nY.cK("no-permission"));
               return true;
            } else if (var4.length == 0) {
               this.cKV.BH().aK(var5);
               return true;
            } else {
               String var11 = var4[0].toLowerCase();
               if (!var11.equals("cart") && !var11.equals("cartpvp") && !var11.equals("cart_pvp")) {
                  if (!var11.equals("uhc") && !var11.equals("uhcpvp") && !var11.equals("uhc_pvp")) {
                     if (var11.equals("normal")) {
                        if (!var6) {
                           var5.sendMessage(nY.cK("no-permission"));
                           return true;
                        } else {
                           return this.cKV.BE().a(var5, nN.NORMAL);
                        }
                     } else if (var11.equals("crystal")) {
                        if (!var7) {
                           var5.sendMessage(nY.cK("no-permission"));
                           return true;
                        } else {
                           return this.cKV.BE().a(var5, nN.CPVP);
                        }
                     } else if (!var11.equals("mace")) {
                        var5.sendMessage(nY.cK("invalid-usage.spawnbot"));
                        return true;
                     } else if (!var8) {
                        var5.sendMessage(nY.cK("no-permission"));
                        return true;
                     } else {
                        return this.cKV.BE().a(var5, nN.MACE);
                     }
                  } else if (!var10) {
                     var5.sendMessage(nY.cK("no-permission"));
                     return true;
                  } else {
                     return this.cKV.BE().a(var5, nN.UHC);
                  }
               } else if (!var9) {
                  var5.sendMessage(nY.cK("no-permission"));
                  return true;
               } else {
                  return this.cKV.BE().a(var5, nN.CART);
               }
            }
         }
      } else {
         var1.sendMessage(nY.cL("player-only"));
         return true;
      }
   }

   @Override
   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      if (var4.length != 1) {
         return Collections.emptyList();
      } else if (!this.cKV.Bf()) {
         return Collections.emptyList();
      } else {
         String var5 = var4[0].toLowerCase();
         ArrayList var6 = new ArrayList();
         if (this.ai(var1)) {
            this.a(var6, "normal", var5);
         }

         if (this.aj(var1)) {
            this.a(var6, "crystal", var5);
         }

         if (this.ak(var1)) {
            this.a(var6, "mace", var5);
         }

         if (this.al(var1)) {
            this.a(var6, "cart", var5);
         }

         if (this.am(var1)) {
            this.a(var6, "uhc", var5);
         }

         return var6;
      }
   }

   private boolean ai(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.normal") || var1.hasPermission(this.cKV.Bs().yK());
   }

   private boolean aj(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.cpvp") || var1.hasPermission(this.cKV.Bs().yK());
   }

   private boolean ak(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.mace") || var1.hasPermission(this.cKV.Bs().yK());
   }

   private boolean al(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.cart") || var1.hasPermission(this.cKV.Bs().yK());
   }

   private boolean am(CommandSender var1) {
      return var1.hasPermission("practicebot.spawn.uhc") || var1.hasPermission(this.cKV.Bs().yK());
   }

   private void a(List<String> var1, String var2, String var3) {
      if (var2.startsWith(var3)) {
         var1.add(var2);
      }
   }
}
