package com.sheldera.nexusnpc.api.trait.trait;

import org.bukkit.inventory.EquipmentSlot;

public enum Equipment$EquipmentSlot {
   BODY(6),
   BOOTS(4),
   CHESTPLATE(2),
   HAND(0),
   HELMET(1),
   LEGGINGS(3),
   OFF_HAND(5),
   SADDLE(7);

   private final int index;

   private Equipment$EquipmentSlot(int var3) {
      this.index = var3;
   }

   int getIndex() {
      return this.index;
   }

   public EquipmentSlot toBukkit() {
      switch (this) {
         case BODY:
            return EquipmentSlot.BODY;
         case BOOTS:
            return EquipmentSlot.FEET;
         case CHESTPLATE:
            return EquipmentSlot.CHEST;
         case HAND:
            return EquipmentSlot.HAND;
         case HELMET:
            return EquipmentSlot.HEAD;
         case LEGGINGS:
            return EquipmentSlot.LEGS;
         case OFF_HAND:
            return EquipmentSlot.OFF_HAND;
         case SADDLE:
            return EquipmentSlot.SADDLE;
         default:
            return null;
      }
   }
}
