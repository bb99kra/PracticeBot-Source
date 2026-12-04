package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Message<V, M> extends Facet<V> {
   int PROTOCOL_HEX_COLOR = 713;
   int PROTOCOL_JSON = 5;

   @Nullable
   M createMessage(@NotNull V var1, @NotNull Component var2);
}
