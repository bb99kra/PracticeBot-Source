package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

public class NexusDeserialiseMetaEvent extends Event {
   private final ItemStack aAo;
   private final DataKey aAp;
   private static final HandlerList aAq = new HandlerList();

   public NexusDeserialiseMetaEvent(DataKey var1, ItemStack var2) {
      this.aAp = var1;
      this.aAo = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return aAq;
   }

   public ItemStack getItemStack() {
      return this.aAo;
   }

   public DataKey lJ() {
      return this.aAp;
   }

   public static HandlerList getHandlerList() {
      return aAq;
   }
}
