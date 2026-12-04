package com.sheldera.practicebot.x;

public class ej<T> {
   private static final long ph = Long.MAX_VALUE;
   private final int pi;
   private boolean oN;
   private boolean oO;
   private boolean oP;
   private int eU;
   private long eV = -1L;
   private long ot = -1L;
   private long ou = -1L;
   private ec<T> ox;
   private ec<T> oy;
   private int oz;
   private int oA;
   private int oB;
   private wN<et<T>> pb;
   private int oD;
   private int oE;
   private int oQ = 0;
   private int oG = -1;
   private int oH;
   private final long[] pj;
   private long fp;
   private long fq;
   private long[] fj;
   private long[] fk;
   private boolean pc;
   private boolean pd;
   private boolean fz;
   private boolean oJ;
   private boolean oK;
   private y fd;
   private final t<T> pk;
   private final t<T> pl;
   private boolean oU;

   public ej(int var1, long[] var2) {
      this.pi = var1;
      this.pj = var2;
      this.pk = new t<>(new long[var1], null);
      this.pl = new t<>(new long[var1], null);
   }

   private void a(ec<T> var1, long[] var2, long[] var3, long var4, long var6, y var8) {
      this.fj = var2;
      this.fk = var3;
      this.eV = -1L;
      this.ot = -1L;
      this.ou = -1L;
      this.ox = null;
      this.oz = 0;
      this.oA = 0;
      this.oB = 0;
      this.oQ = 0;
      this.oG = -1;
      this.fd = var8;
      this.oy = var1;
      this.oN = var1.eW();
      this.oO = var1.fa();
      this.oP = var1.eX();
      this.eU = var1.bM();
      this.oD = var1.fc();
      this.oE = var1.fe();
      this.oJ = this.oD <= 0;
      this.oK = this.oE <= 0;
      if (this.oJ) {
         this.ot = Long.MAX_VALUE;
      }

      if (this.oK) {
         this.ou = Long.MAX_VALUE;
      }

      this.fp = var4;
      this.fq = var6;
      this.oB = var1.v0(this.pi);
      if (this.oO) {
         this.oH = -1;
      } else {
         this.oz = var1.u1(this.pi);
         if (this.oN) {
            this.oH = this.pi * this.eU;
            this.oA = this.oz + (1 << this.pi) * 1;
         } else {
            this.oH = ec.r1(this.pi) + this.pi * this.eU;
            this.oA = this.oz + ec.r1(this.pi);
         }
      }

      this.pd = false;
      this.pc = false;
      this.fz = false;
      if (this.pi > 3) {
         long var9 = ~(-1L << this.pi);
         int var11 = Long.bitCount(this.fp | ~this.fq & var9);
         long var12 = 1L << this.pi - var11;
         if (this.oO) {
            int var14 = var1.fg().size();
            int var15 = 64 - Long.numberOfLeadingZeros(var14);
            boolean var16 = var14 > (double)var12 * var15 * 2.0;
            if (var16 && this.pi < 50) {
               this.fz = true;
            } else {
               this.fz = false;
            }
         } else {
            if (this.oN) {
               this.pc = var12 < var9;
            } else {
               int var17 = 64 - Long.numberOfLeadingZeros(this.oD) + 1;
               this.pc = this.oD > (double)var12 * var17;
            }

            if (this.oP) {
               this.pd = var12 < var9;
            } else {
               int var18 = 64 - Long.numberOfLeadingZeros(this.oE) + 1;
               this.pd = this.oE > (double)var12 * var18;
            }
         }
      }

      if (this.oO && !this.fz) {
         if (this.pb == null) {
            this.pb = new wN<>();
         }

         this.pb.b(var1.fg(), this.fp, this.fq);
      }
   }

   boolean hasNext() {
      return !this.oJ || !this.oK;
   }

   boolean ft() {
      this.eV = this.y(this.oU ? this.pk : this.pl);
      return this.eV != Long.MAX_VALUE;
   }

   long cK() {
      return this.oO ? this.eV : this.ou;
   }

   t<T> fu() {
      return this.oU ? this.pl : this.pk;
   }

   boolean cG() {
      return this.oO ? this.ox != null : this.eV == this.ou;
   }

   private boolean a(long var1, int var3, t<T> var4) {
      long[] var5 = var4.ae();
      System.arraycopy(this.pj, 0, var5, 0, this.pi);
      aq.a(var1, this.eU, var5);
      if (!this.oy.a(var3, var1, var4, this.fj, this.fk)) {
         return false;
      } else if (this.fd != null && !this.fd.j(var5)) {
         return false;
      } else {
         this.oU = !this.oU;
         return true;
      }
   }

   private boolean a(long var1, et<T> var3, t<T> var4) {
      long var5 = this.eU < 63 ? -1L << this.eU + 1 : 0L;
      long[] var7 = var3.ae();
      aq.a(var1, this.eU, var7);

      for (int var8 = 0; var8 < var7.length; var8++) {
         var7[var8] |= this.pj[var8] & var5;
         if (var7[var8] < this.fj[var8] || var7[var8] > this.fk[var8]) {
            return false;
         }
      }

      if (this.fd != null && !this.fd.j(var7)) {
         return false;
      } else {
         System.arraycopy(var7, 0, var4.ae(), 0, this.pi);
         var4.c(var3.ag());
         this.ox = null;
         this.oU = !this.oU;
         return true;
      }
   }

   private long a(long var1, t<T> var3) {
      while (true) {
         if (var1 == -1L) {
            var1 = this.fp;
         } else {
            var1 = es.a(var1, this.fp, this.fq);
            if (var1 <= this.fp) {
               this.oJ = true;
               return Long.MAX_VALUE;
            }
         }

         if (!this.oO) {
            int var4 = this.oy.m(var1, this.pi);
            if (var4 >= 0 && this.a(var1, var4, var3)) {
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
               return Long.MAX_VALUE;
            }
         }

         if (this.oP) {
            if (this.oy.v1((int)var1) != null) {
               this.oG = (int)var1;
               this.ox = this.oy.v1((int)var1);
               return var1;
            }
         } else {
            int var3 = this.oB;
            int var4 = eb.a(this.oy.eK, var3, this.oE, (int)var1, ec.s0(this.pi), 0);
            if (var4 >= 0) {
               this.oG = var4;
               this.ox = this.oy.v1(var4);
               return var1;
            }
         }
      }
   }

   private long y(t<T> var1) {
      if (this.oy.fa()) {
         this.m(var1);
         return this.eV;
      } else {
         if (!this.oJ && this.ot == this.eV) {
            if (this.pc) {
               this.ot = this.a(this.ot, var1);
            } else if (this.oN) {
               this.z(var1);
            } else {
               this.aa(var1);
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

         return this.ou < this.ot ? this.ou : this.ot;
      }
   }

   private void z(t<T> var1) {
      long var2 = this.ot;

      while (!this.oJ) {
         if (var2 >= 0L) {
            var2++;
         } else {
            var2 = this.fp;
            this.oz = this.oz + (int)(this.fp * 1L);
         }

         if (var2 >= 1 << this.pi) {
            this.oJ = true;
            this.ot = Long.MAX_VALUE;
            break;
         }

         boolean var4 = eb.d(this.oy.eK, this.oz);
         this.oz++;
         if (var4) {
            if (!this.k(var2)) {
               if (var2 > this.fq) {
                  this.oJ = true;
                  this.ot = Long.MAX_VALUE;
                  break;
               }
            } else {
               int var5 = (int)(this.oA + var2 * this.oH);
               if (this.a(var2, var5, var1)) {
                  this.ot = var2;
                  break;
               }
            }
         }
      }
   }

   private void aa(t<T> var1) {
      while (!this.oJ) {
         if (++this.oQ > this.oD) {
            this.oJ = true;
            this.ot = Long.MAX_VALUE;
            break;
         } else {
            int var2 = this.oz;
            long var3 = eb.g(this.oy.eK, var2, ec.r1(this.pi));
            this.oz = this.oz + this.oH;
            if (!this.k(var3)) {
               if (var3 > this.fq) {
                  this.oJ = true;
                  this.ot = Long.MAX_VALUE;
                  break;
               }
            } else if (this.a(var3, var2 + ec.r1(this.pi), var1)) {
               this.ot = var3;
               break;
            }
         }
      }
   }

   private void fv() {
      int var1 = (int)this.ou;
      int var2 = 1 << this.pi;

      while (!this.oK) {
         if (var1 < 0) {
            var1 = (int)this.fp;
         } else {
            var1++;
         }

         if (var1 >= var2) {
            this.oK = true;
            this.ou = Long.MAX_VALUE;
            break;
         }

         if (this.oy.v1(var1) != null) {
            if (!this.k(var1)) {
               if (var1 <= this.fq) {
                  continue;
               }

               this.oK = true;
               this.ou = Long.MAX_VALUE;
               break;
            }

            this.ou = var1;
            this.ox = this.oy.v1(var1);
            break;
         }
      }
   }

   private void fw() {
      while (!this.oK) {
         if (this.oG + 1 >= this.oE) {
            this.oK = true;
            this.ou = Long.MAX_VALUE;
            break;
         } else {
            long var1 = eb.g(this.oy.eK, this.oB, ec.s0(this.pi));
            this.oB = this.oB + ec.s0(this.pi);
            this.oG++;
            if (!this.k(var1)) {
               if (var1 > this.fq) {
                  this.oK = true;
                  this.ou = Long.MAX_VALUE;
                  break;
               }
            } else {
               this.ou = var1;
               this.ox = this.oy.v1(this.oG);
               break;
            }
         }
      }
   }

   private void m(t<T> var1) {
      if (!this.fz) {
         while (this.pb.hasNext()) {
            wK var5 = this.pb.Si();
            this.eV = var5.ao();
            this.ox = ((et)var5.value()).oy;
            if (this.ox != null || this.a(var5.ao(), (et<T>)var5.value(), var1)) {
               return;
            }
         }

         this.eV = Long.MAX_VALUE;
      } else {
         long var2 = this.eV;

         while (var2 == -1L || var2 < this.fq) {
            if (var2 == -1L) {
               var2 = this.fp;
            } else {
               var2 = es.a(var2, this.fp, this.fq);
               if (var2 <= this.fp) {
                  break;
               }
            }

            et var4 = this.oy.v(var2);
            if (var4 != null) {
               this.eV = var2;
               this.ox = var4.oy;
               if (var4.oy != null) {
                  return;
               }

               if (this.a(var2, var4, var1)) {
                  return;
               }
            }
         }

         this.eV = Long.MAX_VALUE;
      }
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }

   public ec<T> fr() {
      return this.ox;
   }

   public ec<T> fs() {
      return this.oy;
   }

   void a(long[] var1, long[] var2, long[] var3, ec<T> var4, y var5) {
      long var6 = 1L << var4.bM();
      long var8 = -1L << var4.bM();
      long var10 = 0L;
      long var12 = 0L;
      if (var6 >= 0L) {
         for (int var14 = 0; var14 < var3.length; var14++) {
            var10 <<= 1;
            var12 <<= 1;
            long var15 = (var3[var14] | var6) & var8;
            if (var1[var14] >= var15) {
               var10 |= 1L;
            }

            if (var2[var14] >= var15) {
               var12 |= 1L;
            }
         }
      } else {
         for (int var17 = 0; var17 < var3.length; var17++) {
            var10 <<= 1;
            var12 <<= 1;
            if (var1[var17] < 0L) {
               var12 |= 1L;
            }

            if (var2[var17] < 0L) {
               var10 |= 1L;
            }
         }
      }

      this.a(var4, var1, var2, var10, var12, var5);
   }
}
