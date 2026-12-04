/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.JSR223Engine;
import javax.script.Bindings;
import javax.script.CompiledScript;
import javax.script.ScriptException;

class JSR223Engine$JSR223CompiledExpression
implements CompiledExpression {
    private final CompiledScript aBf;

    JSR223Engine$JSR223CompiledExpression(CompiledScript compiledScript) {
        this.aBf = compiledScript;
    }

    @Override
    public Object a(ExpressionScope expressionScope) {
        try {
            Bindings bindings = JSR223Engine.e(expressionScope);
            return this.aBf.eval(bindings);
        }
        catch (ScriptException scriptException) {
            scriptException.printStackTrace();
            return null;
        }
    }
}

