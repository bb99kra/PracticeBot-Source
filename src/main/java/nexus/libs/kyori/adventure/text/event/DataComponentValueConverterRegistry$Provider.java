package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

public interface DataComponentValueConverterRegistry$Provider {
   @NotNull
   Key id();

   @NotNull
   Iterable<DataComponentValueConverterRegistry$Conversion<?, ?>> conversions();
}
