package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AnvilMenu;
import org.bukkit.Location;
import org.bukkit.craftbukkit.inventory.CraftInventoryAnvil;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class nG extends CraftInventoryAnvil implements ForwardingInventory {
   private final Inventory bZZ;

   public nG(Location var1, Container var2, Container var3, AnvilMenu var4, Inventory var5) {
      super(var1, var2, var3);
      this.bZZ = var5;
   }

   @Override
   public Inventory getWrapped() {
      return this.bZZ;
   }

   public void setItem(int var1, ItemStack var2) {
      super.setItem(var1, var2);
      this.bZZ.setItem(var1, var2);
   }
}
