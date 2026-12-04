package nexus.libs.kyori.adventure.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

public interface Codec<D, E, DX extends Throwable, EX extends Throwable> {
   @NotNull
   static <D, E, DX extends Throwable, EX extends Throwable> Codec<D, E, DX, EX> codec(
      @NotNull Codec$Decoder<D, E, DX> var0, @NotNull Codec$Encoder<D, E, EX> var1
   ) {
      return new Codec$1(var0, var1);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static <D, E, DX extends Throwable, EX extends Throwable> Codec<D, E, DX, EX> of(
      @NotNull Codec$Decoder<D, E, DX> var0, @NotNull Codec$Encoder<D, E, EX> var1
   ) {
      return new Codec$2(var0, var1);
   }

   @NotNull
   D decode(@NotNull E var1) throws DX;

   @NotNull
   E encode(@NotNull D var1) throws EX;
}
