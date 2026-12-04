package com.sheldera.nexusnpc.api.util;

import java.util.Objects;
import org.bukkit.entity.Entity;

public class EntityDim {
   public final float height;
   public final float width;

   public EntityDim(double var1, double var3) {
      this((float)var1, (float)var3);
   }

   public EntityDim(float var1, float var2) {
      this.width = var1;
      this.height = var2;
   }

   public EntityDim oq() {
      return new EntityDim(this.width, this.height);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         EntityDim var2 = (EntityDim)var1;
         return Double.doubleToLongBits(this.height) == Double.doubleToLongBits(var2.height)
            && Double.doubleToLongBits(this.width) == Double.doubleToLongBits(var2.width);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.height, this.width);
   }

   public EntityDim j(float var1) {
      return new EntityDim(this.width * var1, this.height * var1);
   }

   @Override
   public String toString() {
      return aIA + this.height + aIB + this.width + aIC;
   }

   public static EntityDim a(BoundingBox var0) {
      return new EntityDim(var0.aIo - var0.aIr, var0.aIp - var0.aIs);
   }

   public static EntityDim g(Entity var0) {
      return new EntityDim(var0.getWidth(), var0.getHeight());
   }
}
