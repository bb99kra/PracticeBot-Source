package com.sheldera.practicebot.x;

public class cD {
   private static final cz<?>[] kO = E.a(cz.class, aq.h1);
   private static int eB;
   private static int fB = 0;

   private cD() {
   }

   static synchronized cz<?> dD() {
      fB++;
      return eB == 0 ? cz.dA() : kO[--eB];
   }

   public static synchronized void b(cz<?> var0) {
      fB--;
      if (eB < kO.length) {
         kO[eB++] = var0;
      }
   }

   public static int ce() {
      return fB;
   }
}
