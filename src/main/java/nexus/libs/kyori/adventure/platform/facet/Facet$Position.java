package nexus.libs.kyori.adventure.platform.facet;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Position<V, P> extends Facet<V> {
   @Nullable
   P createPosition(@NotNull V var1);

   @NotNull
   P createPosition(double var1, double var3, double var5);
}
