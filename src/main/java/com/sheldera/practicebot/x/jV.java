package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jV implements jP {
   private Boolean btw;

   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(btQ);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      return new jU(var1 == null ? new jT() : (jT)var1, var2);
   }

   @Override
   public ItemStack a(jO var1) {
      if (this.btw == null) {
         try {
            this.btw = Bukkit.getServicesManager().<Permission>getRegistration(Permission.class) != null
               && Bukkit.getServicesManager().getRegistration(Permission.class).getProvider() != null;
         } catch (Throwable var4) {
            this.btw = false;
         }
      }

      if (!this.btw) {
         return null;
      } else {
         String var2 = null;
         if (var1 != null) {
            jT var3 = (jT)var1;
            var2 = var3.qF();
         }

         return lp.c(Material.PAPER, btR, var2);
      }
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jT;
   }
}
