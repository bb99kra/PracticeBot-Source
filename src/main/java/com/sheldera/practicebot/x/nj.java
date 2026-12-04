package com.sheldera.practicebot.x;

import java.util.Random;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class nj extends MoveControl {
   protected LivingEntity entity;
   private int boj;
   public boolean moving;
   protected double speedMod;
   protected double tx;
   protected double ty;
   protected double tz;

   public nj(LivingEntity var1) {
      super(a(var1));
      this.entity = var1;
      this.tx = var1.getX();
      this.ty = var1.getY();
      this.tz = var1.getZ();
   }

   private static Mob a(LivingEntity var0) {
      return (Mob)(var0 instanceof Mob ? (Mob)var0 : new Slime(EntityTypes.SLIME, var0.level()));
   }

   public double getSpeedModifier() {
      return this.speedMod;
   }

   public double getWantedX() {
      return this.tx;
   }

   public double getWantedY() {
      return this.ty;
   }

   public double getWantedZ() {
      return this.tz;
   }

   public boolean hasWanted() {
      return this.moving;
   }

   protected float rotlerp(float var1, float var2, float var3) {
      float var4 = Mth.wrapDegrees(var2 - var1);
      if (var4 > var3) {
         var4 = var3;
      }

      if (var4 < -var3) {
         var4 = -var3;
      }

      float var5 = var1 + var4;
      if (var5 < 0.0F) {
         var5 += 360.0F;
      } else if (var5 > 360.0F) {
         var5 -= 360.0F;
      }

      return var5;
   }

   public void setWantedPosition(double var1, double var3, double var5, double var7) {
      this.tx = var1;
      this.ty = var3;
      this.tz = var5;
      this.speedMod = var7;
      this.moving = true;
   }

   public void tick() {
      this.entity.zza = 0.0F;
      if (this.moving) {
         this.moving = false;
         double var1 = this.tx - this.entity.getX();
         double var3 = this.tz - this.entity.getZ();
         double var5 = this.ty - this.entity.getY();
         double var7 = Math.sqrt(var1 * var1 + var5 * var5 + var3 * var3);
         if (!(var7 < 2.5E-7)) {
            double var9 = Math.sqrt(var1 * var1 + var3 * var3);
            if (var9 > 0.4) {
               float var11 = (float)Math.toDegrees(Mth.atan2(var3, var1)) - 90.0F;
               this.entity.setYRot(this.rotlerp(this.entity.getYRot(), var11, 90.0F));
               lc.setHeadYaw(this.entity.getBukkitEntity(), this.entity.getYRot());
            }

            this.entity.zza = (float)(this.speedMod * this.entity.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue());
            this.entity.setSpeed(this.entity.zza);
            if (this.entity instanceof Slime && this.boj-- <= 0) {
               this.boj = new Random().nextInt(20) + 10;
               if (((Slime)this.entity).isAggressive()) {
                  this.boj /= 3;
               }

               ((Slime)this.entity).getJumpControl().jump();
            } else {
               BlockPos var14 = this.entity.blockPosition();
               BlockState var12 = this.entity.level().getBlockState(var14);
               VoxelShape var13 = var12.getCollisionShape(this.entity.level(), var14);
               if (var5 >= this.entity.maxUpStep() && var9 < Math.max(1.0F, this.entity.getBbWidth())
                  || !var13.isEmpty() && this.entity.getY() < var13.max(Axis.Y) + var14.getY() && !var12.is(BlockTags.DOORS) && !var12.is(BlockTags.FENCES)) {
                  lc.setShouldJump(this.entity.getBukkitEntity());
               }
            }
         }
      }
   }
}
