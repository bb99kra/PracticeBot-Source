package nexus.libs.kyori.adventure.platform.facet;

import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Title<V, M, C, T> extends Facet$Message<V, M> {
   int PROTOCOL_ACTION_BAR = 310;
   long MAX_SECONDS = 461168601842738790L;

   @NotNull
   C createTitleCollection();

   void contributeTitle(@NotNull C var1, @NotNull M var2);

   void contributeSubtitle(@NotNull C var1, @NotNull M var2);

   void contributeTimes(@NotNull C var1, int var2, int var3, int var4);

   @Nullable
   T completeTitle(@NotNull C var1);

   void showTitle(@NotNull V var1, @NotNull T var2);

   void clearTitle(@NotNull V var1);

   void resetTitle(@NotNull V var1);

   default int toTicks(@Nullable Duration var1) {
      if (var1 != null && !var1.isNegative()) {
         return var1.getSeconds() > 461168601842738790L ? Integer.MAX_VALUE : (int)(var1.getSeconds() * 20L + var1.getNano() / 50000000);
      } else {
         return -1;
      }
   }
}
