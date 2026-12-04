package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Key;

final class DataComponentValueConverterRegistry$RegisteredConversion {
   static final DataComponentValueConverterRegistry$RegisteredConversion NONE = new DataComponentValueConverterRegistry$RegisteredConversion(null, null);
   final Key provider;
   final DataComponentValueConverterRegistry$Conversion<?, ?> conversion;

   DataComponentValueConverterRegistry$RegisteredConversion(Key var1, DataComponentValueConverterRegistry$Conversion<?, ?> var2) {
      this.provider = var1;
      this.conversion = var2;
   }
}
