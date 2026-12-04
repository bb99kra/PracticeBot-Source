package com.sheldera.practicebot.x;

import java.util.Arrays;

public class d<T> {
   private long[] r;
   private long[] u;
   private T value;

   public d(long[] var1, long[] var2, T var3) {
      this.r = var1;
      this.u = var2;
      this.value = (T)var3;
   }

   public d(d<T> var1) {
      this.r = var1.ae();
      this.u = Arrays.copyOf(var1.af(), var1.af().length);
      this.value = (T)var1.ag();
   }

   public long[] ae() {
      return this.r;
   }

   public long[] af() {
      return this.u;
   }

   public T ag() {
      return this.value;
   }

   protected void a(long[] var1, long[] var2, T var3) {
      this.r = var1;
      this.u = var2;
      this.value = (T)var3;
   }

   public void c(T var1) {
      this.value = (T)var1;
   }

   @Override
   public String toString() {
      return Arrays.toString(this.r);
   }

   public long[] ah() {
      return this.ae();
   }

   public T value() {
      return this.ag();
   }

   public void g(long[] var1) {
      this.r = var1;
   }
}
