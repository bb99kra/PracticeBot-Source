package com.sheldera.practicebot.x;

class en<T> {
   private final ej<T>[] pE;
   private int size;

   public en(em var1) {
      this.pF = var1;
      this.size = 0;
      this.pE = (ej<T>[])E.a(ej.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public boolean d(ec<T> var1) {
      if (!es.a(var1, em.a(this.pF), em.b(this.pF), em.c(this.pF))) {
         return false;
      } else {
         if (em.d(this.pF) != null) {
            long var2 = -1L << var1.bM() + 1;

            for (int var4 = 0; var4 < em.a(this.pF).length; var4++) {
               em.a(this.pF)[var4] &= var2;
            }

            if (var1.bM() < 63 && !em.d(this.pF).a(var1.bM() + 1, em.a(this.pF))) {
               return false;
            }
         }

         ej var5 = this.pE[this.size++];
         if (var5 == null) {
            var5 = new ej(em.e(this.pF), em.a(this.pF));
            this.pE[this.size - 1] = var5;
         }

         var5.a(em.b(this.pF), em.c(this.pF), em.a(this.pF), var1, em.d(this.pF));
         return true;
      }
   }

   public ej<T> fD() {
      return this.pE[this.size - 1];
   }

   public ej<T> fE() {
      return this.pE[--this.size];
   }
}
