package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jS implements jP {
   @Override
   public boolean f(HumanEntity var1) {
      return var1.hasPermission(btI);
   }

   @Override
   public InventoryMenuPage a(jO var1, Consumer<jO> var2) {
      jR var3 = var1 == null ? new jR() : (jR)var1;
      return InputMenus.a(() -> var3.shopName, var2x -> {
         if (var2x != null && !var2x.isEmpty()) {
            ja var3x = ((gh)NexusCoreAPI.im()).pd().getShop(var2x);
            if (var3x == null) {
               var2.accept(null);
            } else {
               var3.shopName = var2x;
               var2.accept(var3);
            }
         } else {
            var2.accept(null);
         }
      });
   }

   @Override
   public ItemStack a(jO var1) {
      String var2 = null;
      if (var1 != null) {
         jR var3 = (jR)var1;
         var2 = var3.qF();
      }

      return lp.c(Material.BOOKSHELF, btJ, var2);
   }

   @Override
   public boolean b(jO var1) {
      return var1 instanceof jR;
   }
}
