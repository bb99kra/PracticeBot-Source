package com.sheldera.practicebot.x;

import java.util.Arrays;

public class g<T> {
   private long w;
   private long[] u;
   private T value;

   public g(long var1, long[] var3, T var4) {
      this.w = var1;
      this.u = var3;
      this.value = (T)var4;
   }

   public g(g<T> var1) {
      this.w = var1.an();
      this.u = Arrays.copyOf(var1.af(), var1.af().length);
      this.value = (T)var1.ag();
   }

   public long an() {
      return this.w;
   }

   public long[] af() {
      return this.u;
   }

   public T ag() {
      return this.value;
   }

   protected void b(long var1, long[] var3, T var4) {
      this.w = var1;
      this.u = var3;
      this.value = (T)var4;
   }

   public void c(T var1) {
      this.value = (T)var1;
   }

   @Override
   public String toString() {
      return Long.toString(this.w);
   }

   public long ao() {
      return this.an();
   }

   public T value() {
      return this.ag();
   }

   public void e(long var1) {
      this.w = var1;
   }
}
