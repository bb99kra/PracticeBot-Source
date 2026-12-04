package com.sheldera.practicebot.x;

import java.util.function.Supplier;

public class Q<T> {
   public static int ez = aq.h1;
   private final T[] eA;
   private int eB;
   private final Supplier<T> eC;

   private Q(int var1, Supplier<T> var2) {
      this.eC = var2 != null ? var2 : () -> null;
      int var3 = aq.j1 ? var1 : 0;
      this.eA = (T[])(new Object[var3]);
   }

   public static <T> Q<T> c(Supplier<T> var0) {
      return new Q<>(ez, var0);
   }

   public static <T> Q<T> a(int var0, Supplier<T> var1) {
      return new Q<>(var0, var1);
   }

   public T get() {
      return this.eB > 0 ? this.eA[--this.eB] : this.eC.get();
   }

   public void p(T var1) {
      if (this.eB < this.eA.length) {
         this.eA[this.eB++] = (T)var1;
      }
   }
}
