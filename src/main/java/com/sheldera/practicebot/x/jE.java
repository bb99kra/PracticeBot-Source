package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jE implements jP {
   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(bsK);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      return new jD(var1 == null ? new jC() : (jC)var1, var2);
   }

   @Override
   public ItemStack a(jO var1) {
      String var2 = null;
      if (var1 != null) {
         jC var3 = (jC)var1;
         var2 = var3.qF();
      }

      return lp.c(lp.c(bsL, bsM), bsN, var2);
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jC;
   }
}
