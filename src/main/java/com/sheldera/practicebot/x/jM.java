package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import net.milkbowl.vault.economy.EconomyResponse.ResponseType;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jM extends jO {
   @Persist
   public double money;

   public jM() {
   }

   public jM(double var1) {
      this.money = var1;
   }

   @Override
   public String qF() {
      Economy var1 = ru();
      return var1 == null ? String.format(btq, this.money) : var1.format(this.money);
   }

   @Override
   public int a(Entity var1, kZ var2) {
      if (var1 instanceof Player && !(this.money <= 0.0)) {
         Economy var3 = ru();
         return var3 == null ? 0 : (int)Math.floor(var3.getBalance((Player)var1) / this.money);
      } else {
         return -1;
      }
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      if (this.money <= 0.0) {
         return jQ.rA();
      } else if (!(var2 instanceof Player)) {
         return jQ.rz();
      } else {
         Economy var5 = ru();
         if (var5 == null) {
            return jQ.rz();
         } else {
            Player var6 = (Player)var2;
            double var7 = this.money * var4;
            return jQ.a(() -> var1.rf() || var1.rc() - var7 >= 0.0, () -> {
               EconomyResponse var5x = var5.depositPlayer(var6, var7);
               if (var5x == null || var5x.type != ResponseType.FAILURE && var5x.type != ResponseType.NOT_IMPLEMENTED) {
                  var1.s(var1.rc() - var7);
               } else {
                  Messaging.f(btr, var7, bts, var6, btt, var5x.errorMessage);
               }
            }, () -> {
               EconomyResponse var5x = var5.withdrawPlayer(var6, var7);
               if (var5x == null || var5x.type != ResponseType.FAILURE && var5x.type != ResponseType.NOT_IMPLEMENTED) {
                  var1.s(var1.rc() + var7);
               } else {
                  Messaging.f(btu, var7, btv, var6, btt, var5x.errorMessage);
               }
            });
         }
      }
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      if (this.money <= 0.0) {
         return jQ.rA();
      } else if (!(var2 instanceof Player)) {
         return jQ.rz();
      } else {
         Economy var5 = ru();
         if (var5 == null) {
            return jQ.rz();
         } else {
            Player var6 = (Player)var2;
            double var7 = this.money * var4;
            return jQ.a(() -> var5.has(var6, var7), () -> {
               EconomyResponse var5x = var5.withdrawPlayer(var6, var7);
               if (var5x == null || var5x.type != ResponseType.FAILURE && var5x.type != ResponseType.NOT_IMPLEMENTED) {
                  var1.s(var1.rc() + var7);
               } else {
                  Messaging.f(btu, var7, btv, var6, btt, var5x.errorMessage);
               }
            }, () -> {
               EconomyResponse var5x = var5.depositPlayer(var6, var7);
               if (var5x == null || var5x.type != ResponseType.FAILURE && var5x.type != ResponseType.NOT_IMPLEMENTED) {
                  var1.s(var1.rc() - var7);
               } else {
                  Messaging.f(btr, var7, bts, var6, btt, var5x.errorMessage);
               }
            });
         }
      }
   }

   private static Economy ru() {
      try {
         return Bukkit.getServicesManager().getRegistration(Economy.class) == null
            ? null
            : Bukkit.getServicesManager().getRegistration(Economy.class).getProvider();
      } catch (Throwable var1) {
         return null;
      }
   }
}
