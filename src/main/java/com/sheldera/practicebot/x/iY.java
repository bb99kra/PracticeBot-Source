package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.core.trait.RotationTrait;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class iY {
   final iX bpA;
   private volatile int t;
   private Supplier<Float> bpB;
   private Supplier<Float> bpC;

   public iY(RotationTrait var1, iX var2) {
      this.bpD = var1;
      this.t = -1;
      this.bpB = () -> 0.0F;
      this.bpC = this.bpB;
      this.bpA = var2;
   }

   public float qG() {
      return this.bpB.get();
   }

   public float qH() {
      switch (RotationTrait.access$000(this.bpD).jw().getType()) {
         case PHANTOM:
            return lp.o(this.bpC.get() + 45.0F);
         case ENDER_DRAGON:
            return lp.o(this.bpC.get() - 180.0F);
         default:
            return this.bpC.get();
      }
   }

   public boolean isActive() {
      return this.bpA.boG || this.t >= 0;
   }

   public void clear() {
      this.t = -1;
   }

   public void l(Entity var1) {
      this.n(var1 instanceof LivingEntity ? ((LivingEntity)var1).getEyeLocation() : var1.getLocation());
   }

   public void n(Location var1) {
      this.t = 0;
      this.bpB = this.bpA.lockPitch ? this.bpD.getEyeLocation()::getPitch : () -> {
         Location var2 = this.bpD.getEyeLocation();
         double var3 = var1.getX() - var2.getX();
         double var5 = var1.getY() - var2.getY();
         double var7 = var1.getZ() - var2.getZ();
         double var9 = Math.sqrt((float)(var3 * var3 + var7 * var7));
         return (float)(-Math.toDegrees(Math.atan2(var5, var9)));
      };
      this.bpC = () -> {
         Location var2 = this.bpD.getEyeLocation();
         return (float)Math.toDegrees(Math.atan2(var1.getZ() - var2.getZ(), var1.getX() - var2.getX())) - 90.0F;
      };
   }

   public void a(float var1, float var2) {
      this.t = 0;
      this.bpC = () -> var1;
      this.bpB = this.bpA.lockPitch ? this.bpD.getEyeLocation()::getPitch : () -> var2;
   }

   public void a(iZ var1) {
      if (this.isActive()) {
         var1.bpE = this.bpA.immediate ? this.qH() : lp.o(this.bpA.a(this.t, var1.bpE, this.qH()));
         if (!this.bpA.headOnly) {
            float var2 = lp.o(var1.bpE - 20.0F);
            float var3 = lp.o(var1.bpE + 20.0F);
            if (var3 < 0.0F && var2 > 0.0F) {
               float var4 = var3;
               var3 = var2;
               var2 = var4;
            }

            boolean var6 = false;
            float var5 = lp.o(var1.bodyYaw);
            if (var3 > 0.0F && var2 < 0.0F) {
               var6 = var5 >= var3 || var5 <= var2;
            } else {
               var6 = var5 >= var2 && var5 <= var3;
            }

            if (!var6) {
               var1.bodyYaw = Math.abs(var5 - var2) > Math.abs(var5 - var3) ? var3 : var2;
            }
         }

         var1.pitch = this.bpA.immediate ? this.qG() : this.bpA.b(this.t, var1.pitch, this.qG());
         this.t++;
         if (this.bpA.linkedBody) {
            var1.bodyYaw = var1.bpE;
         }

         if (Math.abs(var1.pitch - this.qG()) + Math.abs(var1.bpE - this.qH()) < 0.1) {
            this.t = -1;
            if (!this.bpA.headOnly) {
               var1.bodyYaw = var1.bpE;
            }
         }

         var1.j(this.bpA.filter);
      }
   }
}
