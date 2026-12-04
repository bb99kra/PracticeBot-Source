package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.LinkedList;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public interface Facet<V> {
   @SafeVarargs
   @NotNull
   static <V, F extends Facet<? extends V>> Collection<F> of(@NotNull Supplier<F>... var0) {
      LinkedList var1 = new LinkedList();

      for (Supplier var5 : var0) {
         Facet var6;
         try {
            var6 = (Facet)var5.get();
         } catch (NoClassDefFoundError var8) {
            Knob.logMessage("Skipped facet: %s", var5.getClass().getName());
            continue;
         } catch (Throwable var9) {
            Knob.logError(var9, "Failed facet: %s", var5);
            continue;
         }

         if (!var6.isSupported()) {
            Knob.logMessage("Skipped facet: %s", var6);
         } else {
            var1.add(var6);
            Knob.logMessage("Added facet: %s", var6);
         }
      }

      return var1;
   }

   @Nullable
   static <V, F extends Facet<V>> F of(@Nullable Collection<F> var0, @Nullable V var1) {
      if (var0 != null && var1 != null) {
         for (Facet var3 : var0) {
            try {
               if (var3.isApplicable(var1)) {
                  Knob.logMessage("Selected facet: %s for %s", var3, var1);
                  return (F)var3;
               }

               if (Knob.DEBUG) {
                  Knob.logMessage("Not selecting %s for %s", var3, var1);
               }
            } catch (ClassCastException var5) {
               if (Knob.DEBUG) {
                  Knob.logMessage("Exception while getting facet %s for %s: %s", var3, var1, var5.getMessage());
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   default boolean isSupported() {
      return true;
   }

   default boolean isApplicable(@NotNull V var1) {
      return true;
   }
}
