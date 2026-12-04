package com.sheldera.practicebot.x;

import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.lang.reflect.Array;

public class E {
   private static final Object[] dQ = new Object[0];
   private static final F dR = new F(aq.k0, aq.k1);

   private E() {
   }

   public static int s(int var0) {
      int var1 = var0 + aq.j0;
      int var2 = aq.i0 * 2;
      return var1 / var2 * var2;
   }

   public static <T> T[] a(T[] var0, int var1) {
      Object[] var2 = am(var1);
      System.arraycopy(var0, 0, var2, 0, var0.length);
      dR.b(var0);
      return (T[])var2;
   }

   public static <T> T[] b(T[] var0, int var1) {
      Object[] var2 = dR.an(var1);
      System.arraycopy(var0, 0, var2, 0, var0.length);
      dR.b(var0);
      return (T[])var2;
   }

   public static <T> T[] am(int var0) {
      return (T[])dR.an(s(var0));
   }

   public static <T> T[] c(T[] var0, int var1) {
      return (T[])(d(var0, var1) ? var0 : a(var0, var1));
   }

   public static <T> T[] a(T[] var0, T[] var1) {
      if (var0 != null) {
         dR.b(var0);
      }

      return (T[])var1;
   }

   public static <T> T[] a(T[] var0) {
      Object[] var1 = am(var0.length);
      System.arraycopy(var0, 0, var1, 0, var0.length);
      return (T[])var1;
   }

   private static <T> boolean d(T[] var0, int var1) {
      return var0.length >= var1;
   }

   public static <T> T[] e(T[] var0, int var1) {
      int var2 = s(var1);
      if (var0.length == var2) {
         return (T[])var0;
      } else {
         Object[] var3 = dR.an(var2);
         System.arraycopy(var0, 0, var3, 0, var2);
         dR.b(var0);
         return (T[])var3;
      }
   }

   public static <T> void a(T[] var0, int var1, T var2) {
      b(var0, var1, var0, var1 + 1, var0.length - var1 - 1);
      var0[var1] = var2;
   }

   public static <T> T[] a(T[] var0, int var1, int var2) {
      Object[] var3 = var0;
      if (var2 > var0.length) {
         var3 = am(var2);
         b(var0, 0, var3, 0, var1);
      }

      b(var0, var1, var3, var1 + 1, var2 - 1 - var1);
      return (T[])var3;
   }

   public static <T> void f(T[] var0, int var1) {
      if (var1 < var0.length - 1) {
         a(var0, var1 + 1, var0, var1, var0.length - var1 - 1);
      }
   }

   public static <T> T[] b(T[] var0, int var1, int var2) {
      int var3 = s(var2);
      Object[] var4 = var0;
      if (var3 < var0.length) {
         var4 = dR.an(var3);
         a(var0, 0, var4, 0, var1);
      }

      a(var0, var1 + 1, var4, var1, var2 - var1);
      return (T[])var4;
   }

   private static <T> void a(T[] var0, int var1, T[] var2, int var3, int var4) {
      if (var4 >= 7) {
         System.arraycopy(var0, var1, var2, var3, var4);
      } else {
         for (int var5 = 0; var5 < var4; var5++) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      }
   }

   private static <T> void b(T[] var0, int var1, T[] var2, int var3, int var4) {
      if (var4 >= 7) {
         System.arraycopy(var0, var1, var2, var3, var4);
      } else {
         for (int var5 = var4 - 1; var5 >= 0; var5--) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      }
   }

   public static <T> void a(T[] var0, ObjectOutput var1) {
      var1.writeInt(var0.length);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.writeObject(var0[var2]);
      }
   }

   public static <T> T[] a(ObjectInput var0) {
      int var1 = var0.readInt();
      Object[] var2 = dR.an(var1);

      try {
         for (int var3 = 0; var3 < var1; var3++) {
            var2[var3] = var0.readObject();
         }

         return (T[])var2;
      } catch (ClassNotFoundException var4) {
         throw new IllegalStateException(var4);
      }
   }

   public static <T> T[] a(Class<T> var0, int var1) {
      return (T[])((Object[])Array.newInstance(var0, var1));
   }
}
