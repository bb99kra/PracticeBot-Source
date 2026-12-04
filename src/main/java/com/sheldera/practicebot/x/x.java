package com.sheldera.practicebot.x;

import java.util.Arrays;

public class x<T> {
   private double[] au;
   private T value;

   public x(double[] var1, T var2) {
      this.au = var1;
      this.value = (T)var2;
   }

   public x(x<T> var1) {
      this.au = Arrays.copyOf(var1.bc(), var1.bc().length);
      this.value = (T)var1.ag();
   }

   public double[] bc() {
      return this.au;
   }

   public T ag() {
      return this.value;
   }

   protected void a(double[] var1, T var2) {
      this.au = var1;
      this.value = (T)var2;
   }

   protected void a(double[] var1) {
      this.au = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof x)) {
         return false;
      } else {
         x var2 = (x)var1;
         if (!Arrays.equals(this.au, var2.au)) {
            return false;
         } else {
            return this.value != null ? this.value.equals(var2.value) : var2.value == null;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.au != null ? Arrays.hashCode(this.au) : 0;
      return 31 * var1 + (this.value != null ? this.value.hashCode() : 0);
   }

   public void c(T var1) {
      this.value = (T)var1;
   }

   @Override
   public String toString() {
      return Arrays.toString(this.au) + " -> " + this.value;
   }
}
