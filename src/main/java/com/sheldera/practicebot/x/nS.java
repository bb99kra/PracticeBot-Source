package com.sheldera.practicebot.x;

record nS(boolean coR, String coS, String coT, String coU) {
   static nS v(String var0, String var1) {
      return new nS(true, null, var0, var1);
   }

   static nS cE(String var0) {
      return new nS(false, var0, null, "");
   }

   public boolean Ar() {
      return this.coR;
   }

   public String As() {
      return this.coS;
   }

   public String At() {
      return this.coT;
   }

   public String Aq() {
      return this.coU;
   }
}
