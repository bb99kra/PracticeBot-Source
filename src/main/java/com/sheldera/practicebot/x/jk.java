package com.sheldera.practicebot.x;

import com.google.common.primitives.Ints;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Item storage",
   mk = {4, 9}
)
public class jk extends InventoryMenuPage {
   private MenuContext aBH;
   private jj storage;

   public jk() {
   }

   public jk(jj var1) {
      this.storage = var1;
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;

      for (int var2 = 0; var2 < 27; var2++) {
         InventoryMenuSlot var3 = var1.K(var2);
         var3.clear();
         var3.b(var0 -> var0.setCancelled(false));
         if (var2 >= this.storage.inventory.size()) {
            break;
         }

         var3.c(this.storage.inventory.get(var2).clone());
      }

      var1.K(28).a(new ItemStack(Material.BEACON), brL, this.storage.rf() ? ChatColor.GREEN + brM : ChatColor.RED + brN);
      var1.K(28).a(InputMenus.a(var1x -> this.storage.aq(var1x), this.storage.rf()));
      var1.K(29).a(new ItemStack(lp.c(brO, brP)), brQ, this.storage.re() == -1 ? ChatColor.GREEN + brR : ChatColor.YELLOW + "" + this.storage.re());
      var1.K(29).a(var2x -> var1.mq().a(InputMenus.a(() -> Integer.toString(this.storage.re()), var1xx -> {
         if (Ints.tryParse(var1xx) == null) {
            return false;
         } else {
            this.storage.aI(Ints.tryParse(var1xx));
            return true;
         }
      })));
   }

   @Override
   public void a(HumanEntity var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < 27; var3++) {
         if (this.aBH.K(var3).getCurrentItem() != null) {
            var2.add(this.aBH.K(var3).getCurrentItem().clone());
         }
      }

      this.storage.l(var2);
   }
}
