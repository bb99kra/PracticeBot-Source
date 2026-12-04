package com.sheldera.practicebot.x;

public class cb {
   private static final bT[] jj = new bT[aq.h1];
   private static int eB;
   private static int fB = 0;

   private cb() {
   }

   static synchronized bT dn() {
      fB++;
      return eB == 0 ? bT.di() : jj[--eB];
   }

   static synchronized void c(bT var0) {
      fB--;
      if (eB < jj.length) {
         jj[eB++] = var0;
      }
   }

   public static int ce() {
      return fB;
   }
}
