package com.sheldera.practicebot.x;

public class aW {
   private static final aT<?>[] hw = E.a(aT.class, aq.h1);
   private static int eB;
   private static int fB = 0;

   private aW() {
   }

   static synchronized aT<?> cL() {
      fB++;
      return eB == 0 ? aT.cE() : hw[--eB];
   }

   public static synchronized void b(aT<?> var0) {
      fB--;
      if (eB < hw.length) {
         hw[eB++] = var0;
      }
   }

   public static int ce() {
      return fB;
   }
}
