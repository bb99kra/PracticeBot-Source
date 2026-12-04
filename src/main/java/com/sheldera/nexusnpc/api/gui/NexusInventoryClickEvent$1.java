package com.sheldera.nexusnpc.api.gui;

import org.bukkit.event.inventory.InventoryAction;

// $VF: synthetic class
class NexusInventoryClickEvent$1 {
   static {
      try {
         aCM[InventoryAction.PICKUP_ONE.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         aCM[InventoryAction.PICKUP_SOME.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         aCM[InventoryAction.PICKUP_HALF.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         aCM[InventoryAction.PICKUP_ALL.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         aCM[InventoryAction.PLACE_ALL.ordinal()] = 5;
      } catch (NoSuchFieldError var3) {
      }

      try {
         aCM[InventoryAction.PLACE_SOME.ordinal()] = 6;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aCM[InventoryAction.PLACE_ONE.ordinal()] = 7;
      } catch (NoSuchFieldError var1) {
      }
   }
}
