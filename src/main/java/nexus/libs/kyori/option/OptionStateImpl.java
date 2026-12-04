/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.IdentityHashMap;
import java.util.Objects;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState;

final class OptionStateImpl
implements OptionState {
    private final OptionSchema schema;
    private final IdentityHashMap<Option<?>, Object> values;

    OptionStateImpl(OptionSchema optionSchema, IdentityHashMap<Option<?>, Object> identityHashMap) {
        this.schema = optionSchema;
        this.values = new IdentityHashMap(identityHashMap);
    }

    @Override
    public OptionSchema schema() {
        return this.schema;
    }

    @Override
    public boolean has(Option<?> option) {
        return this.values.containsKey(Objects.requireNonNull(option, "flag"));
    }

    @Override
    public <V> V value(Option<V> option) {
        V v2 = option.valueType().type().cast(this.values.get(Objects.requireNonNull(option, "flag")));
        return v2 == null ? option.defaultValue() : v2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OptionStateImpl optionStateImpl = (OptionStateImpl)object;
        return Objects.equals(this.values, optionStateImpl.values);
    }

    public int hashCode() {
        return Objects.hash(this.values);
    }

    public String toString() {
        return this.getClass().getSimpleName() + "{values=" + this.values + '}';
    }

    static /* synthetic */ IdentityHashMap access$000(OptionStateImpl optionStateImpl) {
        return optionStateImpl.values;
    }
}

