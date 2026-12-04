/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueType;

abstract class ValueTypeImpl<T>
implements ValueType<T> {
    private final Class<T> type;

    ValueTypeImpl(Class<T> clazz) {
        this.type = clazz;
    }

    @Override
    public Class<T> type() {
        return this.type;
    }

    static IllegalArgumentException doNotKnowHowToTurn(String string, Class<?> clazz, String string2) {
        throw new IllegalArgumentException("Do not know how to turn value '" + string + "' into a " + clazz.getName() + (string2 == null ? "" : ": " + string2));
    }
}

