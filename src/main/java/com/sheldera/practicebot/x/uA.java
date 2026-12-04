package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.entity.Player;

public class uA {
   private final PracticeBotPlugin dqe;

   public uA(PracticeBotPlugin var1) {
      this.dqe = var1;
   }

   public boolean bP(Player var1) {
      if (!this.dqe.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return false;
      } else {
         return true;
      }
   }

   public boolean f(Player var1, nN var2) {
      String var3 = this.dqe.Bs().yK();
      if (var1.hasPermission(var3)) {
         return true;
      } else {
         return switch (var2) {
            case NORMAL -> var1.hasPermission("practicebot.spawn.normal");
            case CPVP -> var1.hasPermission("practicebot.spawn.cpvp");
            case MACE -> var1.hasPermission("practicebot.spawn.mace");
            case CART -> var1.hasPermission("practicebot.spawn.cart");
            case UHC -> var1.hasPermission("practicebot.spawn.uhc");
            case DUMMY -> false;
         };
      }
   }

   public boolean bQ(Player var1) {
      String var2 = this.dqe.Bs().yK();
      return var1.hasPermission(var2)
         || var1.hasPermission("practicebot.spawn.normal")
         || var1.hasPermission("practicebot.spawn.cpvp")
         || var1.hasPermission("practicebot.spawn.mace")
         || var1.hasPermission("practicebot.spawn.cart")
         || var1.hasPermission("practicebot.spawn.uhc");
   }

   public uC g(Player var1, nN var2) {
      if (!this.dqe.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return uC.NO_CITIZENS;
      } else if (!this.f(var1, var2)) {
         var1.sendMessage(nY.cK("no-permission"));
         return uC.NO_PERMISSION;
      } else {
         boolean var3 = this.dqe.BE().a(var1, var2);
         return var3 ? uC.SUCCESS : uC.COOLDOWN;
      }
   }

   public boolean bR(Player var1) {
      if (!this.dqe.Br()) {
         var1.sendMessage(nY.cK("npc-engine-not-ready"));
         return false;
      } else if (!this.bQ(var1)) {
         var1.sendMessage(nY.cK("no-permission"));
         return false;
      } else {
         this.dqe.BH().aK(var1);
         return true;
      }
   }

   public nN eN(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.toLowerCase();

         return switch (var2) {
            case "normal" -> nN.NORMAL;
            case "crystal" -> nN.CPVP;
            case "mace" -> nN.MACE;
            case "cart", "cartpvp", "cart_pvp" -> nN.CART;
            case "uhc", "uhcpvp", "uhc_pvp" -> nN.UHC;
            default -> null;
         };
      }
   }
}
