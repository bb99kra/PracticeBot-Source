package com.sheldera.practicebot.x;

import java.util.Random;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection.EnumAxis;
import net.minecraft.tags.TagsBlock;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.shapes.VoxelShape;

public class lI extends ControllerMove {
   protected EntityLiving entity;
   private int boj;
   public boolean moving;
   protected double speedMod;
   protected double tx;
   protected double ty;
   protected double tz;

   public lI(EntityLiving var1) {
      super(a(var1));
      this.entity = var1;
      this.tx = var1.dP();
      this.ty = var1.dR();
      this.tz = var1.dV();
   }

   private static EntityInsentient a(EntityLiving var0) {
      return (EntityInsentient)(var0 instanceof EntityInsentient ? (EntityInsentient)var0 : new EntitySlime(EntityTypes.bp, var0.ao()));
   }

   public double c() {
      return this.speedMod;
   }

   public double d() {
      return this.tx;
   }

   public double e() {
      return this.ty;
   }

   public double f() {
      return this.tz;
   }

   public boolean b() {
      return this.moving;
   }

   protected float b(float var1, float var2, float var3) {
      float var4 = MathHelper.f(var2 - var1);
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

   public void a(double var1, double var3, double var5, double var7) {
      this.tx = var1;
      this.ty = var3;
      this.tz = var5;
      this.speedMod = var7;
      this.moving = true;
   }

   public void a() {
      this.entity.bP = 0.0F;
      if (this.moving) {
         this.moving = false;
         double var1 = this.tx - this.entity.dP();
         double var3 = this.tz - this.entity.dV();
         double var5 = this.ty - this.entity.dR();
         double var7 = Math.sqrt(var1 * var1 + var5 * var5 + var3 * var3);
         if (!(var7 < 2.5E-7)) {
            double var9 = Math.sqrt(var1 * var1 + var3 * var3);
            if (var9 > 0.4) {
               float var11 = (float)Math.toDegrees(MathHelper.d(var3, var1)) - 90.0F;
               this.entity.v(this.b(this.entity.ec(), var11, 90.0F));
               lc.setHeadYaw(this.entity.getBukkitEntity(), this.entity.ec());
            }

            this.entity.bP = (float)(this.speedMod * this.entity.h(GenericAttributes.x).b());
            this.entity.C(this.entity.bP);
            if (this.entity instanceof EntitySlime && this.boj-- <= 0) {
               this.boj = new Random().nextInt(20) + 10;
               if (((EntitySlime)this.entity).gI()) {
                  this.boj /= 3;
               }

               ((EntitySlime)this.entity).L().a();
            } else {
               BlockPosition var14 = this.entity.dK();
               IBlockData var12 = this.entity.ao().a_(var14);
               VoxelShape var13 = var12.g(this.entity.ao(), var14);
               if (var5 >= this.entity.eg() && var9 < Math.max(1.0F, this.entity.dF())
                  || !var13.c() && this.entity.dR() < var13.c(EnumAxis.b) + var14.v() && !var12.a(TagsBlock.o) && !var12.a(TagsBlock.S)) {
                  lc.setShouldJump(this.entity.getBukkitEntity());
               }
            }
         }
      }
   }
}
