/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueTypeImpl;

class ValueTypeImpl$Types$2
extends ValueTypeImpl<Boolean> {
    ValueTypeImpl$Types$2(Class clazz) {
        super(clazz);
    }

    @Override
    public Boolean parse(String string) {
        if (string.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (string.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        throw ValueTypeImpl$Types$2.doNotKnowHowToTurn(string, Boolean.class, null);
    }
}

