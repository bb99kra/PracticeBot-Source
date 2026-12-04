package com.sheldera.nexusnpc.api.event;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

public class NPCMoveEvent extends Event implements Cancellable {
   private boolean aqm;
   private Location atX;
   private final NPC azr;
   private Location aua;
   private static final HandlerList azs = new HandlerList();

   public NPCMoveEvent(NPC var1, Location var2, Location var3) {
      this.azr = var1;
      this.atX = var2;
      this.aua = var3;
   }

   public Location lt() {
      return this.atX;
   }

   @NotNull
   @Override
   public HandlerList getHandlers() {
      return azs;
   }

   public NPC getNPC() {
      return this.azr;
   }

   public Location lu() {
      return this.aua;
   }

   @Override
   public boolean isCancelled() {
      return this.aqm;
   }

   @Override
   public void setCancelled(boolean var1) {
      this.aqm = var1;
   }

   public void e(Location var1) {
      Objects.requireNonNull(var1, azt);
      Objects.requireNonNull(var1.getWorld(), azu);
      this.atX = var1;
   }

   public void f(Location var1) {
      Objects.requireNonNull(var1, azv);
      Objects.requireNonNull(var1.getWorld(), azw);
      this.aua = var1;
   }

   @Override
   public String toString() {
      return azx + this.azr + azy + this.atX + azz + this.aua + azA + this.aqm + '}';
   }

   public static HandlerList getHandlerList() {
      return azs;
   }
}
