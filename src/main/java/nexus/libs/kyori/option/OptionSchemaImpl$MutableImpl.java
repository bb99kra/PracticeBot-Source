/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionImpl;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionSchema$Mutable;
import nexus.libs.kyori.option.OptionSchemaImpl;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$VersionedBuilder;
import nexus.libs.kyori.option.value.ValueType;

final class OptionSchemaImpl$MutableImpl
implements OptionSchema$Mutable {
    final /* synthetic */ OptionSchemaImpl this$0;

    OptionSchemaImpl$MutableImpl(OptionSchemaImpl optionSchemaImpl) {
        this.this$0 = optionSchemaImpl;
    }

    <T> Option<T> register(String string, ValueType<T> valueType, T t2) {
        OptionImpl<T> optionImpl = new OptionImpl<T>(Objects.requireNonNull(string, "id"), Objects.requireNonNull(valueType, "type"), t2);
        if (this.this$0.options.putIfAbsent(string, optionImpl) != null) {
            throw new IllegalStateException("Key " + string + " has already been used. Option keys must be unique within a schema.");
        }
        return optionImpl;
    }

    @Override
    public Option<String> stringOption(String string, String string2) {
        return this.register(string, ValueType.stringType(), string2);
    }

    @Override
    public Option<Boolean> booleanOption(String string, boolean bl2) {
        return this.register(string, ValueType.booleanType(), bl2);
    }

    @Override
    public Option<Integer> intOption(String string, int n2) {
        return this.register(string, ValueType.integerType(), n2);
    }

    @Override
    public Option<Double> doubleOption(String string, double d2) {
        return this.register(string, ValueType.doubleType(), d2);
    }

    @Override
    public <E extends Enum<E>> Option<E> enumOption(String string, Class<E> clazz, E e2) {
        return this.register(string, ValueType.enumType(clazz), e2);
    }

    @Override
    public OptionSchema frozenView() {
        return this.this$0;
    }

    @Override
    public Set<Option<?>> knownOptions() {
        return this.this$0.knownOptions();
    }

    @Override
    public boolean has(Option<?> option) {
        return this.this$0.has(option);
    }

    @Override
    public OptionState$Builder stateBuilder() {
        return this.this$0.stateBuilder();
    }

    @Override
    public OptionState$VersionedBuilder versionedStateBuilder() {
        return this.this$0.versionedStateBuilder();
    }

    @Override
    public OptionState emptyState() {
        return this.this$0.emptyState();
    }

    public String toString() {
        return "MutableImpl{schema=" + this.this$0 + "}";
    }
}

