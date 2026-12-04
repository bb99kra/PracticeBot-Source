package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.astar.AStarMachine$AStarState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.FlyingBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.ArrayList;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class hr extends AbstractPathStrategy {
   private int bhZ;
   private final NPC bii;
   private final NavigatorParameters bij;
   private Path bhU;
   private boolean bik;
   private AStarMachine$AStarState<VectorNode> bib;
   private final Location bil;
   private Vector avQ;
   private static AStarMachine<VectorNode, Path> bhW = AStarMachine.jQ();

   public hr(NPC var1, Iterable<Vector> var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      ArrayList var4 = Lists.newArrayList(var2);
      this.bil = ((Vector)var4.get(var4.size() - 1)).toLocation(var1.nr().getWorld());
      this.bij = var3;
      this.bii = var1;
      this.a(new Path(var4));
   }

   public hr(NPC var1, Location var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      this.bil = var2;
      this.bij = var3;
      this.bii = var1;
   }

   @Override
   public Location getCurrentDestination() {
      return this.avQ != null ? this.avQ.toLocation(this.bii.jw().getWorld()) : this.bil.clone();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.bhU == null ? null : this.bhU.getPath();
   }

   @Override
   public Location getTargetAsLocation() {
      return this.bil;
   }

   private void pL() {
      boolean var1 = false;

      for (BlockExaminer var5 : this.bij.iZ()) {
         if (var5 instanceof FlyingBlockExaminer) {
            var1 = true;
            break;
         }
      }

      if (!var1) {
         this.bij.a(new FlyingBlockExaminer());
      }

      Location var6 = this.bii.jw().getLocation();
      VectorGoal var7 = new VectorGoal(this.bil, (float)this.bij.jd());
      this.bib = bhW.b(var7, new VectorNode(var7, var6, new hy(var6, this.bij.jf()), this.bij));
   }

   public void a(Path var1) {
      this.bhU = var1;
      if (this.bhU != null && !this.bhU.jY()) {
         this.avQ = this.bhU.ka();
         if (this.bij.iU()) {
            lp.a(this.bhU.b(this.bii.jw().getWorld()), lp.c(bim, bin));
         }
      } else {
         this.setCancelReason(CancelReason.STUCK);
      }

      this.bik = true;
   }

   @Override
   public void stop() {
      if (this.bhU != null && this.bij.iU()) {
         lp.a(this.bhU.b(this.bii.jw().getWorld()), null);
      }

      this.bhU = null;
   }

   @Override
   public boolean update() {
      if (!this.bik) {
         if (this.bib == null) {
            this.pL();
         }

         int var1 = gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt();
         int var2 = gw.NEXUS_PATHFINDER_ASTAR_ITERATIONS_PER_TICK.asInt();
         Path var3 = bhW.a(this.bib, var2);
         if (var3 == null) {
            if (this.bib.isEmpty()) {
               this.setCancelReason(CancelReason.STUCK);
            }

            if (var2 > 0 && var1 > 0) {
               this.bhZ += var2;
               if (this.bhZ > var1) {
                  this.setCancelReason(CancelReason.STUCK);
               }
            }
         } else {
            this.a(var3);
         }
      }

      if (this.getCancelReason() == null && this.bhU != null && !this.bhU.jY()) {
         Location var16 = this.bii.jw().getLocation();
         if (this.bij.a(var16.toVector(), this.avQ)) {
            this.bhU.a(this.bii);
            if (this.bhU.jY()) {
               return true;
            }

            this.avQ = this.bhU.ka();
         }

         if (this.bij.iU()) {
            this.bii.jw().getWorld().playEffect(this.avQ.toLocation(this.bii.jw().getWorld()), Effect.ENDER_SIGNAL, 0);
         }

         if (this.bii.jw().getType() == EntityType.PLAYER && SpigotUtil.oE()[1] > 8) {
            ItemStack var17 = ((Player)this.bii.jw()).getInventory().getChestplate();
            if (var17 != null && var17.getType() == Material.ELYTRA && !MinecraftBlockExaminer.b(var16.getBlock().getRelative(BlockFace.DOWN))) {
               lh.START_ELYTRA.play((Player)this.bii.jw());
            }
         }

         Vector var18 = this.avQ;
         double var19 = var18.getX() - var16.getX();
         double var5 = var18.getY() - var16.getY();
         double var7 = var18.getZ() - var16.getZ();
         Vector var9 = this.bii.jw().getVelocity();
         double var10 = var9.getX();
         double var12 = var9.getY();
         double var14 = var9.getZ();
         var10 += (Math.signum(var19) * 0.5 - var10) * 0.1;
         var12 += (Math.signum(var5) - var12) * 0.1;
         var14 += (Math.signum(var7) * 0.5 - var14) * 0.1;
         var9.setX(var10).setY(var12).setZ(var14).multiply(this.bij.jg());
         this.bii.jw().setVelocity(var9);
         if (this.bii.jw().getType() != EntityType.ENDER_DRAGON) {
            lc.setVerticalMovement(this.bii.jw(), 0.5);
            lp.d(this.bii.jw(), var18.toLocation(this.bii.jw().getWorld()));
         }

         this.bhU.run(this.bii);
         return false;
      } else {
         return true;
      }
   }
}
