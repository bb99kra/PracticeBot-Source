package com.sheldera.practicebot.x;

import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;
import java.util.function.IntFunction;

public class P<T> {
   private final T[] ev = (T[])(new Object[0]);
   private final int ew;
   private final int ex;
   private T[][][] dU;
   private int[] cL;
   private final IntFunction<T[]> ey;

   public static <T> P<T> aX() {
      return new P<>(aq.k0, aq.k1, (IntFunction<T[]>)(var0 -> new Object[var0]));
   }

   public static <T> P<T> a(IntFunction<T[]> var0) {
      return new P<>(aq.k0, aq.k1, var0);
   }

   private P(int var1, int var2, IntFunction<T[]> var3) {
      this.ey = var3;
      this.ew = aq.j1 ? var1 : 0;
      this.ex = aq.j1 ? var2 : 0;
      this.dU = (T[][][])(new Object[var1 + 1][var2][]);
      this.cL = new int[var1 + 1];
   }

   public T[] an(int var1) {
      if (var1 == 0) {
         return this.ev;
      } else if (var1 > this.ew) {
         return (T[])((Object[])this.ey.apply(var1));
      } else {
         int var2 = this.cL[var1];
         if (var2 > 0) {
            this.cL[var1]--;
            Object[] var3 = this.dU[var1][var2 - 1];
            this.dU[var1][var2 - 1] = null;
            return (T[])var3;
         } else {
            return (T[])((Object[])this.ey.apply(var1));
         }
      }
   }

   public void b(T[] var1) {
      int var2 = var1.length;
      if (var2 != 0 && var2 <= this.ew) {
         int var3 = this.cL[var2];
         if (var3 < this.ex) {
            Arrays.fill(var1, null);
            this.dU[var2][var3] = (T[])var1;
            this.cL[var2]++;
         }
      }
   }

   public int s(int var1) {
      int var2 = var1 + aq.j0;
      int var3 = aq.i0 * 2;
      return var2 / var3 * var3;
   }

   public T[] a(T[] var1, int var2) {
      Object[] var3 = this.am(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.b((T[])var1);
      return (T[])var3;
   }

   public T[] b(T[] var1, int var2) {
      Object[] var3 = this.an(var2);
      System.arraycopy(var1, 0, var3, 0, var1.length);
      this.b((T[])var1);
      return (T[])var3;
   }

   public T[] am(int var1) {
      return this.an(this.s(var1));
   }

   public T[] a(T[] var1, T[] var2) {
      if (var1 != null) {
         this.b((T[])var1);
      }

      return (T[])var2;
   }

   public void c(T[] var1) {
      if (var1 != null) {
         this.b((T[])var1);
      }
   }

   public T[] a(T[] var1) {
      Object[] var2 = this.am(var1.length);
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return (T[])var2;
   }

   public T[] a(T[] var1, int var2, int var3) {
      Object[] var4 = var1;
      if (var3 > var1.length) {
         var4 = this.am(var3);
         this.b((T[])var1, 0, (T[])var4, 0, var2);
      }

      this.b((T[])var1, var2, (T[])var4, var2 + 1, var3 - 1 - var2);
      return (T[])var4;
   }

   public T[] b(T[] var1, int var2, int var3) {
      int var4 = this.s(var3);
      Object[] var5 = var1;
      if (var4 < var1.length) {
         var5 = this.an(var4);
         this.a((T[])var1, 0, (T[])var5, 0, var2);
      }

      this.a((T[])var1, var2 + 1, (T[])var5, var2, var3 - var2);
      return (T[])var5;
   }

   private void a(T[] var1, int var2, T[] var3, int var4, int var5) {
      if (var5 >= 7) {
         System.arraycopy(var1, var2, var3, var4, var5);
      } else {
         for (int var6 = 0; var6 < var5; var6++) {
            var3[var4 + var6] = var1[var2 + var6];
         }
      }
   }

   private void b(T[] var1, int var2, T[] var3, int var4, int var5) {
      if (var5 >= 7) {
         System.arraycopy(var1, var2, var3, var4, var5);
      } else {
         for (int var6 = var5 - 1; var6 >= 0; var6--) {
            var3[var4 + var6] = var1[var2 + var6];
         }
      }
   }

   public void a(T[] var1, ObjectOutput var2) {
      var2.writeInt(var1.length);

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2.writeObject(var1[var3]);
      }
   }

   public T[] a(ObjectInput var1) {
      int var2 = var1.readInt();
      Object[] var3 = this.an(var2);

      try {
         for (int var4 = 0; var4 < var2; var4++) {
            var3[var4] = var1.readObject();
         }

         return (T[])var3;
      } catch (ClassNotFoundException var5) {
         throw new IllegalStateException(var5);
      }
   }
}
