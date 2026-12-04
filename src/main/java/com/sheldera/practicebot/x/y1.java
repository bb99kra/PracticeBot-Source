package com.sheldera.practicebot.x;

public class y1<T> {
   private T dC;

   public y1() {
      this.dC = null;
   }

   public y1(T var1) {
      this.dC = (T)var1;
   }

   public y1<T> o(T var1) {
      this.dC = (T)var1;
      return this;
   }

   public T get() {
      return this.dC;
   }
}
