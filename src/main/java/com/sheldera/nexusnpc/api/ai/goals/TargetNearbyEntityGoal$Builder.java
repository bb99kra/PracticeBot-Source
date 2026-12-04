package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Set;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class TargetNearbyEntityGoal$Builder {
   private boolean apU;
   private Function<Entity, Boolean> filter = var0 -> false;
   private final NPC apY;
   private double radius = 10.0;

   public TargetNearbyEntityGoal$Builder(NPC var1) {
      this.apY = var1;
   }

   public TargetNearbyEntityGoal$Builder u(boolean var1) {
      this.apU = var1;
      return this;
   }

   public TargetNearbyEntityGoal jq() {
      return new TargetNearbyEntityGoal(this.apY, this.apU, this.radius, this.filter);
   }

   public TargetNearbyEntityGoal$Builder m(double var1) {
      this.radius = var1;
      return this;
   }

   public TargetNearbyEntityGoal$Builder d(Function<Entity, Boolean> var1) {
      this.filter = var1;
      return this;
   }

   public TargetNearbyEntityGoal$Builder c(Set<EntityType> var1) {
      this.filter = var1x -> var1.contains(var1x.getType());
      return this;
   }
}
