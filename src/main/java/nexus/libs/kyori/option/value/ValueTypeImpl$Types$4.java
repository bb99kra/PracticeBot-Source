/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueTypeImpl;

class ValueTypeImpl$Types$4
extends ValueTypeImpl<Double> {
    ValueTypeImpl$Types$4(Class clazz) {
        super(clazz);
    }

    @Override
    public Double parse(String string) {
        try {
            return Double.parseDouble(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw ValueTypeImpl$Types$4.doNotKnowHowToTurn(string, Double.class, numberFormatException.getMessage());
        }
    }
}

