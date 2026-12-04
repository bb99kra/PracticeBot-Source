package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.function.Consumer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Command editor",
   mk = {4, 9}
)
public class jD extends InventoryMenuPage {
   private jC bsy;
   private Consumer<jO> aBD;

   public jD() {
   }

   public jD(jC var1, Consumer<jO> var2) {
      this.bsy = var1;
      this.aBD = var2;
   }

   @Override
   public void a(MenuContext var1) {
      for (int var2 = 0; var2 < 27; var2++) {
         int var3 = var2;
         var1.K(var2).clear();
         if (var2 < this.bsy.commands.size()) {
            var1.K(var2).a(new ItemStack(Material.FEATHER), bsz, bsA + this.bsy.commands.get(var2));
         }

         var1.K(var2).b(var3x -> {
            if (var3x.isRightClick()) {
               var3x.setCancelled(true);
               if (var3 < this.bsy.commands.size()) {
                  this.bsy.commands.remove(var3);
                  var1.K(var3).c(null);
               }
            } else {
               var1.mq().a(InputMenus.a(() -> var3 < this.bsy.commands.size() ? this.bsy.commands.get(var3) : "", var2xx -> {
                  if (var2xx == null) {
                     if (var3 < this.bsy.commands.size()) {
                        this.bsy.commands.remove(var3);
                     }
                  } else {
                     if (var3 < this.bsy.commands.size()) {
                        this.bsy.commands.set(var3, var2xx);
                     } else {
                        this.bsy.commands.add(var2xx);
                     }
                  }
               }));
            }
         });
      }

      var1.K(30).a(new ItemStack(lp.c(bsB, bsC)), bsD, this.bsy.server ? ChatColor.GREEN + bsE : ChatColor.RED + bsF);
      var1.K(30).a(InputMenus.a(var1x -> this.bsy.server = var1x, this.bsy.server));
      var1.K(31).a(new ItemStack(lp.c(bsG, bsH)), bsI, this.bsy.op ? ChatColor.GREEN + bsE : ChatColor.RED + bsF);
      var1.K(31).a(InputMenus.a(var1x -> {
         this.bsy.op = var1x;
         return var1x ? ChatColor.GREEN + bsE : ChatColor.RED + bsJ;
      }, this.bsy.server));
   }

   @Override
   public void a(HumanEntity var1) {
      this.aBD.accept(this.bsy.commands.isEmpty() ? null : this.bsy);
   }
}
