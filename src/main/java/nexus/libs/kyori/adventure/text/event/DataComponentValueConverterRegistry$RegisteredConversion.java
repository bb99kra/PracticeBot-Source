/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$Conversion;

final class DataComponentValueConverterRegistry$RegisteredConversion {
    static final DataComponentValueConverterRegistry$RegisteredConversion NONE = new DataComponentValueConverterRegistry$RegisteredConversion(null, null);
    final Key provider;
    final DataComponentValueConverterRegistry$Conversion<?, ?> conversion;

    DataComponentValueConverterRegistry$RegisteredConversion(Key key, DataComponentValueConverterRegistry$Conversion<?, ?> dataComponentValueConverterRegistry$Conversion) {
        this.provider = key;
        this.conversion = dataComponentValueConverterRegistry$Conversion;
    }
}

