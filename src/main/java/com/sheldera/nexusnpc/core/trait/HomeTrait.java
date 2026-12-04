package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iR;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

@TraitName("hometrait")
public class HomeTrait extends Trait {
   @Persist
   private int delay = -1;
   @Persist
   private double distance = -1.0;
   @Persist
   private Location location;
   @Persist
   private iR strategy = iR.TELEPORT;
   private int t;

   public HomeTrait() {
      super($e$0);
   }

   public int getDelayTicks() {
      return this.delay;
   }

   public double getDistanceBlocks() {
      return this.distance;
   }

   public Location getHomeLocation() {
      return this.location == null ? null : this.location.clone();
   }

   public iR getReturnStrategy() {
      return this.strategy;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.location != null && this.location.getWorld() != null && !this.npc.jn().isNavigating()) {
         Location var1 = this.npc.nr();
         if (var1 != null && var1.getWorld() != null) {
            boolean var2 = var1.getWorld().equals(this.location.getWorld());
            double var3 = var2 ? var1.distanceSquared(this.location) : Double.POSITIVE_INFINITY;
            if (var3 < 0.01) {
               this.t = 0;
            } else {
               this.t++;
               if ((this.t > this.delay || this.delay == -1) && (this.distance == -1.0 || var3 >= this.distance * this.distance)) {
                  if (this.strategy == iR.TELEPORT) {
                     this.npc.a(this.location, TeleportCause.PLUGIN);
                  } else if (this.strategy == iR.PATHFIND && var2) {
                     this.npc.jn().setTarget(this.location);
                     this.npc.jn().iK().j(0.9).k(0.0).i(1.0);
                  } else if (this.strategy == iR.PATHFIND) {
                     this.npc.a(this.location, TeleportCause.PLUGIN);
                  }
               }
            }
         } else {
            this.t = 0;
         }
      } else {
         this.t = 0;
      }
   }

   public void setDelayTicks(int var1) {
      this.delay = var1;
   }

   public void setDistanceBlocks(double var1) {
      this.distance = var1;
   }

   public void setHomeLocation(Location var1) {
      this.location = var1 == null ? null : var1.clone();
      this.t = 0;
   }

   public void setReturnStrategy(iR var1) {
      this.strategy = var1;
   }
}
