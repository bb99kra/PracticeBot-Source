package com.sheldera.practicebot.x;

import java.util.Arrays;

public class ds {
   private long[] r;
   private long[] u;
   private Object value;

   public ds(long[] var1, long[] var2, Object var3) {
      this.r = var1;
      this.u = var2;
      this.value = var3;
   }

   public long[] ae() {
      return this.r;
   }

   public long[] af() {
      return this.u;
   }

   public Object ag() {
      return this.value;
   }

   public void a(long[] var1, long[] var2, Object var3) {
      this.r = var1;
      this.u = var2;
      this.value = var3;
   }

   @Override
   public String toString() {
      return (this.u == null ? null : Arrays.toString(this.u)) + "->" + this.value;
   }

   public void c(Object var1) {
      this.value = var1;
   }
}
