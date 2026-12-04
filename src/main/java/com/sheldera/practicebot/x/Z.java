package com.sheldera.practicebot.x;

public class Z {
   private static final S[] fA = new S[aq.h1];
   private static int eB;
   private static int fB = 0;

   private Z() {
   }

   static synchronized S cd() {
      fB++;
      return eB == 0 ? S.aZ() : fA[--eB];
   }

   static synchronized void c(S var0) {
      fB--;
      if (eB < fA.length) {
         fA[eB++] = var0;
      }
   }

   public static int ce() {
      return fB;
   }
}
