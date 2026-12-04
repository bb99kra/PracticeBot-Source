package com.sheldera.practicebot.x;

public enum wl {
   dKs,
   dKt,
   dKu,
   dKv;

   public static wl[] RS() {
      return (wl[])dKw.clone();
   }

   public static wl fP(String var0) {
      return Enum.valueOf(wl.class, var0);
   }
}
