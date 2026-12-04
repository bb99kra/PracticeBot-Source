package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jL implements jP {
   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(bto);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      return new jK(var1 == null ? new jJ() : (jJ)var1, var2);
   }

   @Override
   public ItemStack a(jO var1) {
      String var2 = null;
      if (var1 != null) {
         jJ var3 = (jJ)var1;
         var2 = var3.qF();
      }

      return lp.c(Material.CHEST, btp, var2);
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jJ;
   }
}
