package com.sheldera.practicebot.x;

public enum du {
   mD,
   mE,
   mF;

   public static du[] ew() {
      return (du[])mG.clone();
   }

   public static du f(String var0) {
      return Enum.valueOf(du.class, var0);
   }
}
