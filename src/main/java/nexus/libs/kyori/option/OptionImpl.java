/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.Objects;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.value.ValueType;

final class OptionImpl<V>
implements Option<V> {
    private final String id;
    private final ValueType<V> type;
    private final V defaultValue;

    OptionImpl(String string, ValueType<V> valueType, V v2) {
        this.id = string;
        this.type = valueType;
        this.defaultValue = v2;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public ValueType<V> valueType() {
        return this.type;
    }

    @Override
    public V defaultValue() {
        return this.defaultValue;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OptionImpl optionImpl = (OptionImpl)object;
        return Objects.equals(this.id, optionImpl.id) && Objects.equals(this.type, optionImpl.type);
    }

    public int hashCode() {
        return Objects.hash(this.id, this.type);
    }

    public String toString() {
        return this.getClass().getSimpleName() + "{id=" + this.id + ",type=" + this.type + ",defaultValue=" + this.defaultValue + '}';
    }
}

