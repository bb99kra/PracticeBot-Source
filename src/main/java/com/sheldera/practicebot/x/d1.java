package com.sheldera.practicebot.x;

class d1<T> implements bu {
   private final ae<T> bU;

   private d1(ae<T> var1) {
      this.bU = var1;
   }

   @Override
   public boolean hasNext() {
      return this.bU.hasNext();
   }

   public long[] E() {
      return this.bU.ai();
   }

   @Override
   public void remove() {
      this.bU.remove();
   }

   @Override
   public boolean B() {
      return this.bU.hasNext();
   }

   @Override
   public long[] ai() {
      return this.bU.ai();
   }
}
