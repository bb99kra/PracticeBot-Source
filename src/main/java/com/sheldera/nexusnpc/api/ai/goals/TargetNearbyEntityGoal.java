package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class TargetNearbyEntityGoal implements Behavior {
   private final boolean apU;
   private final Function<Entity, Boolean> filter;
   private boolean apR;
   private final NPC apV;
   private final double apW;
   private CancelReason aps;
   private Entity apX;

   TargetNearbyEntityGoal(NPC var1, boolean var2, double var3, Function<Entity, Boolean> var5) {
      this.apV = var1;
      this.filter = var5;
      this.apU = var2;
      this.apW = var3;
   }

   @Override
   public void reset() {
      this.apV.jn().cancelNavigation();
      this.apX = null;
      this.apR = false;
      this.aps = null;
   }

   @Override
   public BehaviorStatus run() {
      if (this.apR) {
         return this.aps == null ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
      } else {
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      if (!this.apV.nv()) {
         return false;
      } else {
         List var1 = this.apV.jw().getNearbyEntities(this.apW, this.apW, this.apW);
         this.apX = null;
         Location var2 = this.apV.jw().getLocation();
         Location var3 = new Location(null, 0.0, 0.0, 0.0);
         var1.sort((var2x, var3x) -> Double.compare(var2x.getLocation(var3).distanceSquared(var2), var3x.getLocation(var3).distanceSquared(var2)));

         for (Entity var5 : var1) {
            if (this.filter.apply(var5)) {
               this.apX = var5;
               break;
            }
         }

         if (this.apX != null) {
            this.apV.jn().b(this.apX, this.apU);
            this.apV.jn().iK().a(var1x -> {
               this.aps = var1x;
               this.apR = true;
            });
            return true;
         } else {
            return false;
         }
      }
   }

   public static TargetNearbyEntityGoal$Builder aa(NPC var0) {
      return new TargetNearbyEntityGoal$Builder(var0);
   }
}
