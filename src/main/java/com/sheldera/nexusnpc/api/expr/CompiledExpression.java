/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.ExpressionScope;

public interface CompiledExpression {
    public Object a(ExpressionScope var1);

    default public boolean b(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        if (object == null) {
            return false;
        }
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        if (object instanceof Number) {
            return ((Number)object).doubleValue() != 0.0;
        }
        if (object instanceof String) {
            return !((String)object).isEmpty();
        }
        return true;
    }

    default public double c(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        if (object == null) {
            return 0.0;
        }
        if (object instanceof Number) {
            return ((Number)object).doubleValue();
        }
        if (object instanceof Boolean) {
            return (Boolean)object != false ? 1.0 : 0.0;
        }
        if (object instanceof String) {
            try {
                return Double.parseDouble((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                return 0.0;
            }
        }
        return 0.0;
    }

    default public String d(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        return object == null ? "" : object.toString();
    }
}

