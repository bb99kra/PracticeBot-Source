package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jG implements jP {
   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(bsO);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      jF var3 = var1 == null ? new jF() : (jF)var1;
      return InputMenus.a(bsP, () -> var3.condition, var2x -> {
         var3.bB(var2x);
         var2.accept(var3);
      });
   }

   @Override
   public ItemStack a(jO var1) {
      String var2 = null;
      if (var1 != null) {
         jF var3 = (jF)var1;
         var2 = var3.qF();
      }

      return lp.c(Material.ENCHANTED_BOOK, bsP, var2);
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jF;
   }
}
