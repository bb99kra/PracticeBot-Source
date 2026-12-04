package com.sheldera.practicebot.x;

import com.google.common.primitives.Doubles;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class ji {
   ji(jh var1, NexusInventoryClickEvent var2) {
      this.brG = var2;
      this.brH = var1;
      Economy var3 = Bukkit.getServicesManager().getRegistration(Economy.class).getProvider();
      double var4 = var3.getBalance((Player)this.brG.getWhoClicked());
      if (this.brG.isShiftClick()) {
         this.brH.aBH.mq().a(InputMenus.a(brI + this.brH.brn.rc() + brJ, () -> "", var3x -> {
            Double var4x = Doubles.tryParse(var3x);
            if (var4x == null) {
               return false;
            } else if (!(var4x < 0.0) && !(var4x > this.brH.brn.rc())) {
               EconomyResponse var5 = var3.depositPlayer((Player)var2x.getWhoClicked(), var4x);
               if (!var5.transactionSuccess()) {
                  return false;
               } else {
                  this.brH.brn.s(this.brH.brn.rc() - var4x);
                  return true;
               }
            } else {
               return false;
            }
         }));
      } else {
         this.brH.aBH.mq().a(InputMenus.a(brK + var4 + brJ, () -> "", var3x -> {
            Double var4x = Doubles.tryParse(var3x);
            if (var4x == null) {
               return false;
            } else if (var4x < 0.0) {
               return false;
            } else {
               EconomyResponse var5 = var3.withdrawPlayer((Player)var2x.getWhoClicked(), var4x);
               if (!var5.transactionSuccess()) {
                  return false;
               } else {
                  this.brH.brn.s(this.brH.brn.rc() + var4x);
                  return true;
               }
            }
         }));
      }
   }
}
