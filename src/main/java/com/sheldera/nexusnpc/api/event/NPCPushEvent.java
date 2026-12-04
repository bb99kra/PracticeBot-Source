package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.HandlerList;
import org.bukkit.util.Vector;

public class NPCPushEvent extends NPCEvent implements Cancellable {
   private boolean aqm;
   private final Vector azG;
   private final Entity azH;
   private static final HandlerList azI = new HandlerList();

   public NPCPushEvent(NPC var1, Vector var2, Entity var3) {
      super(var1);
      this.azG = var2;
      this.azH = var3;
   }

   public Vector lx() {
      return this.azG;
   }

   @Override
   public HandlerList getHandlers() {
      return azI;
   }

   public Entity ly() {
      return this.azH;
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
      return azI;
   }
}
