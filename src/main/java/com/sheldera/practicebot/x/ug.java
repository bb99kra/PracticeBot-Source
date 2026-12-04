package com.sheldera.practicebot.x;

import java.util.function.Supplier;
import org.bukkit.Location;

public interface ug {
   ug avoidWater(boolean var1);

   ug baseSpeed(float var1);

   ug distanceMargin(double var1);

   ug fallDistance(int var1);

   ug lookAt(Supplier<Location> var1);

   ug clearLookAt();

   ug pathDistanceMargin(double var1);

   ug pathfinderType(um var1);

   ug range(float var1);

   ug speedModifier(float var1);

   ug stationaryTicks(int var1);

   ug straightLineTargetingDistance(float var1);

   ug stuckAction(Object var1);

   ug updatePathRate(int var1);

   ug useNewPathfinder(boolean var1);
}
