package com.sheldera.practicebot.x;

public class wL<V> {
   V dLr;
   V dLs;
   wL<V> dMs;
   wL<V> dMt;
   long dMu;
   long dMv;
   byte dMw;

   wL(long var1, V var3, long var4, V var6, int var7) {
      this.dMu = var1;
      this.dLr = (V)var3;
      this.dMv = var4;
      this.dLs = (V)var6;
      this.dMw = (byte)var7;
   }

   wL(wL<V> var1) {
      this.dLr = var1.dLr;
      this.dLs = var1.dLs;
      this.dMs = var1.dMs;
      this.dMt = var1.dMt;
      this.dMu = var1.dMu;
      this.dMv = var1.dMv;
      this.dMw = var1.dMw;
   }
}
