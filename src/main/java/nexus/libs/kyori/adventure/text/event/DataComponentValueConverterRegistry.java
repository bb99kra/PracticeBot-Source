/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$ConversionCache;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$Provider;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$RegisteredConversion;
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
    public static <O extends DataComponentValue> O convert(@NotNull Class<O> clazz, @NotNull Key key, @NotNull DataComponentValue dataComponentValue) {
        if (clazz.isInstance(dataComponentValue)) {
            return (O)((DataComponentValue)clazz.cast(dataComponentValue));
        }
        DataComponentValueConverterRegistry$RegisteredConversion dataComponentValueConverterRegistry$RegisteredConversion = DataComponentValueConverterRegistry$ConversionCache.converter(dataComponentValue.getClass(), clazz);
        if (dataComponentValueConverterRegistry$RegisteredConversion == null) {
            throw new IllegalArgumentException("There is no data holder converter registered to convert from a " + dataComponentValue.getClass() + " instance to a " + clazz + " (on field " + key + ")");
        }
        try {
            return (O)((DataComponentValue)dataComponentValueConverterRegistry$RegisteredConversion.conversion.convert(key, dataComponentValue));
        }
        catch (Exception exception) {
            throw new IllegalStateException("Failed to convert data component value of type " + dataComponentValue.getClass() + " to type " + clazz + " due to an error in a converter provided by " + dataComponentValueConverterRegistry$RegisteredConversion.provider.asString() + "!", exception);
        }
    }

    static /* synthetic */ Set access$000() {
        return PROVIDERS;
    }
}

