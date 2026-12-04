package com.sheldera.practicebot.x;

public class wy<V> implements wG<V>, wP<V> {
   private final int dKK;
   private final int dKL;
   private wC<V> dKM;
   private long[] dKN;
   private V dKO;
   private int size;
   private static final int dKP = -1;
   private static final int dKQ = 6;
   private static final int dKR = 63;

   private wy(int var1, int var2) {
      this.dKK = var1;
      this.dKL = var2;
   }

   public static <V> wG<V> dM(int var0) {
      if (var0 < 1) {
         throw new IllegalArgumentException("Illegal bit width: " + var0);
      } else {
         return new wy<>(var0, -1);
      }
   }

   public static <V> wP<V> ap(int var0, int var1) {
      if (var0 < 1 || var0 > 64) {
         throw new IllegalArgumentException("Illegal bit width: " + var0);
      } else if (var1 < 1) {
         throw new IllegalArgumentException("Illegal dimension count: " + var1);
      } else {
         return new wy<>(var0, var1);
      }
   }

   @Override
   public V a(long[] var1, V var2) {
      this.Sa();
      return this.k(var1, (V)var2);
   }

   private V k(long[] var1, V var2) {
      if (this.dKM == null) {
         if (this.dKN == null) {
            this.dKN = new long[var1.length];
            System.arraycopy(var1, 0, this.dKN, 0, var1.length);
            this.dKO = (V)var2;
         } else {
            wC var8 = this.d(var1, (V)var2, this.dKN, this.dKO, 0);
            if (var8 == null) {
               Object var9 = this.dKO;
               this.dKO = (V)var2;
               return (V)var9;
            }

            this.dKM = var8;
            this.dKN = null;
            this.dKO = null;
         }

         this.size++;
         return null;
      } else {
         wC var3 = this.dKM;
         long[] var4 = new long[var1.length];

         while (true) {
            a(var3, var4);
            if (var3.dLx != null) {
               int var5 = aj(var1, var4);
               if (var5 < var3.dLz && var5 != -1) {
                  long[] var13 = k(var4, var5 + 1, var3.dLz - 1);
                  wC var7 = new wC(var5 + 1, var3.dLv, var3.dLr, var3.dLw, var3.dLs, var13, var3.dLz);
                  var7.dLu = var3.dLu;
                  var7.dLt = var3.dLt;
                  if (wx.g(var1, var5, var4)) {
                     var3.dLu = null;
                     var3.dLw = this.p(var1, var5);
                     var3.dLs = (V)var2;
                     var3.dLt = var7;
                     var3.dLv = null;
                     var3.dLr = null;
                  } else {
                     var3.dLu = var7;
                     var3.dLw = null;
                     var3.dLs = null;
                     var3.dLt = null;
                     var3.dLv = this.p(var1, var5);
                     var3.dLr = (V)var2;
                  }

                  var3.dLx = k(var4, var3.dLy, var5 - 1);
                  var3.dLz = var5;
                  this.size++;
                  return null;
               }
            }

            if (wx.g(var1, var3.dLz, var4)) {
               if (var3.dLu == null) {
                  ai(var3.dLw, var4);
                  wC var10 = this.d(var1, (V)var2, var4, var3.dLs, var3.dLz + 1);
                  if (var10 == null) {
                     Object var6 = var3.dLs;
                     var3.dLs = (V)var2;
                     return (V)var6;
                  }

                  var3.dLu = var10;
                  var3.dLw = null;
                  var3.dLs = null;
                  this.size++;
                  return null;
               }

               var3 = var3.dLu;
            } else {
               if (var3.dLt == null) {
                  ai(var3.dLv, var4);
                  wC var11 = this.d(var1, (V)var2, var4, var3.dLr, var3.dLz + 1);
                  if (var11 == null) {
                     Object var12 = var3.dLr;
                     var3.dLr = (V)var2;
                     return (V)var12;
                  }

                  var3.dLt = var11;
                  var3.dLv = null;
                  var3.dLr = null;
                  this.size++;
                  return null;
               }

               var3 = var3.dLt;
            }
         }
      }
   }

   private void Sa() {
      if (this.dKL != -1) {
         throw new IllegalStateException("Please use ___KD() methods for k-dimensional data.");
      }
   }

   @Override
   public void Sb() {
      System.out.println("Tree: \n" + this.toString());
   }

   @Override
   public String toString() {
      if (this.dKM == null) {
         return this.dKN != null ? "-" + wx.e(this.dKN, 64) + " v=" + this.dKO : "- -";
      } else {
         wC var1 = this.dKM;
         StringBuilder var2 = new StringBuilder();
         this.a(var1, var2, "", 0);
         return var2.toString();
      }
   }

   private void a(wC<V> var1, StringBuilder var2, String var3, int var4) {
      char var5 = '\n';
      if (var1.dLx != null) {
         var2.append(var3 + "n: " + var4 + "/" + var1.dLz + " " + wx.e(var1.dLx, 64) + var5);
      } else {
         var2.append(var3 + "n: " + var4 + "/" + var1.dLz + " i=0" + var5);
      }

      if (var1.dLt != null) {
         this.a(var1.dLt, var2, var3 + "-", var1.dLz + 1);
      } else {
         var2.append(var3 + " " + wx.e(var1.dLv, 64) + " v=" + var1.dLr + var5);
      }

      if (var1.dLu != null) {
         this.a(var1.dLu, var2, var3 + "-", var1.dLz + 1);
      } else {
         var2.append(var3 + " " + wx.e(var1.dLw, 64) + " v=" + var1.dLs + var5);
      }
   }

   public boolean ad() {
      if (this.dKM == null) {
         return this.dKN != null ? true : true;
      } else if (this.dKN != null) {
         System.err.println("root node AND value != null");
         return false;
      } else {
         return this.a(this.dKM, 0);
      }
   }

   private boolean a(wC<V> var1, int var2) {
      if (var1.dLz == var2 && var1.dLx != null) {
         System.err.println("infix with len=0 detected!");
         return false;
      } else if (var1.dLy != var2) {
         System.err.println("infix inconsistency detected!");
         return false;
      } else {
         if (var1.dLt != null) {
            if (var1.dLv != null) {
               System.err.println("lo: sub-node AND key != null");
               return false;
            }

            this.a(var1.dLt, var1.dLz + 1);
         } else if (var1.dLv == null) {
            System.err.println("lo: sub-node AND key == null");
            return false;
         }

         if (var1.dLu != null) {
            if (var1.dLw != null) {
               System.err.println("hi: sub-node AND key != null");
               return false;
            }

            this.a(var1.dLu, var1.dLz + 1);
         } else if (var1.dLw == null) {
            System.err.println("hi: sub-node AND key == null");
            return false;
         }

         return true;
      }
   }

   private long[] p(long[] var1, int var2) {
      int var3 = var2 + 1 >>> 6;
      long[] var4 = new long[var1.length - var3];
      System.arraycopy(var1, var3, var4, 0, var4.length);
      return var4;
   }

   private static void ai(long[] var0, long[] var1) {
      int var2 = var1.length - var0.length;
      System.arraycopy(var0, 0, var1, var2, var0.length);
   }

   private wC<V> d(long[] var1, V var2, long[] var3, V var4, int var5) {
      int var6 = aj(var1, var3);
      if (var6 == -1) {
         return null;
      } else {
         long[] var7 = k(var1, var5, var6 - 1);
         long[] var8 = this.p(var1, var6);
         long[] var9 = this.p(var3, var6);
         return wx.d(var3, var6) ? new wC<>(var5, var8, (V)var2, var9, (V)var4, var7, var6) : new wC<>(var5, var9, (V)var4, var8, (V)var2, var7, var6);
      }
   }

   protected static <T> void a(wC<T> var0, long[] var1) {
      if (var0.dLx != null) {
         int var2 = var0.dLy >>> 6;
         System.arraycopy(var0.dLx, 0, var1, var2, var0.dLx.length);
      }
   }

   private static long[] k(long[] var0, int var1, int var2) {
      if (var2 < var1) {
         return null;
      } else {
         int var3 = var1 >>> 6;
         int var4 = var2 >>> 6;
         long[] var5 = new long[var4 - var3 + 1];
         System.arraycopy(var0, var3, var5, 0, var5.length);
         if ((var2 & 63) < 63) {
            var5[var5.length - 1] = var5[var5.length - 1] & ~(-1L >>> 1 + (var2 & 63));
         }

         return var5;
      }
   }

   private boolean a(wC<V> var1, long[] var2, long[] var3) {
      if (var1.dLx == null) {
         return true;
      } else {
         int var4 = var1.dLy >>> 6;
         int var5 = var1.dLz - 1 >>> 6;

         for (int var6 = var4; var6 < var5; var6++) {
            if (var2[var6] != var3[var6]) {
               return false;
            }
         }

         int var7 = 63 - (var1.dLz - 1 & 63);
         return (var2[var5] ^ var3[var5]) >>> var7 == 0L;
      }
   }

   private static int aj(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] != var1[var2]) {
            return var2 * 64 + Long.numberOfLeadingZeros(var0[var2] ^ var1[var2]);
         }
      }

      return -1;
   }

   private static boolean ak(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var0[var2] != var1[var2]) {
            return false;
         }
      }

      return true;
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public boolean c(long[] var1) {
      this.Sa();
      return this.ah(var1);
   }

   private boolean ah(long[] var1) {
      if (this.dKM == null) {
         return this.dKN != null && ak(var1, this.dKN);
      } else {
         wC var2 = this.dKM;
         long[] var3 = new long[var1.length];

         while (true) {
            a(var2, var3);
            if (!this.a(var2, var1, var3)) {
               return false;
            }

            if (wx.g(var1, var2.dLz, var3)) {
               if (var2.dLu == null) {
                  ai(var2.dLw, var3);
                  break;
               }

               var2 = var2.dLu;
            } else {
               if (var2.dLt == null) {
                  ai(var2.dLv, var3);
                  break;
               }

               var2 = var2.dLt;
            }
         }

         return ak(var1, var3);
      }
   }

   @Override
   public V d(long[] var1) {
      this.Sa();
      return this.ai(var1);
   }

   private V ai(long[] var1) {
      if (this.dKM == null) {
         return this.dKN != null && ak(var1, this.dKN) ? this.dKO : null;
      } else {
         wC var2 = this.dKM;
         long[] var3 = new long[var1.length];

         while (true) {
            a(var2, var3);
            if (!this.a(var2, var1, var3)) {
               return null;
            }

            if (wx.g(var1, var2.dLz, var3)) {
               if (var2.dLu == null) {
                  ai(var2.dLw, var3);
                  if (ak(var1, var3)) {
                     return var2.dLs;
                  }
                  break;
               }

               var2 = var2.dLu;
            } else {
               if (var2.dLt == null) {
                  ai(var2.dLv, var3);
                  if (ak(var1, var3)) {
                     return var2.dLr;
                  }
                  break;
               }

               var2 = var2.dLt;
            }
         }

         return null;
      }
   }

   private static long[] aj(long[] var0) {
      long[] var1 = new long[var0.length];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      return var1;
   }

   @Override
   public V e(long[] var1) {
      this.Sa();
      return this.ak(var1);
   }

   private V ak(long[] var1) {
      if (this.dKM == null) {
         if (this.dKN != null && ak(var1, this.dKN)) {
            this.size--;
            this.dKN = null;
            Object var7 = this.dKO;
            this.dKO = null;
            return (V)var7;
         } else {
            return null;
         }
      } else {
         wC var2 = this.dKM;
         long[] var3 = new long[var1.length];
         wC var4 = null;
         boolean var5 = false;

         while (true) {
            a(var2, var3);
            if (!this.a(var2, var1, var3)) {
               return null;
            }

            if (wx.g(var1, var2.dLz, var3)) {
               if (var2.dLu == null) {
                  ai(var2.dLw, var3);
                  if (!ak(var1, var3)) {
                     return null;
                  }

                  long[] var6 = null;
                  if (var2.dLv != null) {
                     ai(var2.dLv, var3);
                     var6 = var3;
                  }

                  wx.a(var3, var2.dLz, false);
                  this.a(var4, var6, var2.dLr, var2.dLt, var5, var3, var2);
                  return var2.dLs;
               }

               var5 = true;
               var4 = var2;
               var2 = var2.dLu;
            } else {
               if (var2.dLt == null) {
                  ai(var2.dLv, var3);
                  if (!ak(var1, var3)) {
                     return null;
                  }

                  long[] var8 = null;
                  if (var2.dLw != null) {
                     ai(var2.dLw, var3);
                     var8 = var3;
                  }

                  wx.a(var3, var2.dLz, true);
                  this.a(var4, var8, var2.dLs, var2.dLu, var5, var3, var2);
                  return var2.dLr;
               }

               var5 = false;
               var4 = var2;
               var2 = var2.dLt;
            }
         }
      }
   }

   private void a(wC<V> var1, long[] var2, V var3, wC<V> var4, boolean var5, long[] var6, wC<V> var7) {
      if (var4 != null) {
         a(var4, var6);
      }

      if (var1 == null) {
         this.dKN = var2;
         this.dKO = (V)var3;
         this.dKM = var4;
      } else if (var5) {
         if (var4 == null) {
            var1.dLw = this.p(var6, var1.dLz);
            var1.dLs = (V)var3;
         } else {
            var1.dLw = null;
            var1.dLs = null;
         }

         var1.dLu = var4;
      } else {
         if (var4 == null) {
            var1.dLv = this.p(var6, var1.dLz);
            var1.dLr = (V)var3;
         } else {
            var1.dLv = null;
            var1.dLr = null;
         }

         var1.dLt = var4;
      }

      if (var4 != null) {
         var4.dLy = var7.dLy;
         var4.dLx = k(var6, var4.dLy, var4.dLz - 1);
      }

      this.size--;
   }

   @Override
   public wB<V> Sc() {
      this.Sa();
      return new wB<>(this, this.dKK);
   }

   @Override
   public wD<V> al(long[] var1, long[] var2) {
      this.Sa();
      return new wD<>(this, var1, var2);
   }

   @Override
   public V l(long[] var1, V var2) {
      this.ao(var1);
      long[] var3 = wx.d(this.dKK, var1);
      return this.k(var3, (V)var2);
   }

   @Override
   public boolean al(long[] var1) {
      this.ao(var1);
      long[] var2 = wx.d(this.dKK, var1);
      return this.ah(var2);
   }

   @Override
   public V am(long[] var1) {
      this.ao(var1);
      long[] var2 = wx.d(this.dKK, var1);
      return this.ai(var2);
   }

   @Override
   public V an(long[] var1) {
      this.ao(var1);
      long[] var2 = wx.d(this.dKK, var1);
      return this.ak(var2);
   }

   private void ao(long[] var1) {
      if (var1.length != this.dKL) {
         throw new IllegalArgumentException("Dimension mismatch: " + var1.length + " vs " + this.dKL);
      }
   }

   @Override
   public wE<V> am(long[] var1, long[] var2) {
      this.ao(var1);
      this.ao(var2);
      return new wE<>(this, var1, var2, this.dKL, this.dKK);
   }
}
