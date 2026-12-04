package com.sheldera.practicebot.x;

public class L {
   public static long aU() {
      long var0 = Runtime.getRuntime().totalMemory();
      long var2 = Runtime.getRuntime().freeMemory();
      return var0 - var2;
   }

   public static long a(String var0, long var1, int var3) {
      long var4 = aU();
      System.out.println(var0 + ": " + (var4 - var1) + "   per item: " + (var3 == 0 ? "NaN" : (var4 - var1) / var3));
      return var4 - var1;
   }

   public static long a(int var0, long var1) {
      long var3 = 0L;

      for (int var5 = 0; var5 < 5; var5++) {
         var3 = a("MemTree", var1, var0);
         System.gc();

         try {
            Thread.sleep(100L);
         } catch (InterruptedException var7) {
            var7.printStackTrace();
         }
      }

      return var3;
   }
}
