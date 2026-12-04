package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.function.Supplier;

public class w1<T> implements w0<T> {
   private static final int dy = 16;
   private final x0<T> dz;
   Supplier<T> ds;
   private T[] dn;
   private int size = 0;

   private w1(int var1, x0<T> var2, Supplier<T> var3) {
      this.dn = (T[])(new Object[var1]);
      this.dz = var2;
      this.ds = var3;
   }

   public static <T extends Comparable<T>> w1<T> b(Supplier<T> var0) {
      return new w1<>(16, new x1<>(Comparable::compareTo), var0);
   }

   public static <T> w1<T> a(Comparator<T> var0, Supplier<T> var1) {
      return new w1<>(16, new x1<>(var0), var1);
   }

   public static <T> w1<T> a(x0<T> var0, Supplier<T> var1) {
      return new w1<>(16, var0, var1);
   }

   private static boolean ad(int var0) {
      return (Integer.numberOfLeadingZeros(var0) & 1) != 0;
   }

   private boolean y(int var1) {
      return var1 * 2 <= this.size;
   }

   private boolean c(int var1, int var2) {
      return var1 >> 2 == var2;
   }

   private void b(int var1, int var2) {
      Object var3 = this.dn[var1];
      this.dn[var1] = this.dn[var2];
      this.dn[var2] = (T)var3;
   }

   private int z(int var1) {
      return var1 >> 1;
   }

   private boolean ae(int var1) {
      return var1 >> 2 > 0;
   }

   private int af(int var1) {
      return var1 >> 2;
   }

   private int ag(int var1) {
      int var2 = this.S();
      int var3 = var1 * 4;
      int var4 = var1 * 2;
      if (var3 >= var2) {
         if (var4 + 1 < var2) {
            return this.dz.less(this.dn[var4], this.dn[var4 + 1]) ? var4 : var4 + 1;
         } else {
            return var4;
         }
      } else {
         int var5;
         int var6;
         if (var3 + 1 < var2) {
            var5 = var3 + (this.dz.less(this.dn[var3], this.dn[var3 + 1]) ? 0 : 1);
            var3 += 2;
            if (var3 + 1 < var2) {
               var6 = this.dz.less(this.dn[var3], this.dn[var3 + 1]) ? var3 : var3 + 1;
            } else {
               var6 = var3 < var2 ? var3 : var1 * 2 + 1;
            }
         } else {
            var5 = var3;
            var3 += 2;
            var6 = var3 < var2 ? var3 : var1 * 2 + 1;
         }

         return this.dz.less(this.dn[var5], this.dn[var6]) ? var5 : var6;
      }
   }

   private int ah(int var1) {
      int var2 = this.S();
      int var3 = var1 * 4;
      int var4 = var1 * 2;
      if (var3 >= var2) {
         if (var4 + 1 < var2) {
            return this.dz.less(this.dn[var4], this.dn[var4 + 1]) ? var4 + 1 : var4;
         } else {
            return var4;
         }
      } else {
         int var5;
         int var6;
         if (var3 + 1 < var2) {
            var5 = var3 + (this.dz.less(this.dn[var3], this.dn[var3 + 1]) ? 1 : 0);
            var3 += 2;
            if (var3 + 1 < var2) {
               var6 = this.dz.less(this.dn[var3], this.dn[var3 + 1]) ? var3 + 1 : var3;
            } else {
               var6 = var3 < var2 ? var3 : var1 * 2 + 1;
            }
         } else {
            var5 = var3;
            var3 += 2;
            var6 = var3 < var2 ? var3 : var1 * 2 + 1;
         }

         return this.dz.less(this.dn[var5], this.dn[var6]) ? var6 : var5;
      }
   }

   private void ac(int var1) {
      while (this.y(var1)) {
         int var2 = var1;
         if (ad(var1)) {
            var1 = this.ag(var1);
            if (this.dz.less(this.dn[var1], this.dn[var2])) {
               this.b(var1, var2);
               if (this.c(var1, var2)) {
                  if (!this.dz.less(this.dn[var1], this.dn[this.z(var1)])) {
                     this.b(var1, this.z(var1));
                  }
                  continue;
               }

               return;
            }

            return;
         } else {
            var1 = this.ah(var1);
            if (!this.dz.less(this.dn[var1], this.dn[var2])) {
               this.b(var1, var2);
               if (this.c(var1, var2)) {
                  if (this.dz.less(this.dn[var1], this.dn[this.z(var1)])) {
                     this.b(var1, this.z(var1));
                  }
                  continue;
               }

               return;
            }

            return;
         }
      }
   }

   private void ai(int var1) {
      if (ad(var1)) {
         if (!this.dz.less(this.dn[var1], this.dn[this.z(var1)])) {
            this.b(var1, this.z(var1));
            this.ak(this.z(var1));
         } else {
            this.aj(var1);
         }
      } else if (this.dz.less(this.dn[var1], this.dn[this.z(var1)])) {
         this.b(var1, this.z(var1));
         this.aj(this.z(var1));
      } else {
         this.ak(var1);
      }
   }

   private void aj(int var1) {
      while (this.ae(var1) && this.dz.less(this.dn[var1], this.dn[this.af(var1)])) {
         this.b(var1, this.af(var1));
         var1 = this.af(var1);
      }
   }

   private void ak(int var1) {
      while (this.ae(var1) && !this.dz.less(this.dn[var1], this.dn[this.af(var1)])) {
         this.b(var1, this.af(var1));
         var1 = this.af(var1);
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
         this.ai(this.size);
      }
   }

   @Override
   public T X() {
      Object var1 = this.dn[this.S()];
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
   public void Z() {
      if (this.size == 0) {
         throw new NoSuchElementException();
      } else if (this.size <= 2) {
         this.size--;
      } else {
         int var1 = this.dz.less(this.dn[2], this.dn[3]) ? 3 : 2;
         if (this.size == 3) {
            this.size--;
            if (var1 == 2) {
               this.b(2, 3);
            }
         } else {
            int var2 = this.S();
            this.b(var1, var2 - 1);
            this.size--;
            this.ac(var1);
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
   public T aA() {
      if (this.size < 1) {
         throw new NoSuchElementException();
      } else if (this.size == 1) {
         return this.dn[1];
      } else if (this.size == 2) {
         return this.dn[2];
      } else {
         return this.dz.less(this.dn[2], this.dn[3]) ? this.dn[3] : this.dn[2];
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
