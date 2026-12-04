package com.sheldera.practicebot.x;

import java.util.Arrays;

public class bi<T> {
   private final long[] T;
   private final long[] V;
   private T value;

   public bi(long[] var1, long[] var2, T var3) {
      this.T = var1;
      this.V = var2;
      this.value = (T)var3;
   }

   public bi(bi<T> var1) {
      this.T = Arrays.copyOf(var1.T, var1.T.length);
      this.V = Arrays.copyOf(var1.V, var1.V.length);
      this.value = var1.value;
   }

   public T value() {
      return this.value;
   }

   public long[] r0() {
      return this.T;
   }

   public long[] r1() {
      return this.V;
   }

   public void c(T var1) {
      this.value = (T)var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof bi)) {
         return false;
      } else {
         bi var2 = (bi)var1;
         return Arrays.equals(this.T, var2.T) && Arrays.equals(this.V, var2.V);
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.T) ^ Arrays.hashCode(this.V);
   }

   @Override
   public String toString() {
      return "{" + Arrays.toString(this.T) + "," + Arrays.toString(this.V) + "} => " + this.value;
   }
}
