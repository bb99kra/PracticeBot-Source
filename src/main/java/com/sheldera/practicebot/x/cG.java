package com.sheldera.practicebot.x;

import java.util.Arrays;

public class cG {
   private long w;
   private long[] u;
   private Object value;

   public cG(long var1, long[] var3, Object var4) {
      this.w = var1;
      this.u = var3;
      this.value = var4;
   }

   public cG() {
   }

   public long an() {
      return this.w;
   }

   public long[] af() {
      return this.u;
   }

   public Object ag() {
      return this.value;
   }

   public void b(long var1, long[] var3, Object var4) {
      this.w = var1;
      this.u = var3;
      this.value = var4;
   }

   @Override
   public String toString() {
      return (this.u == null ? null : Arrays.toString(this.u)) + "->" + this.value;
   }

   public void c(Object var1) {
      this.value = var1;
   }
}
