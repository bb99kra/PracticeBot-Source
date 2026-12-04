package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.npc.nexus.NexusNpcBackend;
import org.bukkit.entity.Player;

public final class uk {
   private static volatile uh doy;

   private uk() {
   }

   public static uh NU() {
      uh var0 = doy;
      if (var0 == null) {
         throw new IllegalStateException("NPC provider has not been initialized");
      } else {
         return var0;
      }
   }

   public static ul Oa() {
      return new ul(NU());
   }

   public static boolean ir() {
      uh var0 = doy;
      return var0 != null && var0.isReady();
   }

   public static String Ob() {
      uh var0 = doy;
      return var0 == null ? "none" : var0.pluginName();
   }

   public static void applyPlayerRotation(Player var0, float var1, float var2) {
      uh var3 = doy;
      if (var3 == null) {
         var0.setRotation(var1, var2);
      } else {
         var3.applyPlayerRotation(var0, var1, var2);
      }
   }

   public static synchronized boolean b(PracticeBotPlugin var0) {
      if (doy != null && doy.isReady()) {
         return true;
      } else {
         NexusNpcBackend var1 = new NexusNpcBackend();
         if (!var1.isReady()) {
            return false;
         } else {
            var1.initialize(var0);
            doy = var1;
            return true;
         }
      }
   }

   public static synchronized void reset() {
      doy = null;
   }
}
