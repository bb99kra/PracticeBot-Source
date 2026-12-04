/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionStateImpl;
import nexus.libs.kyori.option.OptionStateImpl$VersionedImpl;
import nexus.libs.kyori.option.value.ValueSource;

final class OptionStateImpl$BuilderImpl
implements OptionState$Builder {
    private final OptionSchema schema;
    private final IdentityHashMap<Option<?>, Object> values = new IdentityHashMap();

    OptionStateImpl$BuilderImpl(OptionSchema optionSchema) {
        this.schema = optionSchema;
    }

    @Override
    public OptionState build() {
        if (this.values.isEmpty()) {
            return this.schema.emptyState();
        }
        return new OptionStateImpl(this.schema, this.values);
    }

    @Override
    public <V> OptionState$Builder value(Option<V> option, V v2) {
        if (!this.schema.has(Objects.requireNonNull(option, "option"))) {
            throw new IllegalStateException("Option '" + option.id() + "' was not present in active schema");
        }
        if (v2 == null) {
            this.values.remove(option);
        } else {
            this.values.put(option, v2);
        }
        return this;
    }

    private void putAll(Map<Option<?>, Object> map) {
        for (Map.Entry<Option<?>, Object> entry : map.entrySet()) {
            if (!this.schema.has(entry.getKey())) {
                throw new IllegalStateException("Option '" + entry.getKey().id() + "' was not present in active schema");
            }
            this.values.put(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public OptionState$Builder values(OptionState optionState) {
        if (optionState instanceof OptionStateImpl) {
            this.putAll(OptionStateImpl.access$000((OptionStateImpl)optionState));
        } else if (optionState instanceof OptionStateImpl$VersionedImpl) {
            this.putAll(OptionStateImpl.access$000((OptionStateImpl)OptionStateImpl$VersionedImpl.access$100((OptionStateImpl$VersionedImpl)optionState)));
        } else {
            throw new IllegalArgumentException("existing set " + optionState + " is of an unknown implementation type");
        }
        return this;
    }

    @Override
    public OptionState$Builder values(ValueSource valueSource) {
        for (Option<?> option : this.schema.knownOptions()) {
            Object obj = valueSource.value(option);
            if (obj == null) continue;
            this.values.put(option, obj);
        }
        return this;
    }
}

