package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.Plan;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.util.BlockVector;
import org.bukkit.util.Vector;

public class VectorNode extends AStarNode implements PathPoint {
   private float awa = -1.0F;
   List<PathPoint$PathCallback> aoP;
   private final VectorNode$PathInfo awb;
   Vector awc;
   Vector awd;
   List<Vector> awe;
   private static final float awf = 1.01F;

   public VectorNode(VectorGoal var1, Location var2, BlockSource var3, NavigatorParameters var4) {
      this(null, new BlockVector(var2.getBlockX(), var2.getBlockY(), var2.getBlockZ()), new VectorNode$PathInfo(var3, var4, var1));
   }

   public VectorNode(VectorNode var1, Vector var2, VectorNode$PathInfo var3) {
      super(var1);
      this.awc = var2;
      this.awb = var3;
   }

   @Override
   public void a(PathPoint$PathCallback var1) {
      if (this.aoP == null) {
         this.aoP = new ArrayList<>();
      }

      this.aoP.add(var1);
   }

   @Override
   public Plan jS() {
      return new Path(this.jW(), this.awb.awh.kg());
   }

   public VectorNode s(int var1, int var2, int var3) {
      return new VectorNode(this, new BlockVector(var1, var2, var3), this.awb);
   }

   @Override
   public PathPoint a(int var1, int var2, int var3, float var4) {
      VectorNode var5 = this.s(var1, var2, var3);
      var5.awa = var5.kh() + var4;
      return var5;
   }

   public float g(Vector var1) {
      int var2 = Math.abs(this.awc.getBlockX() - var1.getBlockX());
      int var3 = Math.abs(this.awc.getBlockY() - var1.getBlockY());
      int var4 = Math.abs(this.awc.getBlockZ() - var1.getBlockZ());
      return Math.max(var2, Math.max(var3, var4));
   }

   public float e(VectorNode var1) {
      return this.g(var1.awc);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         VectorNode var2 = (VectorNode)var1;
         return Objects.equals(this.awc, var2.awc);
      } else {
         return false;
      }
   }

   private float kh() {
      if (this.awa == -1.0F) {
         this.awa = 0.0F;

         for (BlockExaminer var4 : this.awb.awi.iZ()) {
            this.awa = this.awa + var4.b(this.awb.awg, this);
         }
      }

      return this.awa;
   }

   @Override
   public Vector kb() {
      return this.awb.awh.kg();
   }

   @Override
   public Iterable<AStarNode> jT() {
      List var1 = null;

      for (BlockExaminer var5 : this.awb.awi.iZ()) {
         if (var5 instanceof BlockExaminer$ReplacementNeighbourGenerator) {
            var1 = ((BlockExaminer$ReplacementNeighbourGenerator)var5).d(this.awb.awg, this);
            break;
         }
      }

      if (var1 == null) {
         var1 = this.d(this.awb.awg, this);
      }

      for (BlockExaminer var12 : this.awb.awi.iZ()) {
         if (var12 instanceof BlockExaminer$AdditionalNeighbourGenerator) {
            ((BlockExaminer$AdditionalNeighbourGenerator)var12).a(this.awb.awg, this, var1);
         }
      }

      ArrayList var7 = new ArrayList(var1.size());

      for (PathPoint var11 : var1) {
         if (this.a(var11)) {
            var7.add((AStarNode)var11);
         }
      }

      return var7;
   }

   public List<PathPoint> d(BlockSource var1, PathPoint var2) {
      return this.a(var1, var2, true);
   }

   public List<PathPoint> a(BlockSource var1, PathPoint var2, boolean var3) {
      ArrayList var4 = new ArrayList(26);

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            int var7 = this.awc.getBlockY() + var6;
            if (var1.B(var7)) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  if ((var5 != 0 || var6 != 0 || var8 != 0)
                     && (
                        !var3
                           || var5 == 0
                           || var8 == 0
                           || this.a(var2.r(this.awc.getBlockX() + var5, var7, this.awc.getBlockZ()))
                              && this.a(var2.r(this.awc.getBlockX(), var7, this.awc.getBlockZ() + var8))
                     )) {
                     var4.add(var2.r(this.awc.getBlockX() + var5, var7, this.awc.getBlockZ() + var8));
                  }
               }
            }
         }
      }

      return var4;
   }

   @Override
   public PathPoint kc() {
      return (PathPoint)this.jU();
   }

   @Override
   public List<Vector> kd() {
      return this.awe;
   }

   @Override
   public Vector ke() {
      if (this.awd == null) {
         this.awd = this.awc.clone();
      }

      return this.awd.setX(this.awc.getBlockX()).setY(this.awc.getBlockY()).setZ(this.awc.getBlockZ());
   }

   @Override
   public int hashCode() {
      return 31 + (this.awc == null ? 0 : this.awc.hashCode());
   }

   public float h(Vector var1) {
      return (this.g(var1) + this.kh()) * 1.01F;
   }

   private boolean a(PathPoint var1) {
      boolean var2 = false;
      BlockExaminer var3 = null;

      for (BlockExaminer var7 : this.awb.awi.iZ()) {
         BlockExaminer$StandableState var8 = var7.a(this.awb.awg, var1);
         if (var8 == BlockExaminer$StandableState.STANDABLE) {
            var2 = true;
            if (var7.c(this.awb.awg, var1) == BlockExaminer$PassableState.PASSABLE) {
               return true;
            }

            var3 = var7;
            break;
         }
      }

      if (!var2) {
         return false;
      } else {
         boolean var10 = false;

         for (BlockExaminer var14 : this.awb.awi.iZ()) {
            if (var14 != var3) {
               BlockExaminer$PassableState var9 = var14.c(this.awb.awg, var1);
               if (var9 == BlockExaminer$PassableState.PASSABLE) {
                  var10 = true;
                  break;
               }
            }
         }

         return var10;
      }
   }

   @Override
   public void g(List<Vector> var1) {
      this.awe = var1;
   }

   @Override
   public void f(Vector var1) {
      this.awc = var1;
   }
}
