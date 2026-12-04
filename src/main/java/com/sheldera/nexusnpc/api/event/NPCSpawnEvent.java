package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;

public class NPCSpawnEvent extends NPCEvent implements Cancellable {
   private boolean aqm = false;
   private final Location azX;
   private final SpawnReason azY;
   private static final HandlerList azZ = new HandlerList();

   public NPCSpawnEvent(NPC var1, Location var2, SpawnReason var3) {
      super(var1);
      this.azX = var2;
      this.azY = var3;
   }

   @Override
   public HandlerList getHandlers() {
      return azZ;
   }

   public Location getLocation() {
      return this.azX.clone();
   }

   public SpawnReason lE() {
      return this.azY;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public static HandlerList getHandlerList() {
      return azZ;
   }
}
