package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Supplier;

public class jQ {
   private final Runnable btD;
   private final Supplier<Boolean> btE;
   private final Runnable btF;

   public jQ(Supplier<Boolean> var1, Runnable var2, Runnable var3) {
      this.btE = var1;
      this.btD = var2;
      this.btF = var3;
   }

   public boolean rx() {
      return this.btE.get();
   }

   public void ry() {
      this.btF.run();
   }

   public void run() {
      this.btD.run();
   }

   public static jQ g(Collection<jQ> var0) {
      return var0.isEmpty()
         ? rA()
         : a(() -> var0.stream().allMatch(var0xx -> var0xx == null || var0xx.rx()), () -> var0.forEach(jQ::run), () -> var0.forEach(jQ::ry));
   }

   public static jQ a(jQ... var0) {
      return g(Arrays.asList(var0));
   }

   public static jQ a(Supplier<Boolean> var0, Runnable var1, Runnable var2) {
      return new jQ(var0, var1, var2);
   }

   public static jQ rz() {
      return a(() -> false, () -> {}, () -> {});
   }

   public static jQ rA() {
      return a(() -> true, () -> {}, () -> {});
   }
}
