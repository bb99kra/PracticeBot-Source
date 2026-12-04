package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;

public final class DataComponentValueConverterRegistry {
   private static final Set<DataComponentValueConverterRegistry$Provider> PROVIDERS = Services.services(DataComponentValueConverterRegistry$Provider.class);

   private DataComponentValueConverterRegistry() {
   }

   public static Set<Key> knownProviders() {
      return Collections.unmodifiableSet(PROVIDERS.stream().map(DataComponentValueConverterRegistry$Provider::id).collect(Collectors.toSet()));
   }

   @NotNull
   public static <O extends DataComponentValue> O convert(@NotNull Class<O> var0, @NotNull Key var1, @NotNull DataComponentValue var2) {
      if (var0.isInstance(var2)) {
         return (O)var0.cast(var2);
      } else {
         DataComponentValueConverterRegistry$RegisteredConversion var3 = DataComponentValueConverterRegistry$ConversionCache.converter(
            (Class<? extends DataComponentValue>)var2.getClass(), var0
         );
         if (var3 == null) {
            throw new IllegalArgumentException(
               "There is no data holder converter registered to convert from a " + var2.getClass() + " instance to a " + var0 + " (on field " + var1 + ")"
            );
         } else {
            try {
               return (O)((DataComponentValueConverterRegistry$Conversion<DataComponentValue, ?>)var3.conversion).convert(var1, var2);
            } catch (Exception var5) {
               throw new IllegalStateException(
                  "Failed to convert data component value of type "
                     + var2.getClass()
                     + " to type "
                     + var0
                     + " due to an error in a converter provided by "
                     + var3.provider.asString()
                     + "!",
                  var5
               );
            }
         }
      }
   }
}
