package com.sheldera.practicebot.x;

public class wH<V> implements Iterable<V> {
   protected static final int dMf = 64;
   protected wI<V> dMg = new wI<>();

   protected wH() {
   }

   public static <V> wH<V> Sf() {
      return new wH<>();
   }

   public V a(long var1, V var3) {
      if (this.dMg.size == 0) {
         this.dMg.dMi = var1;
         this.dMg.dKO = (V)var3;
         this.dMg.size++;
         return null;
      } else if (this.dMg.size == 1) {
         wL var14 = this.a(var1, (V)var3, this.dMg.dMi, this.dMg.dKO);
         if (var14 == null) {
            Object var15 = this.dMg.dKO;
            this.dMg.dKO = (V)var3;
            return (V)var15;
         } else {
            this.dMg.dMh = var14;
            this.dMg.dMi = t(var1, var14.dMw - 1);
            this.dMg.dKO = null;
            this.dMg.size++;
            return null;
         }
      } else {
         wL var4 = this.dMg.dMh;
         byte var5 = -1;
         long var6 = this.dMg.dMi;
         wL var8 = null;
         boolean var9 = false;

         while (true) {
            if (var5 + 1 != var4.dMw) {
               int var10 = ak(var1, var6);
               if (var10 < var4.dMw && var10 != -1) {
                  long var12 = t(var6, var10 - 1);
                  wL var19;
                  if (wx.q(var1, var10)) {
                     var19 = new wL<>(var6, null, var1, var3, var10);
                     var19.dMs = var4;
                  } else {
                     var19 = new wL<>(var1, var3, var6, null, var10);
                     var19.dMt = var4;
                  }

                  if (var8 == null) {
                     this.dMg.dMi = var12;
                     this.dMg.dMh = var19;
                  } else if (var9) {
                     var8.dMu = var12;
                     var8.dMs = var19;
                  } else {
                     var8.dMv = var12;
                     var8.dMt = var19;
                  }

                  this.dMg.size++;
                  return null;
               }
            }

            if (wx.q(var1, var4.dMw)) {
               if (var4.dMt == null) {
                  wL var16 = this.a(var1, (V)var3, var4.dMv, var4.dLs);
                  if (var16 == null) {
                     Object var11 = var4.dLs;
                     var4.dLs = (V)var3;
                     return (V)var11;
                  }

                  var4.dMt = var16;
                  var4.dMv = t(var1, var16.dMw - 1);
                  var4.dLs = null;
                  this.dMg.size++;
                  return null;
               }

               var6 = var4.dMv;
               var8 = var4;
               var4 = var4.dMt;
               var9 = false;
            } else {
               if (var4.dMs == null) {
                  wL var17 = this.a(var1, (V)var3, var4.dMu, var4.dLr);
                  if (var17 == null) {
                     Object var18 = var4.dLr;
                     var4.dLr = (V)var3;
                     return (V)var18;
                  }

                  var4.dMs = var17;
                  var4.dMu = t(var1, var17.dMw - 1);
                  var4.dLr = null;
                  this.dMg.size++;
                  return null;
               }

               var6 = var4.dMu;
               var8 = var4;
               var4 = var4.dMs;
               var9 = true;
            }

            var5 = var4.dMw;
         }
      }
   }

   public void Sb() {
      System.out.println("Tree: \n" + this.toString());
   }

   @Override
   public String toString() {
      if (this.dMg.size == 0) {
         return "- -";
      } else if (this.dMg.dMh == null) {
         return "-" + wx.b(this.dMg.dMi, 64) + " v=" + this.dMg.dKO;
      } else {
         wL var1 = this.dMg.dMh;
         StringBuilder var2 = new StringBuilder();
         this.a(var1, var2, "", 0, this.dMg.dMi);
         return var2.toString();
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

   public boolean ad() {
      if (this.dMg.dMh == null) {
         if (this.dMg.size > 1) {
            System.err.println("root node = null AND size = " + this.dMg.size);
            return false;
         } else {
            return true;
         }
      } else {
         return this.a(this.dMg.dMh, 0, this.dMg.dMi);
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

   public int size() {
      return this.dMg.size;
   }

   public boolean a(long var1) {
      if (this.dMg.size == 0) {
         return false;
      } else if (this.dMg.size == 1) {
         return var1 == this.dMg.dMi;
      } else {
         wL var3 = this.dMg.dMh;
         long var4 = this.dMg.dMi;

         while (this.e(var3.dMw, var1, var4)) {
            if (wx.q(var1, var3.dMw)) {
               if (var3.dMt == null) {
                  return var1 == var3.dMv;
               }

               var4 = var3.dMv;
               var3 = var3.dMt;
            } else {
               if (var3.dMs == null) {
                  return var1 == var3.dMu;
               }

               var4 = var3.dMu;
               var3 = var3.dMs;
            }
         }

         return false;
      }
   }

   public V b(long var1) {
      if (this.dMg.size == 0) {
         return null;
      } else if (this.dMg.size == 1) {
         return var1 == this.dMg.dMi ? this.dMg.dKO : null;
      } else {
         wL var3 = this.dMg.dMh;
         long var4 = this.dMg.dMi;

         while (this.e(var3.dMw, var1, var4)) {
            if (wx.q(var1, var3.dMw)) {
               if (var3.dMt == null) {
                  return var1 == var3.dMv ? var3.dLs : null;
               }

               var4 = var3.dMv;
               var3 = var3.dMt;
            } else {
               if (var3.dMs == null) {
                  return var1 == var3.dMu ? var3.dLr : null;
               }

               var4 = var3.dMu;
               var3 = var3.dMs;
            }
         }

         return null;
      }
   }

   public V c(long var1) {
      if (this.dMg.size == 0) {
         return null;
      } else if (this.dMg.size == 1) {
         if (var1 == this.dMg.dMi) {
            this.dMg.size--;
            this.dMg.dMi = 0L;
            Object var8 = this.dMg.dKO;
            this.dMg.dKO = null;
            return (V)var8;
         } else {
            return null;
         }
      } else {
         wL var3 = this.dMg.dMh;
         wL var4 = null;
         boolean var5 = false;
         long var6 = this.dMg.dMi;

         while (this.e(var3.dMw, var1, var6)) {
            if (wx.q(var1, var3.dMw)) {
               if (var3.dMt == null) {
                  if (var1 != var3.dMv) {
                     return null;
                  }

                  this.a(var4, var3.dMu, var3.dLr, var3.dMs, var5);
                  return var3.dLs;
               }

               var5 = true;
               var6 = var3.dMv;
               var4 = var3;
               var3 = var3.dMt;
            } else {
               if (var3.dMs == null) {
                  if (var1 != var3.dMu) {
                     return null;
                  }

                  this.a(var4, var3.dMv, var3.dLs, var3.dMt, var5);
                  return var3.dLr;
               }

               var5 = false;
               var6 = var3.dMu;
               var4 = var3;
               var3 = var3.dMs;
            }
         }

         return null;
      }
   }

   private void a(wL<V> var1, long var2, V var4, wL<V> var5, boolean var6) {
      var2 = var5 == null ? var2 : t(var2, var5.dMw - 1);
      if (var1 == null) {
         this.dMg.dMi = var2;
         this.dMg.dKO = (V)var4;
         this.dMg.dMh = var5;
      } else if (var6) {
         var1.dMv = var2;
         var1.dLs = (V)var4;
         var1.dMt = var5;
      } else {
         var1.dMu = var2;
         var1.dLr = (V)var4;
         var1.dMs = var5;
      }

      this.dMg.size--;
   }

   public wJ<V> Sg() {
      return new wJ<V>().a(this);
   }

   public wM<V> al(long var1, long var3) {
      return new wM<V>().a(this, var1, var3);
   }

   public wN<V> am(long var1, long var3) {
      return new wN<V>().b(this, var1, var3);
   }
}
