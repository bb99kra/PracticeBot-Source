package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hC extends AbstractPathStrategy {
   private Location bhR;
   private final NPC bjm;
   private final NavigatorParameters bjn;
   private Entity apX;

   public hC(NPC var1, Entity var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      this.bjn = var3;
      this.apX = var2;
      this.bjm = var1;
      this.bhR = var3.iY().apply(var2);
   }

   public hC(NPC var1, Location var2, NavigatorParameters var3) {
      super(TargetType.LOCATION);
      this.bjn = var3;
      this.bhR = var2;
      this.bjm = var1;
   }

   @Override
   public Location getCurrentDestination() {
      return this.bhR;
   }

   @Override
   public Iterable<Vector> getPath() {
      return null;
   }

   @Override
   public Location getTargetAsLocation() {
      return this.bhR;
   }

   @Override
   public void stop() {
   }

   @Override
   public boolean update() {
      if (this.getCancelReason() == null && this.bjm.nr().getWorld() == this.bhR.getWorld()) {
         Location var1 = this.bjm.jw().getLocation();
         if (this.bjn.a(var1, this.bhR)) {
            if (this.bjm.ns()) {
               this.bjm.jw().setVelocity(new Vector(0, 0, 0));
            }

            return true;
         } else {
            if (this.apX != null) {
               this.bhR = this.bjn.iY().apply(this.apX);
            }

            Vector var2 = var1.toVector().add(this.bhR.toVector().subtract(var1.toVector()).normalize());
            Location var3 = var2.toLocation(this.bhR.getWorld());
            if (!this.bjm.ns() && var2.getBlockY() > var1.getBlockY()) {
               Block var4 = var3.getBlock();

               while (var4.getY() > var1.getBlockY() && !MinecraftBlockExaminer.b(var4.getRelative(BlockFace.DOWN))) {
                  var4 = var4.getRelative(BlockFace.DOWN);
                  if (var4.getY() <= 0) {
                     var4 = var3.getBlock();
                     break;
                  }
               }

               var3 = var4.getLocation();
               var2 = var3.toVector();
            }

            double var23 = var2.getX() - var1.getX();
            double var6 = var2.getY() - var1.getY();
            double var8 = var2.getZ() - var1.getZ();
            double var10 = var23 * var23 + var8 * var8;
            double var12 = var10 + var6 * var6;
            if (this.bjm.ns()) {
               Vector var14 = this.bjm.jw().getVelocity();
               double var15 = var14.getX();
               double var17 = var14.getY();
               double var19 = var14.getZ();
               var15 += (Math.signum(var23) * 0.5 - var15) * 0.1;
               var17 += (Math.signum(var6) - var17) * 0.1;
               var19 += (Math.signum(var8) * 0.5 - var19) * 0.1;
               var14.setX(var15).setY(var17).setZ(var19).multiply(this.bjn.jg());
               this.bjm.jw().setVelocity(var14);
               float var21 = (float)(Math.atan2(var19, var15) * 180.0 / Math.PI) - 90.0F;
               float var22 = var21 - var1.getYaw();

               while (var22 >= 180.0F) {
                  var22 -= 360.0F;
               }

               while (var22 < -180.0F) {
                  var22 += 360.0F;
               }

               if (this.bjm.jw().getType() != EntityType.ENDER_DRAGON) {
                  lc.setVerticalMovement(this.bjm.jw(), 0.5);
                  lc.setHeadAndBodyYaw(this.bjm.jw(), var1.getYaw() + var22);
               }
            } else if (this.bjm.jw() instanceof LivingEntity) {
               lc.setDestination(this.bjm.jw(), var2.getX(), var2.getY(), var2.getZ(), this.bjn.jh());
            } else {
               Vector var24 = var2.subtract(var1.toVector()).normalize().multiply(0.2);
               Block var26 = var1.getBlock();
               if (var12 > 0.0 && var6 >= 1.0 && var10 <= 2.75 || var6 >= 0.2 && MinecraftBlockExaminer.c(var26)) {
                  var24.add(new Vector(0.0, 0.75, 0.0));
               }

               lp.d(this.bjm.jw(), var3);
               this.bjm.jw().setVelocity(var24);
            }

            return false;
         }
      } else {
         return true;
      }
   }
}
