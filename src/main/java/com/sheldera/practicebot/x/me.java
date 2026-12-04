package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.ContainerAnvil;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.inventory.CraftInventoryAnvil;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class me extends CraftInventoryAnvil implements ForwardingInventory {
   private final Inventory bRD;

   public me(Location var1, IInventory var2, IInventory var3, ContainerAnvil var4, Inventory var5) {
      super(var1, var2, var3);
      this.bRD = var5;
   }

   @Override
   public Inventory getWrapped() {
      return this.bRD;
   }

   public void setItem(int var1, ItemStack var2) {
      super.setItem(var1, var2);
      this.bRD.setItem(var1, var2);
   }
}
