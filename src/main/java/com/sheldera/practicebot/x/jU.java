package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.function.Consumer;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Permissions editor",
   mk = {3, 9}
)
public class jU extends InventoryMenuPage {
   private jT btN;
   private Consumer<jO> aBD;

   public jU() {
   }

   public jU(jT var1, Consumer<jO> var2) {
      this.btN = var1;
      this.aBD = var2;
   }

   @Override
   public void a(MenuContext var1) {
      for (int var2 = 0; var2 < 27; var2++) {
         int var3 = var2;
         var1.K(var2).clear();
         if (var2 < this.btN.permissions.size()) {
            var1.K(var2).a(new ItemStack(Material.FEATHER), btO, btP + this.btN.permissions.get(var2));
         }

         var1.K(var2).b(var3x -> {
            if (var3x.isRightClick()) {
               var3x.setCancelled(true);
               if (var3 < this.btN.permissions.size()) {
                  this.btN.permissions.remove(var3);
                  var1.K(var3).c(null);
               }
            } else {
               var1.mq().a(InputMenus.a(() -> var3 < this.btN.permissions.size() ? this.btN.permissions.get(var3) : "", var2xx -> {
                  if (var2xx == null) {
                     if (var3 < this.btN.permissions.size()) {
                        this.btN.permissions.remove(var3);
                     }
                  } else {
                     if (var3 < this.btN.permissions.size()) {
                        this.btN.permissions.set(var3, var2xx);
                     } else {
                        this.btN.permissions.add(var2xx);
                     }
                  }
               }));
            }
         });
      }
   }

   @Override
   public void a(HumanEntity var1) {
      this.aBD.accept(this.btN.permissions.isEmpty() ? null : this.btN);
   }
}
