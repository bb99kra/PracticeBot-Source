/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.JSR223Engine$JSR223CompiledExpression;
import com.sheldera.nexusnpc.api.expr.JSR223Engine$JSR223InterpretedExpression;
import com.sheldera.nexusnpc.api.expr.JSR223Engine$LazyMap;
import com.sheldera.nexusnpc.api.expr.JSR223Engine$LazyValue;
import com.sheldera.nexusnpc.api.expr.JSR223Engine$PapiFunction;
import com.sheldera.practicebot.x.nL;
import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;
import javax.script.Bindings;
import javax.script.Compilable;
import javax.script.CompiledScript;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.script.SimpleBindings;

public class JSR223Engine
implements ExpressionEngine {
    private final boolean aAS;
    private final ScriptEngine aAT;
    private final String aAU;
    private static final /* synthetic */ String aAV;
    private static final /* synthetic */ String aAW;
    private static final /* synthetic */ String aAX;
    private static final /* synthetic */ String aAY;
    private static final /* synthetic */ String aAZ;
    private static final /* synthetic */ String aBa;
    private static final /* synthetic */ String aBb;
    private static final /* synthetic */ String aBc;
    private static final /* synthetic */ String aBd;
    private static final /* synthetic */ String aBe;

    public JSR223Engine(ScriptEngine scriptEngine) {
        this.aAT = scriptEngine;
        this.aAU = scriptEngine.getFactory().getEngineName().toLowerCase(Locale.ROOT);
        this.aAS = scriptEngine instanceof Compilable;
    }

    @Override
    public CompiledExpression i1(String string) {
        if (this.aAS) {
            try {
                CompiledScript compiledScript = ((Compilable)((Object)this.aAT)).compile(string);
                return new JSR223Engine$JSR223CompiledExpression(compiledScript);
            }
            catch (ScriptException scriptException) {
                throw new ExpressionEngine$ExpressionCompileException(aAV + string, scriptException);
            }
        }
        return new JSR223Engine$JSR223InterpretedExpression(this.aAT, string);
    }

    @Override
    public String jx() {
        return this.aAU;
    }

    static Bindings e(ExpressionScope expressionScope) {
        SimpleBindings simpleBindings = new SimpleBindings();
        if (expressionScope.getNPC() != null) {
            simpleBindings.put(aAW, (Object)expressionScope.getNPC());
        }
        if (expressionScope.getMemory() != null) {
            simpleBindings.put(aAX, (Object)expressionScope.getMemory());
        }
        if (expressionScope.le() != null) {
            simpleBindings.put(aAY, (Object)new JSR223Engine$PapiFunction(expressionScope.le()));
        }
        for (String string : expressionScope.lR()) {
            Object object;
            if (string.contains(aAZ)) {
                Supplier<?> supplier;
                object = string.split(aBa);
                Map<String, Object> map = simpleBindings;
                for (int i2 = 0; i2 < ((String[])object).length - 1; ++i2) {
                    Map map2;
                    Object v2 = map.get(object[i2]);
                    if (v2 instanceof Map) {
                        map2 = (Map)v2;
                    } else {
                        map2 = new JSR223Engine$LazyMap();
                        map.put(object[i2], map2);
                    }
                    map = map2;
                }
                if (expressionScope.m1(string)) {
                    supplier = expressionScope.l1(string);
                    if (supplier == null) continue;
                    map.put(object[((String[])object).length - 1], supplier);
                    continue;
                }
                supplier = expressionScope.m0(string);
                if (supplier == null) continue;
                map.put(object[((String[])object).length - 1], new JSR223Engine$LazyValue(supplier));
                continue;
            }
            if (expressionScope.m1(string)) {
                object = expressionScope.l1(string);
                if (object == null) continue;
                simpleBindings.put(string, object);
                continue;
            }
            object = expressionScope.m0(string);
            if (object == null) continue;
            simpleBindings.put(string, (Object)new JSR223Engine$LazyValue((Supplier<?>)object));
        }
        return simpleBindings;
    }

    public static JSR223Engine lT() {
        ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
        ScriptEngine scriptEngine = scriptEngineManager.getEngineByName(aBb);
        if (scriptEngine == null) {
            scriptEngine = scriptEngineManager.getEngineByName(aBc);
        }
        if (scriptEngine == null) {
            scriptEngine = scriptEngineManager.getEngineByName(aBd);
        }
        if (scriptEngine == null) {
            throw new IllegalStateException(aBe);
        }
        return new JSR223Engine(scriptEngine);
    }

    static {
        aAV = nL.h("wuQCqb6HpXRCEq08lhDsER7GzcY1YIRLkpA=", -1102317901);
        aAW = nL.h("ckgY", -1767992756);
        aAX = nL.h("JmITBXLd", 46090133);
        aAY = nL.h("V9Tzog==", -589434189);
        aAZ = nL.h("OQ==", -2025727733);
        aBa = nL.h("bu0=", -898810293);
        aBb = nL.h("5f4Pc7qJ/vM=", 793215564);
        aBc = nL.h("KcZDC7AZGw==", -474129144);
        aBd = nL.h("xQA=", 819639370);
        aBe = nL.h("m6pQ6fsML8CByO0Dk9e2lkI2mEmDdYxaZJPa18DE", -1845939954);
    }
}

