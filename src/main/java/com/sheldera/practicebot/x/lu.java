package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;

public final class lu {
   private static volatile lv bOa;

   private lu() {
   }

   public static void a(lv var0) {
      bOa = var0;
   }

   public static boolean open(ja var0, jj var1, Player var2) {
      lv var3 = bOa;
      return var3 != null && var3.open(var0, var1, var2);
   }
}
