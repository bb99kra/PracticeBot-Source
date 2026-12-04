package com.sheldera.practicebot.x;

import java.util.Arrays;

public class wQ {
   public static void l(String[] var0) {
      Sl();
      Sm();
      Sn();
      So();
   }

   private static void Sl() {
      fX("Testing 1D 32 bit tree");
      fX("======================");
      wG var0 = wy.dM(32);
      long[] var1 = new long[]{1234L};
      var0.a(var1, "hello 32");
      fX("contains() --> " + var0.c(var1));
      fX("get() --> " + (String)var0.d(var1));
      long[] var2 = new long[]{123L};
      long[] var3 = new long[]{12345L};
      wD var4 = var0.al(var2, var3);
      fX("iterator val: " + (String)var4.next());
      wD var5 = var0.al(var2, var3);
      fX("iterator key: " + var5.ai()[0]);
      fX("remove: " + (String)var0.e(var1));
   }

   private static void Sm() {
      fX("Testing 1D float tree");
      fX("=====================");
      wG var0 = wy.dM(64);
      long[] var1 = new long[]{wx.e(12.34)};
      var0.a(var1, "hello float");
      fX("contains() --> " + var0.c(var1));
      fX("get() --> " + (String)var0.d(var1));
      long[] var2 = new long[]{wx.e(1.0)};
      long[] var3 = new long[]{wx.e(15.0)};
      wD var4 = var0.al(var2, var3);
      fX("iterator val: " + (String)var4.next());
      wD var5 = var0.al(var2, var3);
      fX("iterator key: " + wx.g(var5.ai()[0]));
      fX("remove: " + (String)var0.e(var1));
   }

   private static void Sn() {
      fX("Testing 1D 256 bit tree");
      fX("=======================");
      wG var0 = wy.dM(256);
      long[] var1 = new long[]{123456789012L, 3456L, 4567L, 12345678901234L};
      var0.a(var1, "hello 256");
      fX("contains() --> " + var0.c(var1));
      fX("get() --> " + (String)var0.d(var1));
      long[] var2 = new long[]{0L, 0L, 0L, 0L};
      long[] var3 = new long[]{Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE, Long.MAX_VALUE};
      wD var4 = var0.al(var2, var3);
      fX("iterator val: " + (String)var4.next());
      wD var5 = var0.al(var2, var3);
      fX("iterator key: " + var5.ai()[0]);
      fX("remove: " + (String)var0.e(var1));
   }

   private static void So() {
      fX("Testing 4D tree");
      fX("===============");
      wP var0 = wy.ap(64, 4);
      long[] var1 = new long[]{123456789012L, 3456L, wx.e(1234.5678), 12345678901234L};
      var0.l(var1, "hello 4D");
      fX("contains() --> " + var0.al(var1));
      fX("get() --> " + (String)var0.am(var1));
      long[] var2 = new long[]{0L, 0L, wx.e(1.0), 0L};
      long[] var3 = new long[]{Long.MAX_VALUE, Long.MAX_VALUE, wx.e(Double.MAX_VALUE), Long.MAX_VALUE};
      wE var4 = var0.am(var2, var3);
      fX("iterator val: " + (String)var4.next());
      wE var5 = var0.am(var2, var3);
      fX("iterator key: " + Arrays.toString(var5.ai()));
      fX("remove: " + (String)var0.an(var1));
   }

   private static void fX(String var0) {
      System.out.println(var0);
   }
}
