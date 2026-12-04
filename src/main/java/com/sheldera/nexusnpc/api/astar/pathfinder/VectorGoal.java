package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.astar.AStarGoal;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class VectorGoal implements AStarGoal<VectorNode> {
   private final Vector avY;
   private final float avZ;

   public VectorGoal(Location var1, float var2) {
      this.avZ = var2;
      this.avY = var1.toVector().setX(var1.getBlockX()).setY(var1.getBlockY()).setZ(var1.getBlockZ());
   }

   public float a(VectorNode var1, VectorNode var2) {
      return var1.e(var2);
   }

   public Vector kg() {
      return this.avY.clone();
   }

   public float b(VectorNode var1) {
      return var1.g(this.avY);
   }

   public float c(VectorNode var1) {
      return var1.h(this.avY);
   }

   public boolean d(VectorNode var1) {
      return this.avY.equals(var1.awc) || var1.g(this.avY) <= this.avZ;
   }
}
