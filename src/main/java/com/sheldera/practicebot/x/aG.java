package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.NoSuchElementException;

class aG<T> extends aH<T, v<T>> {
   private v<T>[] gi;
   private v<T> gj;
   private double[] gk;
   private int size;
   private double gl;
   private final int gm;
   private long[] gn;

   aG(aF var1, int var2) {
      this.go = var1;
      this.size = 0;
      this.gl = Double.MAX_VALUE;
      this.gj = new v(new long[var2], null, -1.0);
      this.gm = var2;
   }

   private v<T> cq() {
      return new v(new long[this.gm], null, 1.0);
   }

   void e(int var1, long[] var2) {
      this.size = 0;
      this.gn = var2;
      this.gl = Double.MAX_VALUE;
      if (this.gi == null) {
         this.gi = (v<T>[])E.a(v.class, var1);
         this.gk = new double[var1];

         for (int var3 = 0; var3 < this.gi.length; var3++) {
            this.gi[var3] = this.cq();
         }
      }

      if (var1 != this.gi.length) {
         int var5 = this.gi.length;
         this.gi = (v<T>[])Arrays.copyOf(this.gi, var1);
         this.gk = new double[var1];

         for (int var4 = var5; var4 < var1; var4++) {
            this.gi[var4] = this.cq();
         }
      }
   }

   v<T> cr() {
      v var1 = this.gj;
      this.gj = null;
      return var1;
   }

   @Override
   void v(t<T> var1) {
      if (this.gj == null) {
         this.gj = (v<T>)var1;
      }
   }

   @Override
   void w(t<T> var1) {
      v var2 = (v)var1;
      double var3 = aF.a(this.go).a(this.gn, var2.ae());
      var2.b(var3);
      if (var3 < this.gl || var3 <= this.gl && this.size < this.gi.length) {
         boolean var5 = this.a(var2);
         if (var5) {
            double var6 = this.gl;
            this.gl = this.gk[this.size - 1];
            aF.b(this.go).c(this.gl);
            if (this.gm < 6 || this.gi.length > 1 || var6 / this.gl > 1.1) {
               aF.a(this.go).a(this.gl, this.gn, aF.c(this.go), aF.d(this.go));
            }
         }

         if (this.gj == var2) {
            this.gj = this.cq();
         }
      } else {
         this.gj = var2;
      }
   }

   private boolean a(v<T> var1) {
      if (this.size == 0) {
         this.gj = this.gi[this.size];
         this.gi[this.size] = var1;
         this.gk[this.size] = var1.bb();
         this.size++;
         return this.size == this.gi.length;
      } else if (var1.bb() > this.gk[this.size - 1] && this.size == this.gk.length) {
         throw new UnsupportedOperationException(var1.bb() + " > " + this.gk[this.size - 1]);
      } else {
         if (this.size == this.gi.length) {
            for (int var2 = this.size - 1; var2 >= -1; var2--) {
               if (var2 == -1 || this.gk[var2] < var1.bb()) {
                  this.gj = this.gi[this.size - 1];

                  for (int var3 = this.size - 2; var3 >= var2 + 1; var3--) {
                     this.gi[var3 + 1] = this.gi[var3];
                     this.gk[var3 + 1] = this.gk[var3];
                  }

                  this.gi[var2 + 1] = var1;
                  this.gk[var2 + 1] = var1.bb();
                  return true;
               }
            }
         } else {
            for (int var4 = this.size - 1; var4 >= -1; var4--) {
               if (var4 == -1 || this.gk[var4] < var1.bb()) {
                  this.gj = this.gi[this.size];

                  for (int var5 = this.size - 1; var5 >= var4 + 1; var5--) {
                     this.gi[var5 + 1] = this.gi[var5];
                     this.gk[var5 + 1] = this.gk[var5];
                  }

                  this.gi[var4 + 1] = var1;
                  this.gk[var4 + 1] = var1.bb();
                  this.size++;
                  if (this.size == this.gi.length) {
                     return true;
                  }

                  return false;
               }
            }
         }

         throw new IllegalStateException();
      }
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public boolean isEmpty() {
      return this.size() == 0;
   }

   @Override
   public void clear() {
      this.size = 0;
   }

   public v<T> bb(int var1) {
      if (var1 >= 0 && var1 < this.size) {
         return this.gi[var1];
      } else {
         throw new NoSuchElementException();
      }
   }

   v<T> cs() {
      return this.gj;
   }

   @Override
   boolean m(long[] var1, int var2) {
      long var3 = -1L << var2;
      long var5 = ~var3;
      long[] var7 = new long[var1.length];

      for (int var8 = 0; var8 < var7.length; var8++) {
         long var9 = var1[var8] & var3;
         long var11 = var1[var8] | var5;
         var7[var8] = var9 > this.gn[var8] ? var9 : (var11 < this.gn[var8] ? var11 : this.gn[var8]);
      }

      return aF.a(this.go).a(this.gn, var7) <= this.gl;
   }
}
