/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$Conversion;
import org.jetbrains.annotations.NotNull;

public interface DataComponentValueConverterRegistry$Provider {
    @NotNull
    public Key id();

    @NotNull
    public Iterable<DataComponentValueConverterRegistry$Conversion<?, ?>> conversions();
}

