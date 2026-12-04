package com.sheldera.practicebot.x;

public class ei<T, R> {
   private final eh<T, R>[] pf;
   private int size;

   public ei(ef var1) {
      this.pg = var1;
      this.pf = E.a((Class<eh<T, R>>)eh.class, 64);
      this.size = 0;
   }

   public eh<T, R> c(ec<T> var1) {
      if (!es.a(var1, ef.a(this.pg), ef.b(this.pg), ef.c(this.pg))) {
         return null;
      } else {
         eh var2 = this.pf[this.size++];
         if (var2 == null) {
            var2 = new eh(this.pg, null);
            this.pf[this.size - 1] = var2;
         }

         return var2;
      }
   }

   public eh<T, R> fz() {
      return this.pf[--this.size];
   }
}
