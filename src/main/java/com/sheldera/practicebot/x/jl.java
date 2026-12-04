package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

@Menu(
   mm = "Shop",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class jl extends InventoryMenuPage {
   private MenuContext aBH;
   private int brS = 0;
   private jc brT;
   private final Player brU;
   private final ja brV;
   private final jj brW;

   public jl(ja var1, jj var2, Player var3) {
      this.brV = var1;
      this.brU = var3;
      this.brW = var2;
   }

   public void aE(int var1) {
      this.brS = var1;
      je var2 = this.brV.pages.get(this.brS);
      if (var2.title != null && !var2.title.isEmpty()) {
         NexusCoreAPI.in().a(this.brU, () -> this.aBH.setTitle(Placeholders.a(var2.title, this.brU)), 1L);
      }

      for (int var3 = 0; var3 < this.aBH.getInventory().getSize(); var3++) {
         this.aBH.K(var3).clear();
         jc var4 = var2.aF(var3);
         if (var4 != null) {
            this.aBH.K(var3).c(var4.ad(this.brU));
            this.aBH.K(var3).b(var2x -> {
               var2x.setCancelled(true);
               var4.a(this.brV, this.brW, (Player)var2x.getWhoClicked(), new kZ(var2x.getWhoClicked().getInventory()), var2x.isShiftClick(), this.brT == var4);
               this.brT = var4;
            });
         }
      }

      InventoryMenuSlot var5 = this.aBH.K(this.brV.qN().prevSlotIndex);
      InventoryMenuSlot var6 = this.aBH.K(this.brV.qN().nextSlotIndex);
      if (this.brS > 0) {
         var5.clear();
         var5.a(var2.c(this.brU, this.brV.qN().prevSlotIndex), brX + var1 + brY);
         var5.b(var1x -> {
            var1x.setCancelled(true);
            this.aE(this.brS - 1);
         });
      }

      if (this.brS + 1 < this.brV.pages.size()) {
         var6.clear();
         var6.a(var2.b(this.brU, this.brV.qN().nextSlotIndex), brZ + (var1 + 1) + brY);
         var6.b(var1x -> {
            var1x.setCancelled(true);
            this.aE(this.brS + 1);
         });
      }
   }

   @Override
   public Inventory q1(String var1) {
      return Bukkit.createInventory(
         null, this.brV.qN().inventorySize, this.brV.getTitle().isEmpty() ? bsa : Messaging.H(Placeholders.a(this.brV.getTitle(), this.brU))
      );
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      this.aE(this.brS);
   }
}
