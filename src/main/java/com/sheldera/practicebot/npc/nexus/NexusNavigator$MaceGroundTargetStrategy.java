package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nM;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class NexusNavigator$MaceGroundTargetStrategy extends AbstractPathStrategy implements EntityTarget {
   private static final double TARGET_MARGIN = 0.5;
   private static final double RETARGET_DISTANCE_SQUARED = 1.0;
   private final Entity entity;
   private final NavigatorParameters parameters;
   private final Player target;
   private final int retargetJitterTicks = ThreadLocalRandom.current().nextInt(5);
   private ht navigator;
   private Location pathTarget;
   private int ticksSincePathRefresh;

   NexusNavigator$MaceGroundTargetStrategy(Entity var1, Player var2, NavigatorParameters var3) {
      super(TargetType.ENTITY);
      this.entity = var1;
      this.target = var2;
      this.parameters = var3;
   }

   @Override
   public Location getCurrentDestination() {
      Location var1 = lc.getDestination(this.entity);
      return var1 != null ? var1 : (this.pathTarget != null ? this.pathTarget.clone() : this.target.getLocation());
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.navigator == null ? null : this.navigator.getPath();
   }

   @Override
   public Entity getTarget() {
      return this.target;
   }

   @Override
   public Location getTargetAsLocation() {
      return this.target.getLocation();
   }

   @Override
   public boolean isAggressive() {
      return false;
   }

   boolean targets(Player var1) {
      return var1 != null && this.target.getUniqueId().equals(var1.getUniqueId());
   }

   @Override
   public void stop() {
      if (this.navigator != null) {
         this.navigator.stop();
         this.navigator = null;
      }
   }

   @Override
   public boolean update() {
      if (!nM.al(this.target)) {
         this.setCancelReason(CancelReason.TARGET_DIED);
         return true;
      } else if (this.target.getWorld() != this.entity.getWorld()) {
         this.setCancelReason(CancelReason.TARGET_MOVED_WORLD);
         return true;
      } else {
         Location var1 = this.entity.getLocation();
         Location var2 = this.target.getLocation();
         double var3 = var1.getX() - var2.getX();
         double var5 = var1.getZ() - var2.getZ();
         if (Math.abs(var1.getY() - var2.getY()) < 1.0 && var3 * var3 + var5 * var5 <= 0.25) {
            this.stop();
            this.pathTarget = var2.clone();
            this.ticksSincePathRefresh = 0;
            return false;
         } else {
            this.ticksSincePathRefresh++;
            boolean var7 = this.entity.isOnGround() && Math.abs(this.entity.getVelocity().getY()) < 0.08;
            double var8 = var3 * var3 + var5 * var5;
            int var10 = (var8 <= 64.0 ? 10 : (var8 <= 400.0 ? 16 : 24)) + this.retargetJitterTicks;
            boolean var11 = this.pathTarget == null || this.pathTarget.getWorld() != var2.getWorld() || this.pathTarget.distanceSquared(var2) >= 1.0;
            if (this.navigator == null || var7 && this.ticksSincePathRefresh >= var10 && var11) {
               this.refreshPath(var2);
            }

            if (this.navigator == null) {
               return false;
            } else {
               boolean var12 = this.navigator.update();
               CancelReason var13 = this.navigator.getCancelReason();
               if (!var12 && var13 != CancelReason.STUCK) {
                  if (var13 != null) {
                     this.setCancelReason(var13);
                     return true;
                  } else {
                     return false;
                  }
               } else {
                  if (var7 && this.ticksSincePathRefresh >= var10) {
                     this.refreshPath(var2);
                  }

                  return false;
               }
            }
         }
      }
   }

   private void refreshPath(Location var1) {
      this.stop();
      this.pathTarget = var1.clone();
      this.navigator = lc.getTargetNavigator(this.entity, this.pathTarget, this.parameters);
      this.ticksSincePathRefresh = 0;
   }
}
