package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import java.util.Arrays;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

class Inventory$1 implements Listener {
   Inventory$1(Inventory var1) {
      this.aIn = var1;
   }

   @EventHandler(
      ignoreCancelled = true
   )
   public void inventoryCloseEvent(InventoryCloseEvent var1) {
      if (this.aIn.viewers.contains(new SpigotUtil$InventoryViewAPI(var1.getView()))) {
         ItemStack[] var2 = var1.getInventory().getContents();

         for (int var3 = 0; var3 < this.aIn.contents.length; var3++) {
            if (var3 >= var2.length) {
               this.aIn.contents[var3] = null;
            } else {
               this.aIn.contents[var3] = var2[var3];
               if (var3 == 0 && Inventory.access$000(this.aIn).jw() instanceof LivingEntity) {
                  Inventory.access$100(this.aIn).l(Equipment.class).set(Equipment$EquipmentSlot.HAND, var2[var3]);
               }
            }
         }

         if (Inventory.access$200(this.aIn).jw() instanceof InventoryHolder) {
            if (Inventory.SUPPORT_GET_STORAGE_CONTENTS) {
               int var4 = ((InventoryHolder)Inventory.access$300(this.aIn).jw()).getInventory().getStorageContents().length;
               ((InventoryHolder)Inventory.access$400(this.aIn).jw()).getInventory().setStorageContents(Arrays.copyOf(var2, var4));
            } else {
               int var5 = ((InventoryHolder)Inventory.access$500(this.aIn).jw()).getInventory().getContents().length;
               ((InventoryHolder)Inventory.access$600(this.aIn).jw()).getInventory().setContents(Arrays.copyOf(var2, var5));
            }
         }

         this.aIn.viewers.remove(new SpigotUtil$InventoryViewAPI(var1.getView()));
      }
   }
}
