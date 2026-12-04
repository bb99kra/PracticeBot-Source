package nexus.libs.kyori.adventure.platform.facet;

import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Knob {
   private static final String NAMESPACE = "net.kyo".concat("ri.adventure");
   public static final boolean DEBUG = isEnabled("debug", false);
   private static final Set<Object> UNSUPPORTED = new CopyOnWriteArraySet<>();
   public static volatile Consumer<String> OUT = System.out::println;
   public static volatile BiConsumer<String, Throwable> ERR = (var0, var1) -> {
      System.err.println(var0);
      if (var1 != null) {
         var1.printStackTrace(System.err);
      }
   };

   private Knob() {
   }

   public static boolean isEnabled(@NotNull String var0, boolean var1) {
      return System.getProperty(NAMESPACE + "." + var0, Boolean.toString(var1)).equalsIgnoreCase("true");
   }

   public static void logError(@Nullable Throwable var0, @NotNull String var1, @NotNull Object... var2) {
      if (DEBUG) {
         ERR.accept(String.format(var1, var2), var0);
      }
   }

   public static void logMessage(@NotNull String var0, @NotNull Object... var1) {
      if (DEBUG) {
         OUT.accept(String.format(var0, var1));
      }
   }

   public static void logUnsupported(@NotNull Object var0, @NotNull Object var1) {
      if (DEBUG && UNSUPPORTED.add(var1)) {
         OUT.accept(String.format("Unsupported value '%s' for facet: %s", var1, var0));
      }
   }
}
