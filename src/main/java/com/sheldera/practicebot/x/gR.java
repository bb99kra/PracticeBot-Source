package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;

public abstract class gR implements Listener {
   private static final Map<UUID, gR> bfj = new HashMap<>();

   public abstract void pw();

   public abstract void px();

   private static void a(Player var0, gR var1) {
      var1.pw();
      var0.getServer().getPluginManager().registerEvents(var1, NexusCoreAPI.im());
      bfj.put(var0.getUniqueId(), var1);
   }

   public static void b(Player var0, gR var1) {
      if (var1 != null) {
         gR var2 = bfj.get(var0.getUniqueId());
         if (var2 == null) {
            a(var0, var1);
         } else if (var2.getClass() == var1.getClass()) {
            s(var0);
         } else {
            Messaging.a(var0, bfk);
         }
      }
   }

   public static boolean r(Player var0) {
      return bfj.containsKey(var0.getUniqueId());
   }

   public static void s(Player var0) {
      if (r(var0)) {
         gR var1 = bfj.remove(var0.getUniqueId());
         HandlerList.unregisterAll(var1);
         var1.px();
      }
   }

   public static void py() {
      for (Entry var1 : bfj.entrySet()) {
         ((gR)var1.getValue()).px();
         HandlerList.unregisterAll((Listener)var1.getValue());
      }

      bfj.clear();
   }
}
