package nexus.libs.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;

public interface Codec$Encoder<D, E, X extends Throwable> {
   @NotNull
   E encode(@NotNull D var1) throws X;
}
