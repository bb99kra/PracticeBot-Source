package com.sheldera.practicebot.x;

import java.io.ObjectInput;
import java.io.ObjectOutput;

public class G {
   private static final byte[] dV = new byte[0];
   private static final H dW = new H(aq.k0, aq.k1);

   private G() {
   }

   private static int s(int var0) {
      return var0 + 7 & -8;
   }

   public static byte[] ao(int var0) {
      return dW.ap(s(var0));
   }

   public static byte[] a(byte[] var0, byte[] var1) {
      if (var0 != null) {
         dW.c(var0);
      }

      return var1;
   }

   public static byte[] b(byte[] var0) {
      byte[] var1 = ao(var0.length);
      f(var0, 0, var1, 0, var0.length);
      return var1;
   }

   public static byte[] d(byte[] var0, int var1, int var2) {
      byte[] var3 = var0;
      if (var2 > var0.length) {
         var3 = ao(var2);
         d(var0, 0, var3, 0, var1);
      }

      d(var0, var1, var3, var1 + 1, var2 - 1 - var1);
      return var3;
   }

   public static byte[] e(byte[] var0, int var1, int var2) {
      int var3 = s(var2);
      byte[] var4 = var0;
      if (var3 < var0.length) {
         var4 = dW.ap(var3);
         c(var0, 0, var4, 0, var1);
      }

      if (var1 < var0.length - 1) {
         c(var0, var1 + 1, var4, var1, var2 - var1);
      }

      return var4;
   }

   private static void c(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var4 >= 7) {
         System.arraycopy(var0, var1, var2, var3, var4);
      } else {
         for (int var5 = 0; var5 < var4; var5++) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      }
   }

   private static void d(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var4 >= 7) {
         System.arraycopy(var0, var1, var2, var3, var4);
      } else {
         for (int var5 = var4 - 1; var5 >= 0; var5--) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      }
   }

   public static void a(byte[] var0, byte[] var1, int var2) {
      f(var0, 0, var1, var2, var0.length);
   }

   public static void e(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      f(var0, var1, var2, var3, var4);
   }

   public static void a(byte[] var0, int var1, byte[] var2) {
      f(var0, var1, var2, 0, var2.length);
   }

   public static byte[] b(byte[] var0, byte[] var1, int var2) {
      byte[] var3 = ao(var0.length + var1.length);
      f(var0, 0, var3, 0, var2);
      f(var1, 0, var3, var2, var1.length);
      f(var0, var2, var3, var2 + var1.length, var0.length - var2);
      dW.c(var0);
      return var3;
   }

   public static byte[] f(byte[] var0, int var1, int var2) {
      byte[] var3 = ao(var0.length - var2);
      f(var0, 0, var3, 0, var1);
      f(var0, var1 + var2, var3, var1, var3.length - var1);
      dW.c(var0);
      return var3;
   }

   public static void f(byte[] var0, int var1, byte[] var2, int var3, int var4) {
      if (var4 < 10) {
         for (int var5 = 0; var5 < var4; var5++) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      } else {
         System.arraycopy(var0, var1, var2, var3, var4);
      }
   }

   public static void a(byte[] var0, ObjectOutput var1) {
      var1.writeInt(var0.length);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.writeByte(var0[var2]);
      }
   }

   public static byte[] b(ObjectInput var0) {
      int var1 = var0.readInt();
      byte[] var2 = dW.ap(var1);
      var0.readFully(var2);
      return var2;
   }
}
