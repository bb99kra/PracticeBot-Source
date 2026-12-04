package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.util.DataKey;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.meta.ItemMeta;

public class NexusSerialiseMetaEvent extends NexusEvent {
   private final DataKey aAx;
   private final ItemMeta aAy;
   private static final HandlerList aAz = new HandlerList();

   public NexusSerialiseMetaEvent(DataKey var1, ItemMeta var2) {
      this.aAx = var1;
      this.aAy = var2;
   }

   @Override
   public HandlerList getHandlers() {
      return aAz;
   }

   public DataKey lJ() {
      return this.aAx;
   }

   public ItemMeta lM() {
      return this.aAy;
   }

   public static HandlerList getHandlerList() {
      return aAz;
   }
}
