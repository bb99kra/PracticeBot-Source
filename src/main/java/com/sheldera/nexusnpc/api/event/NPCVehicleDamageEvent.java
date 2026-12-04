package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.event.vehicle.VehicleDamageEvent;

public class NPCVehicleDamageEvent extends NPCEvent implements Cancellable {
   private final Entity aAl;
   private final VehicleDamageEvent aAm;
   private static final HandlerList aAn = new HandlerList();

   public NPCVehicleDamageEvent(NPC var1, VehicleDamageEvent var2) {
      super(var1);
      this.aAm = var2;
      this.aAl = var2.getAttacker();
   }

   public Entity lg() {
      return this.aAl;
   }

   public VehicleDamageEvent lI() {
      return this.aAm;
   }

   @Override
   public HandlerList getHandlers() {
      return aAn;
   }

   @Override
   public boolean isCancelled() {
      return this.aAm.isCancelled();
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aAm.setCancelled(var1);
   }

   public static HandlerList getHandlerList() {
      return aAn;
   }
}
