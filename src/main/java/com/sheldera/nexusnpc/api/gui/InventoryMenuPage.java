package com.sheldera.nexusnpc.api.gui;

import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;

public abstract class InventoryMenuPage implements Runnable {
   public Inventory q1(String var1) {
      return null;
   }

   public abstract void a(MenuContext var1);

   public void a(InventoryMenuSlot var1, InventoryClickEvent var2) {
   }

   public void a(HumanEntity var1) {
   }

   @Override
   public void run() {
   }
}
