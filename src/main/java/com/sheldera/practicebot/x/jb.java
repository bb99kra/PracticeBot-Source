package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "NPC Shop Contents Editor",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class jb extends InventoryMenuPage {
   private jc bpK;
   private MenuContext aBH;
   private int QH = 0;
   private final ja bpL;

   public jb(ja var1) {
      this.bpL = var1;
   }

   public void aE(int var1) {
      this.QH = var1;
      this.aBH.setTitle(bpM + (var1 + 1) + bpN + (this.bpL.pages.size() + 1) + bpO);
      je var2 = this.bpL.aD(this.QH);

      for (int var3 = 0; var3 < this.aBH.getInventory().getSize(); var3++) {
         InventoryMenuSlot var4 = this.aBH.K(var3);
         var4.clear();
         if (var2.aF(var3) != null) {
            var4.c(var2.aF(var3).ad(null));
         }

         int var5 = var3;
         var4.b(var4x -> {
            jc var5x = var2.aF(var5);
            if (var5x != null && var4x.isShiftClick() && var4x.mF().getType() == Material.AIR && var5x.display != null) {
               this.bpK = var5x.qO();
               if (!var4x.isRightClick()) {
                  var2.a(var5, null);
                  var4.c(null);
               }

               var4x.getView().setCursor(var5x.ad(null));
               var4x.setCancelled(true);
            } else {
               if (var5x == null) {
                  if (this.bpK != null && var4x.mF().getType() != Material.AIR && var4x.mF().equals(this.bpK.ad(null))) {
                     var2.a(var5, this.bpK);
                     var4.c(this.bpK.ad(null));
                     this.bpK = null;
                     return;
                  }

                  var5x = new jc();
                  if (var4x.getCursor() != null) {
                     var5x.j(var4x.getCursor());
                  }
               }

               this.aBH.mo();
               this.aBH.mq().a(new jd(var5x, var2xx -> {
                  if (var2xx == null) {
                     var2.aG(var5);
                  } else {
                     var2.a(var5, var2xx);
                  }
               }));
            }
         });
      }

      InventoryMenuSlot var8 = this.aBH.K(this.bpL.qN().prevSlotIndex);
      InventoryMenuSlot var9 = this.aBH.K(this.bpL.qN().editSlotIndex);
      InventoryMenuSlot var10 = this.aBH.K(this.bpL.qN().nextSlotIndex);
      if (this.QH > 0) {
         var8.a(var2.b(null, this.bpL.qN().prevSlotIndex), bpP + var1 + bpO);
         Consumer var6 = var8.mh().get(0);
         var8.b(var2x -> {
            if (var2x.isShiftClick()) {
               var6.accept(var2x);
            } else {
               var2x.setCancelled(true);
               this.aE(this.QH - 1);
            }
         });
      }

      var10.a(var2.b(null, this.bpL.qN().nextSlotIndex), this.QH + 1 >= this.bpL.pages.size() ? bpQ : bpR + (var1 + 1) + bpO);
      Consumer var11 = var10.mh().get(0);
      var10.b(var2x -> {
         if (var2x.isShiftClick()) {
            var11.accept(var2x);
         } else {
            var2x.setCancelled(true);
            this.aE(this.QH + 1);
         }
      });
      Consumer var7 = var9.mh().get(0);
      var9.a(new ItemStack(Material.BOOK), bpS);
      var9.b(var2x -> {
         if (var2x.isShiftClick()) {
            var7.accept(var2x);
         } else {
            this.aBH.mq().a(new jf(this.bpL.aD(this.QH)));
         }
      });
   }

   @Override
   public Inventory q1(String var1) {
      return Bukkit.createInventory(null, this.bpL.qN().inventorySize, bpT);
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      if (var1.mp().containsKey(bpU)) {
         int var2 = (Integer)var1.mp().remove(bpU);
         this.bpL.g0(var2);
         this.QH = Math.max(this.QH - 1, 0);
      }

      this.aE(this.QH);
   }
}
