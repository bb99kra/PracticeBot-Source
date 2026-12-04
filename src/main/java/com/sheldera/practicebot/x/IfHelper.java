package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import java.util.Objects;
import java.util.function.Consumer;

public class IfHelper {
   private static id bmX;
   private static SchedulerTask bmY;

   IfHelper() {
   }

   public static void a(String var0, Consumer<ig> var1) {
      Objects.requireNonNull(var0);
      if (bmX == null) {
         qm();
      }

      bmX.a(var0, var1);
   }

   public static void b(String var0, Consumer<ig> var1) {
      Objects.requireNonNull(var0);
      if (bmX == null) {
         qm();
      }

      bmX.b(var0, var1);
   }

   private static void qm() {
      if (bmY != null) {
         bmY.cancel();
      }

      bmX = new id();
      bmY = NexusCoreAPI.in().b(bmX, 21L, 20L);
   }

   public static void reset() {
      qm();
   }

   public static void shutdown() {
      if (bmY != null) {
         bmY.cancel();
         bmY = null;
      }
   }
}
