/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueTypeImpl;

class ValueTypeImpl$Types$3
extends ValueTypeImpl<Integer> {
    ValueTypeImpl$Types$3(Class clazz) {
        super(clazz);
    }

    @Override
    public Integer parse(String string) {
        try {
            return Integer.decode(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw ValueTypeImpl$Types$3.doNotKnowHowToTurn(string, Integer.class, numberFormatException.getMessage());
        }
    }
}

