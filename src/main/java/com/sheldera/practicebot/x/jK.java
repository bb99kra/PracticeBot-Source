package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Item editor",
   mk = {4, 9}
)
public class jK extends InventoryMenuPage {
   private jJ bth;
   private Consumer<jO> aBD;
   private MenuContext aBH;

   public jK() {
   }

   public jK(jJ var1, Consumer<jO> var2) {
      this.bth = var1;
      this.aBD = var2;
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;

      for (int var2 = 0; var2 < 27; var2++) {
         InventoryMenuSlot var3 = var1.K(var2);
         var3.clear();
         if (var2 < this.bth.items.size()) {
            var3.c(this.bth.items.get(var2).clone());
         }

         var3.b(var0 -> {
            var0.setCurrentItem(var0.mF());
            var0.setCancelled(true);
         });
      }

      var1.K(28).a(new ItemStack(Material.ANVIL), bti, this.bth.requireUndamaged ? ChatColor.GREEN + btj : ChatColor.RED + btk);
      var1.K(28).a(InputMenus.a(var1x -> this.bth.requireUndamaged = var1x, this.bth.requireUndamaged));
      var1.K(29).a(new ItemStack(Material.BOOK), btl, Joiner.on(btm).join(this.bth.metaFilter));
      var1.K(29)
         .a(
            var2x -> var1.mq()
               .a(
                  InputMenus.a(
                     () -> Joiner.on(',').join(this.bth.metaFilter), var1xx -> this.bth.metaFilter = var1xx == null ? null : Arrays.asList(var1xx.split(btn))
                  )
               )
         );
   }

   @Override
   public void a(HumanEntity var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < 27; var3++) {
         if (this.aBH.K(var3).getCurrentItem() != null) {
            var2.add(this.aBH.K(var3).getCurrentItem().clone());
         }
      }

      this.bth.m(var2);
      this.aBD.accept(var2.isEmpty() ? null : this.bth);
   }
}
