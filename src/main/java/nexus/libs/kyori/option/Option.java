/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.value.ValueType;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Option<V> {
    @Deprecated
    public static Option<Boolean> booleanOption(String string, boolean bl2) {
        return OptionSchema.globalSchema().booleanOption(string, bl2);
    }

    @Deprecated
    public static <E extends Enum<E>> Option<E> enumOption(String string, Class<E> clazz, E e2) {
        return OptionSchema.globalSchema().enumOption(string, clazz, e2);
    }

    public String id();

    @Deprecated
    default public Class<V> type() {
        return this.valueType().type();
    }

    public ValueType<V> valueType();

    public V defaultValue();
}

