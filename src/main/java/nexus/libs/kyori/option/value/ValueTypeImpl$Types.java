/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueType;
import nexus.libs.kyori.option.value.ValueTypeImpl$Types$1;
import nexus.libs.kyori.option.value.ValueTypeImpl$Types$2;
import nexus.libs.kyori.option.value.ValueTypeImpl$Types$3;
import nexus.libs.kyori.option.value.ValueTypeImpl$Types$4;

final class ValueTypeImpl$Types {
    static ValueType<String> STRING = new ValueTypeImpl$Types$1(String.class);
    static ValueType<Boolean> BOOLEAN = new ValueTypeImpl$Types$2(Boolean.class);
    static ValueType<Integer> INT = new ValueTypeImpl$Types$3(Integer.class);
    static ValueType<Double> DOUBLE = new ValueTypeImpl$Types$4(Double.class);

    private ValueTypeImpl$Types() {
    }
}

