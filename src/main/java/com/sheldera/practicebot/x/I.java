package com.sheldera.practicebot.x;

import java.io.ObjectInput;
import java.io.ObjectOutput;

public class I {
   private static final long[] ea = new long[0];
   private static final J eb = new J(aq.k0, aq.k1);

   private I() {
   }

   private static int s(int var0) {
      return var0;
   }

   public static long[] v(int var0) {
      return eb.w(s(var0));
   }

   public static long[] o(long[] var0, long[] var1) {
      if (var0 != null) {
         eb.o(var0);
      }

      return var1;
   }

   public static long[] m(long[] var0) {
      long[] var1 = v(var0.length);
      c(var0, 0, var1, 0, var0.length);
      return var1;
   }

   public static void d(long[] var0, long[] var1, int var2) {
      c(var0, 0, var1, var2, var0.length);
   }

   public static void b(long[] var0, int var1, long[] var2, int var3, int var4) {
      c(var0, var1, var2, var3, var4);
   }

   public static void e(long[] var0, int var1, long[] var2) {
      c(var0, var1, var2, 0, var2.length);
   }

   public static long[] e(long[] var0, long[] var1, int var2) {
      long[] var3 = v(var0.length + var1.length);
      c(var0, 0, var3, 0, var2);
      c(var1, 0, var3, var2, var1.length);
      c(var0, var2, var3, var2 + var1.length, var0.length - var2);
      eb.o(var0);
      return var3;
   }

   public static long[] e(long[] var0, int var1, int var2) {
      long[] var3 = v(var0.length - var2);
      c(var0, 0, var3, 0, var1);
      c(var0, var1 + var2, var3, var1, var3.length - var1);
      eb.o(var0);
      return var3;
   }

   public static void c(long[] var0, int var1, long[] var2, int var3, int var4) {
      if (var4 < 10) {
         for (int var5 = 0; var5 < var4; var5++) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      } else {
         System.arraycopy(var0, var1, var2, var3, var4);
      }
   }

   public static void a(long[] var0, ObjectOutput var1) {
      var1.writeInt(var0.length);

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1.writeLong(var0[var2]);
      }
   }

   public static long[] c(ObjectInput var0) {
      int var1 = var0.readInt();
      long[] var2 = eb.w(var1);

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0.readLong();
      }

      return var2;
   }
}
