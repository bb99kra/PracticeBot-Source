package com.sheldera.nexusnpc.api.util;

import org.bukkit.Location;

public class BoundingBox {
   public final double aIo;
   public final double aIp;
   public final double aIq;
   public final double aIr;
   public final double aIs;
   public final double aIt;
   public static final BoundingBox aIu = new BoundingBox(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   public static final BoundingBox aIv = new BoundingBox(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);

   public BoundingBox(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.aIr = var1;
      this.aIs = var3;
      this.aIt = var5;
      this.aIo = var7;
      this.aIp = var9;
      this.aIq = var11;
   }

   public BoundingBox y(int var1, int var2, int var3) {
      return new BoundingBox(this.aIr + var1, this.aIs + var2, this.aIt + var3, this.aIo + var1, this.aIp + var2, this.aIq + var3);
   }

   public BoundingBox j(Location var1) {
      return new BoundingBox(
         this.aIr + var1.getX(), this.aIs + var1.getY(), this.aIt + var1.getZ(), this.aIo + var1.getX(), this.aIp + var1.getY(), this.aIq + var1.getZ()
      );
   }

   public BoundingBox og() {
      return new BoundingBox(this.aIr, this.aIs, this.aIt, this.aIo, this.aIp, this.aIq);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         BoundingBox var2 = (BoundingBox)var1;
         return Double.doubleToLongBits(this.aIo) != Double.doubleToLongBits(var2.aIo)
               || Double.doubleToLongBits(this.aIp) != Double.doubleToLongBits(var2.aIp)
               || Double.doubleToLongBits(this.aIq) != Double.doubleToLongBits(var2.aIq)
               || Double.doubleToLongBits(this.aIr) != Double.doubleToLongBits(var2.aIr)
            ? false
            : Double.doubleToLongBits(this.aIs) == Double.doubleToLongBits(var2.aIs) && Double.doubleToLongBits(this.aIt) == Double.doubleToLongBits(var2.aIt);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      byte var1 = 31;
      int var2 = 1;
      long var3 = Double.doubleToLongBits(this.aIo);
      var2 = 31 + (int)(var3 ^ var3 >>> 32);
      var3 = Double.doubleToLongBits(this.aIp);
      var2 = 31 * var2 + (int)(var3 ^ var3 >>> 32);
      var3 = Double.doubleToLongBits(this.aIq);
      var2 = 31 * var2 + (int)(var3 ^ var3 >>> 32);
      var3 = Double.doubleToLongBits(this.aIr);
      var2 = 31 * var2 + (int)(var3 ^ var3 >>> 32);
      var3 = Double.doubleToLongBits(this.aIs);
      var2 = 31 * var2 + (int)(var3 ^ var3 >>> 32);
      var3 = Double.doubleToLongBits(this.aIt);
      return 31 * var2 + (int)(var3 ^ var3 >>> 32);
   }

   public BoundingBox q(double var1) {
      return new BoundingBox(this.aIr * var1, this.aIs * var1, this.aIt * var1, this.aIo * var1, this.aIp * var1, this.aIq * var1);
   }

   public BoundingBox c(double var1, double var3, double var5) {
      return new BoundingBox(this.aIr * var1, this.aIs * var3, this.aIt * var5, this.aIo * var1, this.aIp * var3, this.aIq * var5);
   }

   public org.bukkit.util.BoundingBox oh() {
      return new org.bukkit.util.BoundingBox(this.aIr, this.aIs, this.aIt, this.aIo, this.aIp, this.aIq);
   }

   public EntityDim oi() {
      return new EntityDim(Math.abs(this.aIo - this.aIr) * 2.0, Math.abs(this.aIp - this.aIs));
   }

   @Override
   public String toString() {
      return aIw + this.aIr + aIx + this.aIs + aIx + this.aIt + aIx + this.aIo + aIx + this.aIp + aIx + this.aIq + aIy;
   }

   public static BoundingBox a(org.bukkit.util.BoundingBox var0) {
      return new BoundingBox(var0.getMinX(), var0.getMinY(), var0.getMinZ(), var0.getMaxX(), var0.getMaxY(), var0.getMaxZ());
   }
}
