package nexus.libs.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;

public interface Codec$Decoder<D, E, X extends Throwable> {
   @NotNull
   D decode(@NotNull E var1) throws X;
}
