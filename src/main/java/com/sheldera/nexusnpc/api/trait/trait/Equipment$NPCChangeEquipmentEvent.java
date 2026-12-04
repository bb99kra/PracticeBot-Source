package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.event.NPCEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class Equipment$NPCChangeEquipmentEvent extends NPCEvent {
   private final Equipment$EquipmentSlot aIk;
   private final ItemStack aIl;
   private static final HandlerList aIm = new HandlerList();

   public Equipment$NPCChangeEquipmentEvent(NPC var1, Equipment$EquipmentSlot var2, ItemStack var3) {
      super(var1);
      this.aIk = var2;
      this.aIl = var3;
   }

   @Override
   public HandlerList getHandlers() {
      return aIm;
   }

   public Equipment$EquipmentSlot oe() {
      return this.aIk;
   }

   public ItemStack of() {
      return this.aIl;
   }

   public static HandlerList getHandlerList() {
      return aIm;
   }
}
