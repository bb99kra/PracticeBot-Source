package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

class ed<T> {
   private final int or;
   private final int os;
   private long eV = -1L;
   private long ot = -1L;
   private long ou = -1L;
   private long[] ov;
   private T ow;
   private ec<T> ox;
   private final ec<T> oy;
   private int oz;
   private int oA;
   private int oB;
   private wJ<et<T>> oC;
   private final int oD;
   private final int oE;
   private int oF = 0;
   private int oG = -1;
   private final int oH;
   private final long[] oI;
   private boolean oJ;
   private boolean oK;

   public ed(ec<T> var1, int var2, long[] var3) {
      this.or = var2;
      this.oy = var1;
      this.oI = var3;
      this.os = var1.bM();
      this.oD = var1.fc();
      this.oE = var1.fe();
      this.oJ = this.oD <= 0;
      this.oK = this.oE <= 0;
      this.oB = var1.v0(var2);
      this.oB = this.oB - (var1.eX() ? 0 : ec.s0(var2));
      if (var1.fa()) {
         this.oC = var1.fg().Sg();
         this.oH = -1;
      } else {
         this.oz = var1.u1(var2);
         if (var1.eW()) {
            this.oH = var2 * this.os;
            this.oA = this.oz + (1 << var2) * 1;
            this.oz--;
         } else {
            this.oH = ec.r1(var2) + var2 * this.os;
            this.oA = this.oz + ec.r1(var2);
            this.oz = this.oz - this.oH;
         }
      }

      if (var3 != null) {
         var1.ae(var3);
      }

      this.eV = this.fm();
   }

   boolean hasNext() {
      return this.eV != -1L;
   }

   void fk() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         this.eV = this.fm();
      }
   }

   long cK() {
      return this.eV;
   }

   boolean cG() {
      return this.oy.fa() ? this.ox != null : this.eV == this.ou;
   }

   private void o(long var1, int var3) {
      if (this.oI != null) {
         long[] var4 = new long[this.or];
         System.arraycopy(this.oI, 0, var4, 0, this.or);
         aq.a(var1, this.os, var4);
         this.ow = this.oy.f(var3, var1, var4);
         this.ov = var4;
      }
   }

   private void a(long var1, et<T> var3) {
      if (this.oI != null) {
         long[] var4 = new long[this.or];
         System.arraycopy(this.oI, 0, var4, 0, this.oI.length);
         aq.a(var1, this.os, var4);
         long var5 = -1L << this.os;
         long[] var7 = var3.ae();

         for (int var8 = 0; var8 < var4.length; var8++) {
            var4[var8] &= var5;
            var4[var8] |= var7[var8];
         }

         this.ov = var3.ae();
      }

      this.ow = (T)var3.ag();
      this.ox = null;
   }

   private long fm() {
      if (this.oy.fa()) {
         this.fn();
         return this.eV;
      } else {
         if (!this.oJ && this.ot == this.eV) {
            if (this.oy.eW()) {
               long var1 = this.eV;
               this.ot = -1L;

               while (!this.oJ) {
                  if (var1 >= 0L) {
                     var1++;
                  } else {
                     var1 = 0L;
                  }

                  if (var1 >= 1 << this.or) {
                     this.oJ = true;
                     break;
                  }

                  this.oz++;
                  if (eb.d(this.oy.eK, this.oz)) {
                     int var3 = (int)(this.oA + var1 * this.oH);
                     this.o(var1, var3);
                     this.ot = var1;
                     break;
                  }
               }
            } else {
               this.ot = -1L;
               if (this.oF >= this.oD) {
                  this.oJ = true;
               } else {
                  this.oz = this.oz + this.oH;
                  long var4 = eb.g(this.oy.eK, this.oz, ec.r1(this.or));
                  this.o(var4, this.oz + ec.r1(this.or));
                  this.ot = var4;
                  this.oF++;
               }
            }
         }

         if (!this.oK && this.ou == this.eV) {
            if (this.oy.eX()) {
               int var5 = (int)this.eV;
               int var2 = 1 << this.or;
               this.ou = -1L;

               while (!this.oK) {
                  if (++var5 >= var2) {
                     this.oK = true;
                     break;
                  }

                  if (this.oy.v1(var5) != null) {
                     this.ou = var5;
                     this.ox = this.oy.v1(var5);
                     break;
                  }
               }
            } else {
               this.ou = -1L;
               if (this.oG + 1 >= this.oE) {
                  this.oK = true;
               } else {
                  this.oB = this.oB + ec.s0(this.or);
                  long var6 = eb.g(this.oy.eK, this.oB, ec.s0(this.or));
                  this.oG++;
                  this.ou = var6;
                  this.ox = this.oy.v1(this.oG);
               }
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

   private void fn() {
      if (this.oC.hasNext()) {
         wK var1 = this.oC.Si();
         long var2 = var1.ao();
         this.eV = var2;
         this.ox = ((et)var1.value()).oy;
         if (this.ox == null) {
            this.a(var1.ao(), (et<T>)var1.value());
         } else {
            this.ow = null;
            this.ov = null;
         }
      } else {
         this.eV = -1L;
      }
   }

   public int fo() {
      return this.oG;
   }

   public long[] fp() {
      return this.ov;
   }

   public T fq() {
      return this.ow;
   }

   public ec<T> fr() {
      return this.ox;
   }

   public ec<T> fs() {
      return this.oy;
   }
}
