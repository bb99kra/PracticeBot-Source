package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public final class uj {
   private static final long doD = 20L;
   private static final Set<String> doE = ConcurrentHashMap.newKeySet();

   private uj() {
   }

   public static void a(PracticeBotPlugin var0, ud var1, Location var2) {
      a(var0, var1, var2, null);
   }

   public static void a(PracticeBotPlugin var0, ud var1, Location var2, UUID var3) {
      if (var0 != null && var1 != null && var2 != null && var0.Bi() && var0.Br() && var0.BE().e(var1)) {
         String var4 = var1.NU().id() + ":" + var1.mY();
         if (doE.add(var4)) {
            UUID var5 = var3;
            if (var3 == null && var1.jw() instanceof Player var6) {
               Player var8 = var6.getKiller();
               if (var8 != null) {
                  var5 = var8.getUniqueId();
               }
            }

            var0.BE().b(var1, var5);
            var0.BD().b(var2, () -> {
               try {
                  if (var0.isEnabled() && var0.Br() && var0.BE().e(var1)) {
                     var0.BE().d(var1);
                  }
               } finally {
                  doE.remove(var4);
               }
            }, 20L);
         }
      }
   }
}
