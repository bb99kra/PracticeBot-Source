package com.sheldera.practicebot.x;

import java.util.Arrays;

public class t<T> {
   private long[] r;
   private T value;
   private Object ao;

   public t(long[] var1, T var2) {
      this.r = var1;
      this.value = (T)var2;
   }

   public t(t<T> var1) {
      this.r = Arrays.copyOf(var1.ae(), var1.ae().length);
      this.value = (T)var1.ag();
   }

   public long[] ae() {
      return this.r;
   }

   public T ag() {
      return this.value == aq.h0 ? null : this.value;
   }

   protected T ay() {
      return this.value;
   }

   protected void b(long[] var1, T var2) {
      this.r = var1;
      this.value = (T)var2;
   }

   public void h(long[] var1) {
      this.r = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof t)) {
         return false;
      } else {
         t var2 = (t)var1;
         if (!Arrays.equals(this.r, var2.r)) {
            return false;
         } else {
            return this.value != null ? this.value.equals(var2.value) : var2.value == null;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.r != null ? Arrays.hashCode(this.r) : 0;
      return 31 * var1 + (this.value != null ? this.value.hashCode() : 0);
   }

   public void c(T var1) {
      this.value = (T)var1;
   }

   public void h(T var1) {
      this.value = (T)var1;
      this.ao = null;
   }

   public void i(Object var1) {
      this.value = null;
      this.ao = var1;
   }

   @Override
   public String toString() {
      return Arrays.toString(this.r);
   }

   public Object az() {
      return this.ao;
   }

   public boolean ba() {
      return this.ao != null;
   }
}
