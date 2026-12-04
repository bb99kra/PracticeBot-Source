package com.sheldera.nexusnpc.api.astar.pathfinder;

import java.util.List;
import org.bukkit.util.Vector;

public interface PathPoint {
   void a(PathPoint$PathCallback var1);

   default PathPoint e(Vector var1) {
      return this.r(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   default PathPoint a(Vector var1, float var2) {
      return this.a(var1.getBlockX(), var1.getBlockY(), var1.getBlockZ(), var2);
   }

   PathPoint r(int var1, int var2, int var3);

   PathPoint a(int var1, int var2, int var3, float var4);

   Vector kb();

   PathPoint kc();

   List<Vector> kd();

   Vector ke();

   void g(List<Vector> var1);

   void f(Vector var1);
}
