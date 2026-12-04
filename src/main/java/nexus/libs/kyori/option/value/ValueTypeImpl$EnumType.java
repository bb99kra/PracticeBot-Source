/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import nexus.libs.kyori.option.value.ValueTypeImpl;

final class ValueTypeImpl$EnumType<E extends Enum<E>>
extends ValueTypeImpl<E> {
    private final Map<String, E> values = new HashMap<String, E>();

    ValueTypeImpl$EnumType(Class<E> clazz) {
        super(clazz);
        for (Enum enum_ : (Enum[])clazz.getEnumConstants()) {
            this.values.put(enum_.name().toLowerCase(Locale.ROOT), enum_);
        }
    }

    @Override
    public E parse(String string) {
        Enum enum_ = (Enum)this.values.get(string.toLowerCase(Locale.ROOT));
        if (enum_ == null) {
            throw ValueTypeImpl$EnumType.doNotKnowHowToTurn(string, this.type(), null);
        }
        return (E)enum_;
    }
}

