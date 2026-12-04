package com.sheldera.practicebot.x;

public final class uI {
   private final String dqT;
   private final String dqU;

   public uI(String var1, String var2) {
      this.dqT = normalize(var1);
      this.dqU = normalize(var2);
   }

   public uI(uI var1) {
      this(var1.dqT, var1.dqU);
   }

   public static uI OU() {
      return new uI("", "");
   }

   public String me() {
      return this.dqT;
   }

   public String OV() {
      return this.dqU;
   }

   public boolean OW() {
      return !this.dqT.isBlank() && !this.dqU.isBlank();
   }

   private static String normalize(String var0) {
      return var0 == null ? "" : var0.trim().toLowerCase();
   }
}
