package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Drag items for requirements",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class in extends InventoryMenuPage {
   private int aEs = -1;
   private Inventory QE;
   private CommandTrait bnq;

   private in() {
      throw new UnsupportedOperationException();
   }

   public in(CommandTrait var1) {
      this.bnq = var1;
   }

   public in(CommandTrait var1, int var2) {
      this.bnq = var1;
      this.aEs = var2;
   }

   @Override
   public void a(MenuContext var1) {
      this.QE = var1.getInventory();
      if (this.aEs == -1) {
         for (ItemStack var3 : this.bnq.itemRequirements) {
            this.QE.addItem(var3.clone());
         }
      } else {
         for (ItemStack var5 : this.bnq.commands.get(this.aEs).bnw) {
            this.QE.addItem(var5.clone());
         }
      }
   }

   @Override
   public void a(InventoryMenuSlot var1, InventoryClickEvent var2) {
      var2.setCancelled(false);
   }

   @Override
   public void a(HumanEntity var1) {
      ArrayList var2 = new ArrayList();

      for (ItemStack var6 : this.QE.getContents()) {
         if (var6 != null && var6.getType() != Material.AIR) {
            var2.add(var6);
         }
      }

      if (this.aEs == -1) {
         this.bnq.itemRequirements.clear();
         this.bnq.itemRequirements.addAll(var2);
      } else {
         this.bnq.commands.get(this.aEs).bnw.clear();
         this.bnq.commands.get(this.aEs).bnw.addAll(var2);
      }
   }
}
