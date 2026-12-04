package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

public class s1<T> implements s0<T> {
   private static final int dq = 16;
   private final t0<T> dr;
   Supplier<T> ds;
   private T[] dn;
   private int size = 0;

   private s1(int var1, t0<T> var2, Supplier<T> var3) {
      this.dn = (T[])(new Object[var1]);
      this.dr = var2;
      this.ds = var3;
   }

   public static <T extends Comparable<T>> s1<T> a(Supplier<T> var0) {
      return new s1<>(16, new t1<>(Comparable::compareTo), var0);
   }

   public static <T> s1<T> a(t0<T> var0, Supplier<T> var1) {
      return new s1<>(16, var0, var1);
   }

   private boolean y(int var1) {
      return var1 * 2 <= this.size;
   }

   private void b(int var1, int var2) {
      Object var3 = this.dn[var1];
      this.dn[var1] = this.dn[var2];
      this.dn[var2] = (T)var3;
   }

   private int z(int var1) {
      return var1 >> 1;
   }

   private boolean aa(int var1) {
      return var1 >> 1 > 0;
   }

   private int ab(int var1) {
      int var2 = this.S();
      int var3 = var1 * 2;
      return var3 + 1 < var2 ? var3 + (this.dr.less(this.dn[var3], this.dn[var3 + 1]) ? 0 : 1) : var3;
   }

   private void ac(int var1) {
      while (this.y(var1)) {
         int var2 = var1;
         var1 = this.ab(var1);
         if (!this.dr.less(this.dn[var1], this.dn[var2])) {
            return;
         }

         this.b(var1, var2);
      }
   }

   private void a(int var1, T var2) {
      this.b(var1, (T)var2);
   }

   private void b(int var1, T var2) {
      while (this.aa(var1) && this.dr.less((T)var2, this.dn[this.z(var1)])) {
         this.b(var1, this.z(var1));
         var1 = this.z(var1);
      }
   }

   private int S() {
      return this.size + 1;
   }

   @Override
   public void n(T var1) {
      if (this.size == 0) {
         this.dn[1] = (T)var1;
         this.size++;
      } else {
         if (this.size + 2 >= this.dn.length) {
            this.dn = (T[])Arrays.copyOf(this.dn, this.dn.length * 2);
         }

         this.size++;
         this.dn[this.size] = (T)var1;
         this.a(this.size, (T)var1);
      }
   }

   @Override
   public T X() {
      Object var1 = this.dn[this.S()];
      this.dn[this.S()] = null;
      return (T)(var1 != null ? var1 : this.ds.get());
   }

   @Override
   public void T() {
      if (this.size == 0) {
         throw new NoSuchElementException();
      } else {
         this.size--;
         if (this.size != 0) {
            this.b(1, this.S());
            this.ac(1);
         }
      }
   }

   @Override
   public T V() {
      if (this.size < 1) {
         throw new NoSuchElementException();
      } else {
         return this.dn[1];
      }
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public boolean isEmpty() {
      return this.size == 0;
   }

   public String G() {
      K var1 = new K();
      byte var2 = 2;

      for (int var3 = 1; var3 <= this.size; var3++) {
         if (var3 % var2 == 0) {
            var1.aT();
            var2 *= 2;
         }

         var1.b(this.dn[var3] + "   ");
      }

      var1.aT();
      return var1.toString();
   }

   @Override
   public void clear() {
      this.size = 0;
   }
}
