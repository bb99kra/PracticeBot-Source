package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.Annotation;
import org.bukkit.event.inventory.InventoryAction;

class InventoryMenu$InventoryMenuInfo$1 implements ClickHandler {
   InventoryMenu$InventoryMenuInfo$1(InventoryMenu$InventoryMenuInfo var1, MenuSlot var2) {
      this.aCm = var2;
   }

   @Override
   public Class<? extends Annotation> annotationType() {
      return ClickHandler.class;
   }

   @Override
   public InventoryAction[] lW() {
      return new InventoryAction[0];
   }

   @Override
   public int[] lX() {
      return this.aCm.lX();
   }
}
