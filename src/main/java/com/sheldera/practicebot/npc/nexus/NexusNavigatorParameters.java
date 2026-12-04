package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.practicebot.x.ug;
import com.sheldera.practicebot.x.um;
import java.util.function.Supplier;
import org.bukkit.Location;

final class NexusNavigatorParameters implements ug {
   private final NavigatorParameters delegate;

   NexusNavigatorParameters(NavigatorParameters var1) {
      this.delegate = var1;
   }

   @Override
   public ug avoidWater(boolean var1) {
      this.delegate.r(var1);
      return this;
   }

   @Override
   public ug baseSpeed(float var1) {
      this.delegate.c(var1);
      return this;
   }

   @Override
   public ug distanceMargin(double var1) {
      this.delegate.j(var1);
      return this;
   }

   @Override
   public ug fallDistance(int var1) {
      this.delegate.x1(var1);
      return this;
   }

   @Override
   public ug lookAt(Supplier<Location> var1) {
      this.delegate.c(var1 == null ? null : var1x -> (Location)var1.get());
      return this;
   }

   @Override
   public ug clearLookAt() {
      this.delegate.c(null);
      return this;
   }

   @Override
   public ug pathDistanceMargin(double var1) {
      this.delegate.k(var1);
      return this;
   }

   @Override
   public ug pathfinderType(um var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("pathfinder type cannot be null");
      } else {
         NavigatorParameters var10000 = this.delegate;
         switch (var1) {
            case MINECRAFT:
               var10000.a(PathfinderType.MINECRAFT);
               return this;
            default:
               throw new MatchException(null, null);
         }
      }
   }

   @Override
   public ug range(float var1) {
      this.delegate.e(var1);
      return this;
   }

   @Override
   public ug speedModifier(float var1) {
      this.delegate.g(var1);
      return this;
   }

   @Override
   public ug stationaryTicks(int var1) {
      this.delegate.y0(var1);
      return this;
   }

   @Override
   public ug straightLineTargetingDistance(float var1) {
      this.delegate.h(var1);
      return this;
   }

   @Override
   public ug stuckAction(Object var1) {
      if (var1 != null && !(var1 instanceof StuckAction)) {
         throw new IllegalArgumentException("unsupported stuck action: " + var1.getClass().getName());
      } else {
         this.delegate.a((StuckAction)var1);
         return this;
      }
   }

   @Override
   public ug updatePathRate(int var1) {
      this.delegate.y1(var1);
      return this;
   }

   @Override
   public ug useNewPathfinder(boolean var1) {
      this.delegate.t(var1);
      return this;
   }
}
