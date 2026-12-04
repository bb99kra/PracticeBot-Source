package com.sheldera.practicebot.x;

record nT(boolean coV, String coW, long coX, String coY) {
   static nT b(long var0, String var2) {
      return new nT(true, null, var0, var2);
   }

   static nT cF(String var0) {
      return new nT(false, var0, 0L, "");
   }

   public boolean Ao() {
      return this.coV;
   }

   public String hk() {
      return this.coW;
   }

   public long Ap() {
      return this.coX;
   }

   public String Aq() {
      return this.coY;
   }
}
