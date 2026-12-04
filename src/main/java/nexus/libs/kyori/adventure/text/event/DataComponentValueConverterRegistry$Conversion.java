package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface DataComponentValueConverterRegistry$Conversion<I, O> extends Examinable {
   @NotNull
   static <I1, O1> DataComponentValueConverterRegistry$Conversion<I1, O1> convert(
      @NotNull Class<I1> var0, @NotNull Class<O1> var1, @NotNull BiFunction<Key, I1, O1> var2
   ) {
      return new DataComponentValueConversionImpl(Objects.requireNonNull(var0, "src"), Objects.requireNonNull(var1, "dst"), Objects.requireNonNull(var2, "op"));
   }

   @Contract(
      pure = true
   )
   @NotNull
   Class<I> source();

   @Contract(
      pure = true
   )
   @NotNull
   Class<O> destination();

   @NotNull
   O convert(@NotNull Key var1, @NotNull I var2);
}
