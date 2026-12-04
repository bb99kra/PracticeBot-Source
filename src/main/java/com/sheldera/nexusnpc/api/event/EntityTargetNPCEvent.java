package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.EntityTargetEvent.TargetReason;

public class EntityTargetNPCEvent extends NPCEvent implements Cancellable {
   private final EntityTargetEvent ayC;
   private static final HandlerList ayD = new HandlerList();

   public EntityTargetNPCEvent(EntityTargetEvent var1, NPC var2) {
      super(var2);
      this.ayC = var1;
   }

   public Entity jw() {
      return this.ayC.getEntity();
   }

   @Override
   public HandlerList getHandlers() {
      return ayD;
   }

   public TargetReason kX() {
      return this.ayC.getReason();
   }

   @Override
   public boolean isCancelled() {
      return this.ayC.isCancelled();
   }

   @Override
   public void setCancelled(boolean var1) {
      this.ayC.setCancelled(var1);
   }

   public static HandlerList getHandlerList() {
      return ayD;
   }
}
