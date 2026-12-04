package com.sheldera.practicebot.x;

import org.bukkit.Material;

final class vp {
   private vp() {
   }

   static boolean a(boolean var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      return var0 || var1 || var2 || var3 || var4 || var5;
   }

   static boolean ah(Material var0) {
      return var0 == Material.WATER
         || var0 == Material.BUBBLE_COLUMN
         || var0 == Material.KELP
         || var0 == Material.KELP_PLANT
         || var0 == Material.SEAGRASS
         || var0 == Material.TALL_SEAGRASS;
   }
}
