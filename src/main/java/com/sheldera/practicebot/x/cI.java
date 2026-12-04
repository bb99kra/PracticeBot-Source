package com.sheldera.practicebot.x;

public enum cI {
   la,
   lb,
   lc;

   public static cI[] dJ() {
      return (cI[])ld.clone();
   }

   public static cI d(String var0) {
      return Enum.valueOf(cI.class, var0);
   }
}
