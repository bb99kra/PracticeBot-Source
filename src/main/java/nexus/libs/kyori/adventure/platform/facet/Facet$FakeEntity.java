package nexus.libs.kyori.adventure.platform.facet;

import java.io.Closeable;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$FakeEntity<V, P> extends Closeable, Facet$Position<V, P> {
   void teleport(@NotNull V var1, @Nullable P var2);

   void metadata(int var1, @NotNull Object var2);

   void invisible(boolean var1);

   void health(float var1);

   void name(@NotNull Component var1);

   @Override
   void close();
}
