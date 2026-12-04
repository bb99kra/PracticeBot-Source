package com.sheldera.practicebot.x;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class wO<V> extends wH<V> implements Iterable<V> {
   private final Lock dML = new ReentrantLock();

   private wO() {
   }

   public static <V> wO<V> Sj() {
      return new wO<>();
   }

   public wO<V> Sk() {
      wO var1 = Sj();
      var1.dMg = this.dMg.Sh();
      return var1;
   }

   @Override
   public V a(long var1, V var3) {
      Object var6;
      try {
         this.dML.lock();
         wI var4 = this.dMg.Sh();
         Object var5 = this.a(var1, (V)var3, var4);
         this.dMg = var4;
         var6 = var5;
      } finally {
         this.dML.unlock();
      }

      return (V)var6;
   }

   private V a(long var1, V var3, wI<V> var4) {
      wI var5 = this.dMg;
      int var6 = var5.size;
      if (var6 == 0) {
         var4.dMi = var1;
         var4.dKO = (V)var3;
         var4.size++;
         return null;
      } else if (var6 == 1) {
         wL var18 = this.a(var1, (V)var3, this.dMg.dMi, this.dMg.dKO);
         if (var18 == null) {
            Object var19 = var5.dKO;
            var4.dKO = (V)var3;
            return (V)var19;
         } else {
            var4.dMh = var18;
            var4.dMi = t(var1, var18.dMw - 1);
            var4.dKO = null;
            var4.size++;
            return null;
         }
      } else {
         wL var7 = var4.dMh;
         byte var8 = -1;
         long var9 = var4.dMi;
         wL var11 = null;
         boolean var12 = false;

         while (true) {
            var7 = new wL(var7);
            if (var11 != null) {
               if (var12) {
                  var11.dMs = var7;
               } else {
                  var11.dMt = var7;
               }
            } else {
               var4.dMh = var7;
            }

            if (var8 + 1 != var7.dMw) {
               int var13 = ak(var1, var9);
               if (var13 < var7.dMw && var13 != -1) {
                  long var15 = t(var9, var13 - 1);
                  wL var23;
                  if (wx.q(var1, var13)) {
                     var23 = new wL<>(var9, null, var1, var3, var13);
                     var23.dMs = var7;
                  } else {
                     var23 = new wL<>(var1, var3, var9, null, var13);
                     var23.dMt = var7;
                  }

                  if (var11 == null) {
                     var4.dMi = var15;
                     var4.dMh = var23;
                  } else if (var12) {
                     var11.dMu = var15;
                     var11.dMs = var23;
                  } else {
                     var11.dMv = var15;
                     var11.dMt = var23;
                  }

                  var4.size++;
                  return null;
               }
            }

            if (wx.q(var1, var7.dMw)) {
               if (var7.dMt == null) {
                  wL var20 = this.a(var1, (V)var3, var7.dMv, var7.dLs);
                  if (var20 == null) {
                     Object var14 = var7.dLs;
                     var7.dLs = (V)var3;
                     return (V)var14;
                  }

                  var7.dMt = var20;
                  var7.dMv = t(var1, var20.dMw - 1);
                  var7.dLs = null;
                  var4.size++;
                  return null;
               }

               var9 = var7.dMv;
               var11 = var7;
               var7 = var7.dMt;
               var12 = false;
            } else {
               if (var7.dMs == null) {
                  wL var21 = this.a(var1, (V)var3, var7.dMu, var7.dLr);
                  if (var21 == null) {
                     Object var22 = var7.dLr;
                     var7.dLr = (V)var3;
                     return (V)var22;
                  }

                  var7.dMs = var21;
                  var7.dMu = t(var1, var21.dMw - 1);
                  var7.dLr = null;
                  var4.size++;
                  return null;
               }

               var9 = var7.dMu;
               var11 = var7;
               var7 = var7.dMs;
               var12 = true;
            }

            var8 = var7.dMw;
         }
      }
   }

   @Override
   public void Sb() {
      System.out.println("Tree: \n" + this.toString());
   }

   @Override
   public String toString() {
      wI var1 = this.dMg;
      if (var1.size == 0) {
         return "- -";
      } else if (var1.dMh == null) {
         return "-" + wx.b(var1.dMi, 64) + " v=" + var1.dKO;
      } else {
         wL var2 = var1.dMh;
         StringBuilder var3 = new StringBuilder();
         this.a(var2, var3, "", 0, var1.dMi);
         return var3.toString();
      }
   }

   private void a(wL<V> var1, StringBuilder var2, String var3, int var4, long var5) {
      char var7 = '\n';
      if (var4 != var1.dMw) {
         var2.append(var3 + "n: " + var4 + "/" + var1.dMw + " " + wx.b(var5, 64) + var7);
      } else {
         var2.append(var3 + "n: " + var4 + "/" + var1.dMw + " i=0" + var7);
      }

      if (var1.dMs != null) {
         this.a(var1.dMs, var2, var3 + "-", var1.dMw + 1, var1.dMu);
      } else {
         var2.append(var3 + " " + wx.b(var1.dMu, 64) + " v=" + var1.dLr + var7);
      }

      if (var1.dMt != null) {
         this.a(var1.dMt, var2, var3 + "-", var1.dMw + 1, var1.dMv);
      } else {
         var2.append(var3 + " " + wx.b(var1.dMv, 64) + " v=" + var1.dLs + var7);
      }
   }

   @Override
   public boolean ad() {
      wI var1 = this.dMg;
      if (var1.dMh == null) {
         if (var1.size > 1) {
            System.err.println("root node = null AND size = " + var1.size);
            return false;
         } else {
            return true;
         }
      } else {
         return this.a(var1.dMh, 0, var1.dMi);
      }
   }

   private boolean a(wL<V> var1, int var2, long var3) {
      if (var1.dMw < var2) {
         System.err.println("prefix with len=0 detected!");
         return false;
      } else {
         if (var1.dMs != null) {
            if (!this.e(var1.dMw - 1, var1.dMu, var3)) {
               System.err.println("lo: prefix mismatch");
               return false;
            }

            this.a(var1.dMs, var1.dMw + 1, var1.dMu);
         }

         if (var1.dMt != null) {
            if (!this.e(var1.dMw - 1, var1.dMv, var3)) {
               System.err.println("hi: prefix mismatch");
               return false;
            }

            this.a(var1.dMt, var1.dMw + 1, var1.dMv);
         }

         return true;
      }
   }

   private wL<V> a(long var1, V var3, long var4, V var6) {
      int var7 = ak(var1, var4);
      if (var7 == -1) {
         return null;
      } else {
         return wx.q(var4, var7) ? new wL<>(var1, (V)var3, var4, (V)var6, var7) : new wL<>(var4, (V)var6, var1, (V)var3, var7);
      }
   }

   private static long t(long var0, int var2) {
      long var3 = var0;
      if (var2 < 63) {
         var3 = var0 & ~(-1L >>> 1 + var2);
      }

      return var3;
   }

   private boolean e(int var1, long var2, long var4) {
      return var1 > 0 ? (var2 ^ var4) >>> 64 - var1 == 0L : true;
   }

   private static int ak(long var0, long var2) {
      return var0 == var2 ? -1 : Long.numberOfLeadingZeros(var0 ^ var2);
   }

   @Override
   public int size() {
      return this.dMg.size;
   }

   @Override
   public boolean a(long var1) {
      wI var3 = this.dMg;
      int var4 = var3.size;
      if (var4 == 0) {
         return false;
      } else if (var4 == 1) {
         return var1 == var3.dMi;
      } else {
         wL var5 = var3.dMh;
         long var6 = var3.dMi;

         while (this.e(var5.dMw, var1, var6)) {
            if (wx.q(var1, var5.dMw)) {
               if (var5.dMt == null) {
                  return var1 == var5.dMv;
               }

               var6 = var5.dMv;
               var5 = var5.dMt;
            } else {
               if (var5.dMs == null) {
                  return var1 == var5.dMu;
               }

               var6 = var5.dMu;
               var5 = var5.dMs;
            }
         }

         return false;
      }
   }

   @Override
   public V b(long var1) {
      wI var3 = this.dMg;
      if (var3.size == 0) {
         return null;
      } else if (var3.size == 1) {
         return var1 == var3.dMi ? var3.dKO : null;
      } else {
         wL var4 = var3.dMh;
         long var5 = var3.dMi;

         while (this.e(var4.dMw, var1, var5)) {
            if (wx.q(var1, var4.dMw)) {
               if (var4.dMt == null) {
                  return var1 == var4.dMv ? var4.dLs : null;
               }

               var5 = var4.dMv;
               var4 = var4.dMt;
            } else {
               if (var4.dMs == null) {
                  return var1 == var4.dMu ? var4.dLr : null;
               }

               var5 = var4.dMu;
               var4 = var4.dMs;
            }
         }

         return null;
      }
   }

   @Override
   public V c(long var1) {
      Object var5;
      try {
         this.dML.lock();
         if (!this.a(var1)) {
            return null;
         }

         wI var3 = this.dMg.Sh();
         Object var4 = this.a(var1, var3);
         this.dMg = var3;
         var5 = var4;
      } finally {
         this.dML.unlock();
      }

      return (V)var5;
   }

   private V a(long var1, wI<V> var3) {
      wI var4 = this.dMg;
      if (var4.size == 0) {
         return null;
      } else if (var4.size == 1) {
         if (var1 == var4.dMi) {
            var3.size--;
            var3.dMi = 0L;
            Object var11 = var4.dKO;
            var4.dKO = null;
            return (V)var11;
         } else {
            return null;
         }
      } else {
         wL var5 = var4.dMh;
         wL var6 = null;
         boolean var7 = false;
         long var8 = var4.dMi;

         while (this.e(var5.dMw, var1, var8)) {
            var5 = new wL(var5);
            if (var6 != null) {
               if (!var7) {
                  var6.dMs = var5;
               } else {
                  var6.dMt = var5;
               }
            } else {
               var3.dMh = var5;
            }

            if (wx.q(var1, var5.dMw)) {
               if (var5.dMt == null) {
                  if (var1 != var5.dMv) {
                     return null;
                  }

                  this.a(var3, var6, var5.dMu, var5.dLr, var5.dMs, var7);
                  return var5.dLs;
               }

               var7 = true;
               var8 = var5.dMv;
               var6 = var5;
               var5 = var5.dMt;
            } else {
               if (var5.dMs == null) {
                  if (var1 != var5.dMu) {
                     return null;
                  }

                  this.a(var3, var6, var5.dMv, var5.dLs, var5.dMt, var7);
                  return var5.dLr;
               }

               var7 = false;
               var8 = var5.dMu;
               var6 = var5;
               var5 = var5.dMs;
            }
         }

         return null;
      }
   }

   private void a(wI<V> var1, wL<V> var2, long var3, V var5, wL<V> var6, boolean var7) {
      var3 = var6 == null ? var3 : t(var3, var6.dMw - 1);
      if (var2 == null) {
         var1.dMi = var3;
         var1.dKO = (V)var5;
         var1.dMh = var6;
      } else if (var7) {
         var2.dMv = var3;
         var2.dLs = (V)var5;
         var2.dMt = var6;
      } else {
         var2.dMu = var3;
         var2.dLr = (V)var5;
         var2.dMs = var6;
      }

      var1.size--;
   }
}
