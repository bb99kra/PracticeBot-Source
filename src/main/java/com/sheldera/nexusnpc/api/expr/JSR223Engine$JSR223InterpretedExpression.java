/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.JSR223Engine;
import javax.script.Bindings;
import javax.script.ScriptEngine;
import javax.script.ScriptException;

class JSR223Engine$JSR223InterpretedExpression
implements CompiledExpression {
    private final ScriptEngine aBg;
    private final String aBh;

    JSR223Engine$JSR223InterpretedExpression(ScriptEngine scriptEngine, String string) {
        this.aBg = scriptEngine;
        this.aBh = string;
    }

    @Override
    public Object a(ExpressionScope expressionScope) {
        try {
            Bindings bindings = JSR223Engine.e(expressionScope);
            return this.aBg.eval(this.aBh, bindings);
        }
        catch (ScriptException scriptException) {
            scriptException.printStackTrace();
            return null;
        }
    }
}

