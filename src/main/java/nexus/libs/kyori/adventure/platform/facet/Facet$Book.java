package nexus.libs.kyori.adventure.platform.facet;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Book<V, M, B> extends Facet$Message<V, M> {
   @Nullable
   B createBook(@NotNull String var1, @NotNull String var2, @NotNull Iterable<M> var3);

   void openBook(@NotNull V var1, @NotNull B var2);
}
