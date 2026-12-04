/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$Conversion;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$Provider;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry$RegisteredConversion;
import org.jetbrains.annotations.Nullable;

final class DataComponentValueConverterRegistry$ConversionCache {
    private static final ConcurrentMap<Class<?>, ConcurrentMap<Class<?>, DataComponentValueConverterRegistry$RegisteredConversion>> CACHE = new ConcurrentHashMap();
    private static final Map<Class<?>, Set<DataComponentValueConverterRegistry$RegisteredConversion>> CONVERSIONS = DataComponentValueConverterRegistry$ConversionCache.collectConversions();

    DataComponentValueConverterRegistry$ConversionCache() {
    }

    private static Map<Class<?>, Set<DataComponentValueConverterRegistry$RegisteredConversion>> collectConversions() {
        ConcurrentHashMap<Class, Set> concurrentHashMap = new ConcurrentHashMap<Class, Set>();
        for (DataComponentValueConverterRegistry$Provider object : DataComponentValueConverterRegistry.access$000()) {
            Key key = Objects.requireNonNull(object.id(), () -> "ID of provider " + object + " is null");
            for (DataComponentValueConverterRegistry$Conversion<?, ?> dataComponentValueConverterRegistry$Conversion : object.conversions()) {
                concurrentHashMap.computeIfAbsent(dataComponentValueConverterRegistry$Conversion.source(), clazz -> ConcurrentHashMap.newKeySet()).add(new DataComponentValueConverterRegistry$RegisteredConversion(key, dataComponentValueConverterRegistry$Conversion));
            }
        }
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            entry.setValue(Collections.unmodifiableSet((Set)entry.getValue()));
        }
        return new ConcurrentHashMap(concurrentHashMap);
    }

    static DataComponentValueConverterRegistry$RegisteredConversion compute(Class<?> clazz, Class<?> clazz2) {
        Class clazz3;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(clazz);
        while ((clazz3 = (Class)arrayDeque.poll()) != null) {
            Set<DataComponentValueConverterRegistry$RegisteredConversion> set = CONVERSIONS.get(clazz3);
            if (set != null) {
                DataComponentValueConverterRegistry$RegisteredConversion dataComponentValueConverterRegistry$RegisteredConversion = null;
                for (DataComponentValueConverterRegistry$RegisteredConversion dataComponentValueConverterRegistry$RegisteredConversion2 : set) {
                    Class<?> clazz4 = dataComponentValueConverterRegistry$RegisteredConversion2.conversion.destination();
                    if (clazz2.equals(clazz4)) {
                        return dataComponentValueConverterRegistry$RegisteredConversion2;
                    }
                    if (!clazz2.isAssignableFrom(clazz4) || dataComponentValueConverterRegistry$RegisteredConversion != null && !clazz4.isAssignableFrom(dataComponentValueConverterRegistry$RegisteredConversion.conversion.destination())) continue;
                    dataComponentValueConverterRegistry$RegisteredConversion = dataComponentValueConverterRegistry$RegisteredConversion2;
                }
                if (dataComponentValueConverterRegistry$RegisteredConversion != null) {
                    return dataComponentValueConverterRegistry$RegisteredConversion;
                }
            }
            DataComponentValueConverterRegistry$ConversionCache.addSupertypes(clazz3, arrayDeque);
        }
        return DataComponentValueConverterRegistry$RegisteredConversion.NONE;
    }

    private static void addSupertypes(Class<?> clazz, Deque<Class<?>> deque) {
        if (clazz.getSuperclass() != null) {
            deque.add(clazz.getSuperclass());
        }
        deque.addAll(Arrays.asList(clazz.getInterfaces()));
    }

    @Nullable
    static DataComponentValueConverterRegistry$RegisteredConversion converter(Class<? extends DataComponentValue> clazz2, Class<? extends DataComponentValue> clazz4) {
        DataComponentValueConverterRegistry$RegisteredConversion dataComponentValueConverterRegistry$RegisteredConversion = CACHE.computeIfAbsent(clazz2, clazz -> new ConcurrentHashMap()).computeIfAbsent(clazz4, clazz3 -> DataComponentValueConverterRegistry$ConversionCache.compute(clazz2, clazz4));
        if (dataComponentValueConverterRegistry$RegisteredConversion == DataComponentValueConverterRegistry$RegisteredConversion.NONE) {
            return null;
        }
        return dataComponentValueConverterRegistry$RegisteredConversion;
    }
}

