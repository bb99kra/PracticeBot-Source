/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Doubles
 */
package com.sheldera.nexusnpc.api.expr;

import com.google.common.primitives.Doubles;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;

public class ExpressionRegistry$ExpressionValue {
    private final CompiledExpression aAM;
    private final Object aAN;

    ExpressionRegistry$ExpressionValue(CompiledExpression compiledExpression) {
        this.aAM = compiledExpression;
        this.aAN = null;
    }

    ExpressionRegistry$ExpressionValue(Object object) {
        this.aAM = null;
        this.aAN = object;
    }

    public Object a(ExpressionScope expressionScope) {
        if (this.aAM != null) {
            return this.aAM.a(expressionScope);
        }
        return this.aAN;
    }

    public boolean b(ExpressionScope expressionScope) {
        if (this.aAM != null) {
            return this.aAM.b(expressionScope);
        }
        if (this.aAN instanceof Boolean) {
            return (Boolean)this.aAN;
        }
        if (this.aAN instanceof Number) {
            return ((Number)this.aAN).doubleValue() != 0.0;
        }
        if (this.aAN instanceof String) {
            return Boolean.parseBoolean((String)this.aAN) || !((String)this.aAN).isEmpty();
        }
        return this.aAN != null;
    }

    public double c(ExpressionScope expressionScope) {
        if (this.aAM != null) {
            return this.aAM.c(expressionScope);
        }
        if (this.aAN instanceof Number) {
            return ((Number)this.aAN).doubleValue();
        }
        if (this.aAN instanceof String) {
            return Doubles.tryParse((String)this.aAN.toString());
        }
        return 0.0;
    }

    public String d(ExpressionScope expressionScope) {
        if (this.aAM != null) {
            return this.aAM.d(expressionScope);
        }
        return this.aAN == null ? "" : this.aAN.toString();
    }

    public boolean lP() {
        return this.aAM != null;
    }
}

