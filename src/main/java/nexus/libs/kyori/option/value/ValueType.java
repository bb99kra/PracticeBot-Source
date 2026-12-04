/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import java.util.Objects;
import nexus.libs.kyori.option.value.ValueTypeImpl$EnumType;
import nexus.libs.kyori.option.value.ValueTypeImpl$Types;

public interface ValueType<T> {
    public static ValueType<String> stringType() {
        return ValueTypeImpl$Types.STRING;
    }

    public static ValueType<Boolean> booleanType() {
        return ValueTypeImpl$Types.BOOLEAN;
    }

    public static ValueType<Integer> integerType() {
        return ValueTypeImpl$Types.INT;
    }

    public static ValueType<Double> doubleType() {
        return ValueTypeImpl$Types.DOUBLE;
    }

    public static <E extends Enum<E>> ValueType<E> enumType(Class<E> clazz) {
        return new ValueTypeImpl$EnumType<E>(Objects.requireNonNull(clazz, "enumClazz"));
    }

    public Class<T> type();

    public T parse(String var1);
}

