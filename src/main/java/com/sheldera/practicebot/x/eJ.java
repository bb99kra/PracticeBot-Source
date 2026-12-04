package com.sheldera.practicebot.x;

final class eJ {
   long Nu;
   long Nv;
   final String NB;
   long Nx;
   long Ny;
   long Nz;
   long NA;

   eJ(String var1) {
      this.NB = var1;
   }

   void b(String var1, long var2) {
      if (var1.equals(NC)) {
         this.NA += var2;
      } else if (var1.equals(ND)) {
         this.Nv += var2;
      } else if (var1.equals(NE)) {
         this.Nx += var2;
      } else if (var1.startsWith(NF)) {
         this.Nu += var2;
      } else if (var1.equals(NG)) {
         this.Ny += var2;
      } else if (var1.equals(NH)) {
         this.Nz += var2;
      }
   }

   eI gi() {
      return new eI(this);
   }
}
