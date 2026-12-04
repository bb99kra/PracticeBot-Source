package com.sheldera.practicebot.x;

public class ee<T> {
   private static final long oL = Long.MAX_VALUE;
   private final int oM;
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
   private wJ<et<T>> oC;
   private int oD;
   private int oE;
   private int oQ = 0;
   private int oG = -1;
   private int oH;
   private final long[] oR;
   private y fd;
   private final t<T> oS;
   private final t<T> oT;
   private boolean oU;
   private final long oV;

   public ee(int var1, long[] var2) {
      this.oM = var1;
      this.oV = (1L << var1) - 1L;
      this.oR = var2;
      this.oS = new t<>(new long[var1], null);
      this.oT = new t<>(new long[var1], null);
   }

   private void a(ec<T> var1, y var2) {
      this.eV = -1L;
      this.ox = null;
      this.oz = 0;
      this.oA = 0;
      this.oB = 0;
      this.oQ = 0;
      this.oG = -1;
      this.fd = var2;
      this.oy = var1;
      this.oN = var1.eW();
      this.oO = var1.fa();
      this.oP = var1.eX();
      this.eU = var1.bM();
      this.oD = var1.fc();
      this.oE = var1.fe();
      this.ot = this.oD > 0 ? -1L : Long.MAX_VALUE;
      this.ou = this.oE > 0 ? -1L : Long.MAX_VALUE;
      this.oB = var1.v0(this.oM);
      if (this.oO) {
         this.oH = -1;
         if (this.oC == null) {
            this.oC = new wJ<>();
         }

         this.oC.a(var1.fg());
      } else {
         this.oz = var1.u1(this.oM);
         if (this.oN) {
            this.oH = this.oM * this.eU;
            this.oA = this.oz + (1 << this.oM) * 1;
         } else {
            this.oH = ec.r1(this.oM) + this.oM * this.eU;
            this.oA = this.oz + ec.r1(this.oM);
         }
      }
   }

   boolean ft() {
      this.eV = this.y(this.oU ? this.oS : this.oT);
      return this.eV != Long.MAX_VALUE;
   }

   long cK() {
      return this.oO ? this.eV : this.ou;
   }

   t<T> fu() {
      return this.oU ? this.oT : this.oS;
   }

   boolean cG() {
      return this.oO ? this.ox != null : this.eV == this.ou;
   }

   private boolean a(long var1, int var3, t<T> var4) {
      long[] var5 = var4.ae();
      System.arraycopy(this.oR, 0, var5, 0, this.oM);
      aq.a(var1, this.eU, var5);
      var4.c(this.oy.f(var3, var1, var5));
      if (this.fd != null && !this.fd.j(var5)) {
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
         var7[var8] |= this.oR[var8] & var5;
      }

      if (this.fd != null && !this.fd.j(var7)) {
         return false;
      } else {
         System.arraycopy(var7, 0, var4.ae(), 0, this.oM);
         var4.c(var3.ag());
         this.ox = null;
         this.oU = !this.oU;
         return true;
      }
   }

   private boolean b(long var1, ec<T> var3) {
      aq.a(var1, this.eU, this.oR);
      var3.ae(this.oR);
      return this.fd == null || this.fd.a(var3.bM() + 1, this.oR);
   }

   private long y(t<T> var1) {
      if (this.oy.fa()) {
         this.m(var1);
         return this.eV;
      } else {
         if (this.ot != Long.MAX_VALUE && this.ot == this.eV) {
            if (this.oN) {
               this.z(var1);
            } else {
               this.aa(var1);
            }
         }

         if (this.ou != Long.MAX_VALUE && this.ou == this.eV) {
            if (this.oP) {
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

      while (true) {
         if (++var2 > this.oV) {
            this.ot = Long.MAX_VALUE;
            break;
         }

         boolean var4 = eb.d(this.oy.eK, this.oz);
         this.oz++;
         if (var4) {
            int var5 = (int)(this.oA + var2 * this.oH);
            if (this.a(var2, var5, var1)) {
               this.ot = var2;
               break;
            }
         }
      }
   }

   private void aa(t<T> var1) {
      while (true) {
         if (++this.oQ > this.oD) {
            this.ot = Long.MAX_VALUE;
         } else {
            int var2 = this.oz;
            long var3 = eb.g(this.oy.eK, var2, ec.r1(this.oM));
            this.oz = this.oz + this.oH;
            if (!this.a(var3, var2 + ec.r1(this.oM), var1)) {
               continue;
            }

            this.ot = var3;
         }

         return;
      }
   }

   private void fv() {
      int var1 = (int)this.ou;

      while (true) {
         if (++var1 > this.oV) {
            this.ou = Long.MAX_VALUE;
            break;
         }

         ec var2 = this.oy.v1(var1);
         if (var2 != null && this.b(var1, var2)) {
            this.ou = var1;
            this.ox = var2;
            break;
         }
      }
   }

   private void fw() {
      while (true) {
         if (this.oG + 1 >= this.oE) {
            this.ou = Long.MAX_VALUE;
         } else {
            long var1 = eb.g(this.oy.eK, this.oB, ec.s0(this.oM));
            this.oB = this.oB + ec.s0(this.oM);
            this.oG++;
            ec var3 = this.oy.v1(this.oG);
            if (!this.b(var1, var3)) {
               continue;
            }

            this.ou = var1;
            this.ox = var3;
         }

         return;
      }
   }

   private void m(t<T> var1) {
      while (this.oC.hasNext()) {
         wK var2 = this.oC.Si();
         this.eV = var2.ao();
         this.ox = ((et)var2.value()).oy;
         if (this.ox == null ? this.a(var2.ao(), (et<T>)var2.value(), var1) : this.b(var2.ao(), this.ox)) {
            return;
         }
      }

      this.eV = Long.MAX_VALUE;
   }

   public ec<T> fr() {
      return this.ox;
   }

   public ec<T> fs() {
      return this.oy;
   }

   void b(ec<T> var1, y var2) {
      this.a(var1, var2);
   }
}
