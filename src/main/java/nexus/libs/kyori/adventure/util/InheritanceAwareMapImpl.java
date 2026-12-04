/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.util;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class InheritanceAwareMapImpl<C, V>
implements InheritanceAwareMap<C, V> {
    private static final Object NONE = new Object();
    static final InheritanceAwareMapImpl EMPTY = new InheritanceAwareMapImpl(false, Collections.emptyMap());
    private final Map<Class<? extends C>, V> declaredValues;
    private final boolean strict;
    private final transient ConcurrentMap<Class<? extends C>, Object> cache = new ConcurrentHashMap<Class<? extends C>, Object>();

    InheritanceAwareMapImpl(boolean bl2, Map<Class<? extends C>, V> map) {
        this.strict = bl2;
        this.declaredValues = map;
    }

    @Override
    public boolean containsKey(@NotNull Class<? extends C> clazz) {
        return this.get(clazz) != null;
    }

    @Override
    @Nullable
    public V get(@NotNull Class<? extends C> clazz2) {
        Object object = this.cache.computeIfAbsent(clazz2, clazz -> {
            V v2 = this.declaredValues.get(clazz);
            if (v2 != null) {
                return v2;
            }
            for (Map.Entry<Class<C>, V> entry : this.declaredValues.entrySet()) {
                if (!entry.getKey().isAssignableFrom((Class<?>)clazz)) continue;
                return entry.getValue();
            }
            return NONE;
        });
        return (V)(object == NONE ? null : object);
    }

    @Override
    @NotNull
    public InheritanceAwareMap<C, V> with(@NotNull Class<? extends C> clazz, @NotNull V v2) {
        if (Objects.equals(this.declaredValues.get(clazz), v2)) {
            return this;
        }
        if (this.strict) {
            InheritanceAwareMapImpl.validateNoneInHierarchy(clazz, this.declaredValues);
        }
        LinkedHashMap<Class<C>, V> linkedHashMap = new LinkedHashMap<Class<C>, V>(this.declaredValues);
        linkedHashMap.put(clazz, v2);
        return new InheritanceAwareMapImpl<C, V>(this.strict, Collections.unmodifiableMap(linkedHashMap));
    }

    @Override
    @NotNull
    public InheritanceAwareMap<C, V> without(@NotNull Class<? extends C> clazz) {
        if (!this.declaredValues.containsKey(clazz)) {
            return this;
        }
        LinkedHashMap<Class<C>, V> linkedHashMap = new LinkedHashMap<Class<C>, V>(this.declaredValues);
        linkedHashMap.remove(clazz);
        return new InheritanceAwareMapImpl<C, V>(this.strict, Collections.unmodifiableMap(linkedHashMap));
    }

    private static void validateNoneInHierarchy(Class<?> clazz, Map<? extends Class<?>, ?> map) {
        for (Class<?> clazz2 : map.keySet()) {
            InheritanceAwareMapImpl.testHierarchy(clazz2, clazz);
        }
    }

    private static void testHierarchy(Class<?> clazz, Class<?> clazz2) {
        if (!clazz.equals(clazz2) && (clazz.isAssignableFrom(clazz2) || clazz2.isAssignableFrom(clazz))) {
            throw new IllegalArgumentException("Conflict detected between already registered type " + clazz + " and newly registered type " + clazz2 + "! Types in a strict inheritance-aware map must not share a common hierarchy!");
        }
    }

    static /* synthetic */ void access$000(Class clazz, Map map) {
        InheritanceAwareMapImpl.validateNoneInHierarchy(clazz, map);
    }

    static /* synthetic */ boolean access$100(InheritanceAwareMapImpl inheritanceAwareMapImpl) {
        return inheritanceAwareMapImpl.strict;
    }

    static /* synthetic */ Map access$200(InheritanceAwareMapImpl inheritanceAwareMapImpl) {
        return inheritanceAwareMapImpl.declaredValues;
    }
}

