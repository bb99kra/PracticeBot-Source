package com.sheldera.practicebot.x;

record nV(boolean cpE, String cpF, long cpG, String cpH) {
   static nV c(long var0, String var2) {
      return new nV(true, null, var0, var2);
   }

   static nV cH(String var0) {
      return new nV(false, var0, 0L, "");
   }

   public boolean Ao() {
      return this.cpE;
   }

   public String hk() {
      return this.cpF;
   }

   public long Ap() {
      return this.cpG;
   }

   public String Aq() {
      return this.cpH;
   }
}
