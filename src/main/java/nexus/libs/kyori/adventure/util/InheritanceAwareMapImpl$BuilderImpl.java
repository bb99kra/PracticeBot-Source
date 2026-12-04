/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap$Builder;
import nexus.libs.kyori.adventure.util.InheritanceAwareMapImpl;
import org.jetbrains.annotations.NotNull;

final class InheritanceAwareMapImpl$BuilderImpl<C, V>
implements InheritanceAwareMap$Builder<C, V> {
    private boolean strict;
    private final Map<Class<? extends C>, V> values = new LinkedHashMap<Class<? extends C>, V>();

    InheritanceAwareMapImpl$BuilderImpl() {
    }

    @Override
    @NotNull
    public InheritanceAwareMap<C, V> build() {
        return new InheritanceAwareMapImpl<C, V>(this.strict, Collections.unmodifiableMap(new LinkedHashMap<Class<? extends C>, V>(this.values)));
    }

    @Override
    @NotNull
    public InheritanceAwareMap$Builder<C, V> strict(boolean bl2) {
        if (bl2 && !this.strict) {
            for (Class<? extends C> clazz : this.values.keySet()) {
                InheritanceAwareMapImpl.access$000(clazz, this.values);
            }
        }
        this.strict = bl2;
        return this;
    }

    @Override
    @NotNull
    public InheritanceAwareMap$Builder<C, V> put(@NotNull Class<? extends C> clazz, @NotNull V v2) {
        if (this.strict) {
            InheritanceAwareMapImpl.access$000(clazz, this.values);
        }
        this.values.put(Objects.requireNonNull(clazz, "clazz"), Objects.requireNonNull(v2, "value"));
        return this;
    }

    @Override
    @NotNull
    public InheritanceAwareMap$Builder<C, V> remove(@NotNull Class<? extends C> clazz) {
        this.values.remove(Objects.requireNonNull(clazz, "clazz"));
        return this;
    }

    @Override
    @NotNull
    public InheritanceAwareMap$Builder<C, V> putAll(@NotNull InheritanceAwareMap<? extends C, ? extends V> inheritanceAwareMap) {
        InheritanceAwareMapImpl inheritanceAwareMapImpl = (InheritanceAwareMapImpl)inheritanceAwareMap;
        if (!(!this.strict || this.values.isEmpty() && InheritanceAwareMapImpl.access$100(inheritanceAwareMapImpl))) {
            for (Map.Entry entry : InheritanceAwareMapImpl.access$200(inheritanceAwareMapImpl).entrySet()) {
                InheritanceAwareMapImpl.access$000((Class)entry.getKey(), this.values);
                this.values.put((Class)entry.getKey(), entry.getValue());
            }
            return this;
        }
        this.values.putAll(InheritanceAwareMapImpl.access$200(inheritanceAwareMapImpl));
        return this;
    }
}

