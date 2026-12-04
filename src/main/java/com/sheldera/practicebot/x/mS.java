package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.ForwardingInventory;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.AnvilMenu;
import org.bukkit.Location;
import org.bukkit.craftbukkit.inventory.CraftInventoryAnvil;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class mS extends CraftInventoryAnvil implements ForwardingInventory {
   private final Inventory bVP;

   public mS(Location var1, Container var2, Container var3, AnvilMenu var4, Inventory var5) {
      super(var1, var2, var3);
      this.bVP = var5;
   }

   @Override
   public Inventory getWrapped() {
      return this.bVP;
   }

   public void setItem(int var1, ItemStack var2) {
      super.setItem(var1, var2);
      this.bVP.setItem(var1, var2);
   }
}
