package com.sheldera.practicebot.x;

final class eh<T, R> {
   private boolean oN;
   private boolean oO;
   private boolean oP;
   private int eU;
   private long eV;
   private long ot;
   private long ou;
   private ec<T> oy;
   private int oz;
   private int oA;
   private int oB;
   private wN<et<T>> pb;
   private int oD;
   private int oE;
   private int oQ;
   private int oG;
   private int oH;
   private long fp;
   private long fq;
   private boolean pc;
   private boolean pd;
   private boolean oJ;
   private boolean oK;

   private eh(ef var1) {
      this.pe = var1;
      this.eV = -1L;
      this.ot = -1L;
      this.ou = -1L;
      this.oQ = 0;
      this.oG = -1;
   }

   void a(ec<T> var1, long var2, long var4) {
      this.oy = var1;
      this.oN = var1.eW();
      this.oO = var1.fa();
      this.oP = var1.eX();
      this.eU = var1.bM();
      this.eV = -1L;
      this.ot = -1L;
      this.ou = -1L;
      this.oz = 0;
      this.oA = 0;
      this.oB = 0;
      this.pb = null;
      this.oD = var1.fc();
      this.oE = var1.fe();
      this.oQ = 0;
      this.oG = -1;
      this.oJ = this.oD <= 0;
      this.oK = this.oE <= 0;
      this.fp = var2;
      this.fq = var4;
      this.oB = var1.v0(ef.d(this.pe));
      if (this.oO) {
         this.oH = -1;
      } else {
         this.oz = var1.u1(ef.d(this.pe));
         if (this.oN) {
            this.oH = ef.d(this.pe) * this.eU;
            this.oA = this.oz + (1 << ef.d(this.pe)) * 1;
         } else {
            this.oH = ec.r1(ef.d(this.pe)) + ef.d(this.pe) * this.eU;
            this.oA = this.oz + ec.r1(ef.d(this.pe));
         }
      }

      this.pd = false;
      this.pc = false;
      if (ef.d(this.pe) > 3) {
         long var6 = ~(-1L << ef.d(this.pe));
         int var8 = Long.bitCount(this.fp | ~this.fq & var6);
         long var9 = 1L << ef.d(this.pe) - var8;
         if (this.oO) {
            int var11 = var1.fg().size();
            int var12 = 64 - Long.numberOfLeadingZeros(var11);
            boolean var13 = var11 > (double)var9 * var12 * 2.0;
            if (var13 && ef.d(this.pe) < 50) {
               this.pb = null;
            } else {
               this.pb = var1.fg().am(this.fp, this.fq);
            }
         } else {
            if (this.oN) {
               this.pc = var9 < var6;
            } else {
               int var14 = 64 - Long.numberOfLeadingZeros(this.oD) + 1;
               this.pc = this.oD > (double)var9 * var14;
            }

            if (this.oP) {
               this.pd = var9 < var6;
            } else {
               int var15 = 64 - Long.numberOfLeadingZeros(this.oE) + 1;
               this.pd = this.oE > (double)var9 * var15;
            }
         }
      }

      this.eV = this.fm();

      while (this.eV != -1L && ef.e(this.pe).size() < ef.f(this.pe)) {
         this.eV = this.fm();
      }
   }

   private boolean a(et<T> var1) {
      if (ef.g(this.pe) != null && !ef.g(this.pe).j(var1.ae())) {
         return false;
      } else {
         if (ef.h(this.pe) == null) {
            ef.e(this.pe).add(var1);
         } else {
            ef.e(this.pe).add(ef.h(this.pe).map(var1));
         }

         return true;
      }
   }

   private boolean p(long var1, int var3) {
      long[] var4 = new long[ef.d(this.pe)];
      System.arraycopy(ef.a(this.pe), 0, var4, 0, ef.d(this.pe));
      aq.a(var1, this.eU, var4);
      et var5 = this.oy.a(var3, var1, var4, ef.b(this.pe), ef.c(this.pe));
      return var5 == null ? false : this.a(var5);
   }

   private boolean b(long var1, et<T> var3) {
      long var4 = this.eU < 63 ? -1L << this.eU + 1 : 0L;
      long[] var6 = var3.ae();
      aq.a(var1, this.eU, var6);

      for (int var7 = 0; var7 < var6.length; var7++) {
         var6[var7] |= ef.a(this.pe)[var7] & var4;
         if (var6[var7] < ef.b(this.pe)[var7] || var6[var7] > ef.c(this.pe)[var7]) {
            return false;
         }
      }

      return this.a(var3);
   }

   private long x(long var1) {
      while (true) {
         if (var1 == -1L) {
            var1 = this.fp;
         } else {
            var1 = es.a(var1, this.fp, this.fq);
            if (var1 <= this.fp) {
               this.oJ = true;
               return -1L;
            }
         }

         if (!this.oO) {
            int var3 = this.oy.m(var1, ef.d(this.pe));
            if (var3 >= 0 && this.p(var1, var3)) {
               return var1;
            }
         }
      }
   }

   private long y(long var1) {
      while (true) {
         if (var1 == -1L) {
            var1 = this.fp;
         } else {
            var1 = es.a(var1, this.fp, this.fq);
            if (var1 <= this.fp) {
               this.oK = true;
               return -1L;
            }
         }

         if (this.oP) {
            if (this.oy.v1((int)var1) != null) {
               this.a(this.oy.v1((int)var1), var1);
               return var1;
            }
         } else {
            int var3 = this.oB;
            int var4 = eb.a(this.oy.eK, var3, this.oE, (int)var1, ec.s0(ef.d(this.pe)), 0);
            if (var4 >= 0) {
               this.a(this.oy.v1(var4), var1);
               return var1;
            }
         }
      }
   }

   private long fm() {
      if (this.oy.fa()) {
         this.fn();
         return this.eV;
      } else {
         if (!this.oJ && this.ot == this.eV) {
            if (this.pc) {
               this.ot = this.x(this.ot);
            } else if (this.oN) {
               this.fx();
            } else {
               this.fy();
            }
         }

         if (!this.oK && this.ou == this.eV) {
            if (this.pd) {
               this.ou = this.y(this.ou);
            } else if (this.oP) {
               this.fv();
            } else {
               this.fw();
            }
         }

         if (this.oJ && this.oK) {
            return -1L;
         } else if (!this.oJ && !this.oK) {
            return this.ou < this.ot ? this.ou : this.ot;
         } else {
            return this.oJ ? this.ou : this.ot;
         }
      }
   }

   private void fx() {
      long var1 = this.eV;
      this.ot = -1L;

      while (!this.oJ) {
         if (var1 >= 0L) {
            var1++;
         } else {
            var1 = this.fp;
            this.oz = this.oz + (int)(this.fp * 1L);
         }

         if (var1 >= 1 << ef.d(this.pe)) {
            this.oJ = true;
            break;
         }

         boolean var3 = eb.d(this.oy.eK, this.oz);
         this.oz++;
         if (var3) {
            if (!this.k(var1)) {
               if (var1 > this.fq) {
                  this.oJ = true;
                  break;
               }
            } else {
               int var4 = (int)(this.oA + var1 * this.oH);
               if (this.p(var1, var4)) {
                  this.ot = var1;
                  break;
               }
            }
         }
      }
   }

   private void fy() {
      this.ot = -1L;

      while (!this.oJ) {
         if (++this.oQ > this.oD) {
            this.oJ = true;
            break;
         }

         int var1 = this.oz;
         long var2 = eb.g(this.oy.eK, var1, ec.r1(ef.d(this.pe)));
         this.oz = this.oz + this.oH;
         if (!this.k(var2)) {
            if (var2 > this.fq) {
               this.oJ = true;
               break;
            }
         } else if (this.p(var2, var1 + ec.r1(ef.d(this.pe)))) {
            this.ot = var2;
            break;
         }
      }
   }

   private void fv() {
      int var1 = (int)this.eV;
      int var2 = 1 << ef.d(this.pe);
      this.ou = -1L;

      while (!this.oK) {
         if (var1 < 0) {
            var1 = (int)this.fp;
         } else {
            var1++;
         }

         if (var1 >= var2) {
            this.oK = true;
            break;
         }

         if (this.oy.v1(var1) != null) {
            if (!this.k(var1)) {
               if (var1 <= this.fq) {
                  continue;
               }

               this.oK = true;
               break;
            }

            this.ou = var1;
            this.a(this.oy.v1(var1), var1);
            break;
         }
      }
   }

   private void fw() {
      this.ou = -1L;

      while (!this.oK) {
         if (this.oG + 1 >= this.oE) {
            this.oK = true;
            break;
         }

         long var1 = eb.g(this.oy.eK, this.oB, ec.s0(ef.d(this.pe)));
         this.oB = this.oB + ec.s0(ef.d(this.pe));
         this.oG++;
         if (!this.k(var1)) {
            if (var1 <= this.fq) {
               continue;
            }

            this.oK = true;
            break;
         }

         this.ou = var1;
         this.a(this.oy.v1(this.oG), var1);
         break;
      }
   }

   private void fn() {
      if (this.pb != null) {
         while (true) {
            if (!this.pb.hasNext()) {
               this.eV = -1L;
               return;
            }

            wK var4 = this.pb.Si();
            this.eV = var4.ao();
            ec var2 = ((et)var4.value()).oy;
            if (var2 == null) {
               if (!this.b(var4.ao(), (et)var4.value())) {
                  continue;
               }
               break;
            }

            this.a(var2, var4.ao());
            break;
         }
      } else {
         long var1 = this.eV;

         while (var1 == -1L || var1 < this.fq) {
            if (var1 == -1L) {
               var1 = this.fp;
            } else {
               var1 = es.a(var1, this.fp, this.fq);
               if (var1 <= this.fp) {
                  break;
               }
            }

            et var3 = this.oy.v(var1);
            if (var3 != null) {
               this.eV = var1;
               if (var3.oy != null) {
                  this.a(var3.oy, var1);
                  return;
               }

               if (this.b(var1, var3)) {
                  return;
               }
            }
         }

         this.eV = -1L;
      }
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }

   private void a(ec<T> var1, long var2) {
      aq.a(var2, this.oy.bM(), ef.a(this.pe));
      if (es.a(var1, ef.a(this.pe), ef.b(this.pe), ef.c(this.pe))) {
         this.pe.b(var1);
      }
   }
}
