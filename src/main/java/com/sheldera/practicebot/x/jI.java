package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jI implements jP {
   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(bsS);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      jH var3 = var1 == null ? new jH() : (jH)var1;
      return InputMenus.a(() -> Integer.toString(var3.exp), var2x -> {
         try {
            int var3x = Integer.parseInt(var2x);
            if (var3x < 0) {
               return false;
            }

            var3.exp = var3x;
         } catch (NumberFormatException var4) {
            return false;
         }

         var2.accept(var3);
         return true;
      });
   }

   @Override
   public ItemStack a(jO var1) {
      String var2 = null;
      if (var1 != null) {
         jH var3 = (jH)var1;
         var2 = var3.qF();
      }

      return lp.c(Material.EXPERIENCE_BOTTLE, bsT, var2);
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jH;
   }
}
