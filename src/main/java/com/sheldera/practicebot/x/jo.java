package com.sheldera.practicebot.x;

import java.util.EnumSet;
import java.util.Set;

public enum jo {
   CAPE(0),
   HAT(6),
   JACKET(1),
   LEFT_PANTS(4),
   LEFT_SLEEVE(2),
   RIGHT_PANTS(5),
   RIGHT_SLEEVE(3);

   int flag;

   private jo(int var3) {
      this.flag = 1 << var3;
   }

   public static Set<jo> fromByte(byte var0) {
      EnumSet var1 = EnumSet.noneOf(jo.class);

      for (jo var5 : values()) {
         if ((var0 & var5.flag) == 0) {
            var1.add(var5);
         }
      }

      return var1;
   }

   public static byte toByte(Set<jo> var0) {
      byte var1 = 0;

      for (jo var3 : var0) {
         var1 = (byte)(var1 | var3.flag);
      }

      return var1;
   }
}
