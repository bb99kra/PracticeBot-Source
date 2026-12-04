package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.function.Consumer;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jN implements jP {
   private Boolean btw;

   public jN() {
      try {
         Class.forName(btx);
      } catch (ClassNotFoundException var2) {
         this.btw = false;
      }
   }

   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(bty);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      jM var3 = var1 == null ? new jM() : (jM)var1;
      return InputMenus.a(() -> Double.toString(var3.money), var2x -> {
         if (var2x == null) {
            var3.money = 0.0;
            return false;
         } else {
            try {
               double var3x = Double.parseDouble(Messaging.K(var2x));
               if (var3x < 0.0) {
                  return false;
               }

               var3.money = var3x;
            } catch (NumberFormatException var5) {
               return false;
            }

            var2.accept(var3);
            return true;
         }
      });
   }

   @Override
   public ItemStack a(jO var1) {
      if (this.btw == null) {
         try {
            this.btw = Bukkit.getServicesManager().<Economy>getRegistration(Economy.class) != null
               && Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() != null;
         } catch (Throwable var4) {
            this.btw = false;
            Messaging.f(btz);
            var4.printStackTrace();
         }
      }

      if (!this.btw) {
         return null;
      } else {
         String var2 = null;
         if (var1 != null) {
            jM var3 = (jM)var1;
            var2 = var3.qF();
         }

         return lp.c(Material.GOLD_INGOT, btA, var2);
      }
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jM;
   }
}
