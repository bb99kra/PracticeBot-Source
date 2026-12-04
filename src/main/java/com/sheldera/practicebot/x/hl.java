package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$PathRequest;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.SwimmingNeighbourExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hl extends AbstractPathStrategy {
   private Location bhQ;
   private final Location bhR;
   private final NPC bhS;
   private final NavigatorParameters bhT;
   private Path bhU;
   private hp bhV;
   static final AStarMachine<VectorNode, Path> bhW = AStarMachine.jQ();

   public hl(NPC var1, Iterable<Vector> var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      this.bhT = var3;
      this.bhS = var1;
      ArrayList var4 = Lists.newArrayList(var2);
      this.bhR = ((Vector)var4.get(var4.size() - 1)).toLocation(var1.nr().getWorld());
      this.bhU = new Path(var4);
   }

   public hl(NPC var1, Location var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      this.bhT = var3;
      this.bhS = var1;
      if (MinecraftBlockExaminer.d(var1.jw())) {
         var3.a(new SwimmingNeighbourExaminer());
      }

      if (!MinecraftBlockExaminer.a(var2.getBlock())) {
         var2 = MinecraftBlockExaminer.b(var2, 2);
      }

      this.bhR = var2;
      if (var3.je() == PathfinderType.NEXUS_ASYNC) {
         this.bhV = new ho(
            NexusCoreAPI.ia().a(new AsyncChunkCache$PathRequest(var1.jw().getLocation(), var2, 1, var3, gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt()))
         );
      } else {
         this.bhV = new hm(var3, var1.jw().getLocation(), this.bhR);
      }
   }

   @Override
   public Location getCurrentDestination() {
      return this.bhQ != null ? this.bhQ : this.bhR.clone();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.bhU == null ? null : this.bhU.getPath();
   }

   @Override
   public Location getTargetAsLocation() {
      return this.bhR;
   }

   @Override
   public void stop() {
      if (this.bhU != null && this.bhT.iU()) {
         lp.a(this.bhU.b(this.bhS.jw().getWorld()), null);
      }

      if (this.bhV != null) {
         this.bhV.cancel();
         this.bhV = null;
      }

      this.bhU = null;
   }

   @Override
   public boolean update() {
      if (this.bhV != null) {
         CancelReason var1 = this.bhV.pK();
         if (var1 != null) {
            this.setCancelReason(var1);
            return true;
         }

         if (this.bhV.pJ() == null) {
            return false;
         }

         this.bhU = this.bhV.pJ();
         if (this.bhU != null && this.bhT.iU()) {
            lp.a(this.bhU.b(this.bhR.getWorld()), lp.c(bhX, bhY));
         }

         this.bhV = null;
      }

      if (this.getCancelReason() == null && this.bhU != null && !this.bhU.jY()) {
         Location var12 = this.bhS.jw().getLocation();
         if (this.bhQ == null) {
            this.bhQ = this.bhU.ka().toLocation(var12.getWorld());
         }

         if (this.bhT.a(var12, this.bhQ)) {
            this.bhU.a(this.bhS);
            if (this.bhU.jY()) {
               return true;
            } else {
               this.bhQ = null;
               return false;
            }
         } else {
            if (this.bhT.iU()) {
               this.bhS.jw().getWorld().playEffect(this.bhQ, Effect.ENDER_SIGNAL, 0);
            }

            if (Messaging.ow()) {
               Vector var2 = this.bhQ.clone().subtract(var12).toVector().normalize().multiply(0.2 * this.bhT.jh());
               if (this.bhQ.distance(var12) < 0.12) {
                  var2.multiply(Math.max(this.bhQ.distance(var12) / 0.12, 0.7));
               }

               this.bhS.jw().setVelocity(var2);
            } else if (this.bhS.jw() instanceof LivingEntity && this.bhS.jw().getType() != EntityType.ARMOR_STAND) {
               lc.setDestination(this.bhS.jw(), this.bhQ.getX(), this.bhQ.getY(), this.bhQ.getZ(), this.bhT.jh());
            } else {
               Vector var13 = this.bhQ.toVector().subtract(var12.toVector()).normalize().multiply(0.2 * this.bhT.jh());
               boolean var3 = MinecraftBlockExaminer.c(var12.getBlock());
               double var4 = this.bhQ.getX() - var12.getX();
               double var6 = this.bhQ.getY() - var12.getY();
               double var8 = this.bhQ.getZ() - var12.getZ();
               double var10 = Math.sqrt(var4 * var4 + var8 * var8);
               if (var6 >= 1.0 && var10 <= 0.4 || var6 >= 0.2 && var3) {
                  var13.add(new Vector(0.0, 0.75, 0.0));
               }

               this.bhS.jw().setVelocity(var13);
               lp.d(this.bhS.jw(), this.bhQ);
            }

            this.bhU.run(this.bhS);
            return false;
         }
      } else {
         return true;
      }
   }
}
