package com.sheldera.practicebot.x;

import java.util.function.BiConsumer;
import org.bukkit.entity.Player;

public final class lr {
   private static volatile BiConsumer<String, Player> bNQ;

   private lr() {
   }

   public static void b(BiConsumer<String, Player> var0) {
      bNQ = var0;
   }

   public static void d(String var0, Player var1) {
      BiConsumer var2 = bNQ;
      if (var2 != null) {
         var2.accept(var0, var1);
      }
   }
}
