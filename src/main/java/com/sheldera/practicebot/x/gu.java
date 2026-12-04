package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.PlayerCreateNPCEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.Objects;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class gu implements Listener {
   private final Economy aTY;

   public gu(Economy var1) {
      Objects.requireNonNull(var1, aTZ);
      this.aTY = var1;
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void onPlayerCreateNPC(PlayerCreateNPCEvent var1) {
      if (this.aTY.hasAccount(var1.lN()) && !var1.lN().hasPermission(aUa)) {
         double var2 = gw.NPC_COST.asDouble();
         EconomyResponse var4 = this.aTY.withdrawPlayer(var1.lN(), var2);
         if (!var4.transactionSuccess()) {
            var1.setCancelled(true);
            var1.h1(var4.errorMessage);
         } else {
            String var5 = this.aTY.format(var2);
            Messaging.b(var1.lN(), aUb, var5);
         }
      }
   }
}
