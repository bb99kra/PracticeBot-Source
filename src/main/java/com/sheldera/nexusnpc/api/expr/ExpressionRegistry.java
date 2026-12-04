/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.expr;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressionRegistry {
    private String aAD = aAG;
    private final Map<String, ExpressionEngine> aAE = new HashMap<String, ExpressionEngine>();
    private static final Pattern aAF;
    private static final /* synthetic */ String aAG;
    private static final /* synthetic */ String aAH;
    private static final /* synthetic */ String aAI;
    private static final /* synthetic */ String aAJ;
    private static final /* synthetic */ String aAK;
    private static final /* synthetic */ String aAL;

    public String j0(String string) {
        if (this.k0(string)) {
            return string;
        }
        return '`' + string + '`';
    }

    public CompiledExpression i1(String string) {
        ExpressionEngine expressionEngine;
        if (this.aAD == null) {
            throw new ExpressionEngine$ExpressionCompileException(aAH);
        }
        Matcher matcher = aAF.matcher(string);
        if (!matcher.matches()) {
            throw new ExpressionEngine$ExpressionCompileException(aAI + string);
        }
        String string2 = matcher.group(1).toLowerCase(Locale.ROOT);
        String string3 = matcher.group(2);
        String string4 = this.aAD;
        if (this.aAE.containsKey(string2)) {
            string4 = string2;
        }
        if ((expressionEngine = this.aAE.get(string4)) == null) {
            throw new ExpressionEngine$ExpressionCompileException(aAJ + string4);
        }
        return expressionEngine.i1(string3);
    }

    public String lO() {
        return this.aAD;
    }

    public ExpressionEngine j1(String string) {
        return this.aAE.get(string.toLowerCase(Locale.ROOT));
    }

    public boolean k0(String string) {
        return string != null && aAF.matcher(string).matches();
    }

    public ExpressionRegistry$ExpressionValue k1(String string) {
        if (this.k0(string)) {
            try {
                return new ExpressionRegistry$ExpressionValue(this.i1(string));
            }
            catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                expressionEngine$ExpressionCompileException.printStackTrace();
                return new ExpressionRegistry$ExpressionValue(string);
            }
        }
        return new ExpressionRegistry$ExpressionValue(string);
    }

    public void a(ExpressionEngine expressionEngine) {
        this.aAE.put(expressionEngine.jx().toLowerCase(Locale.ROOT), expressionEngine);
    }

    public void l0(String string) {
        if (!this.aAE.containsKey(string.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException(aAK + string);
        }
        this.aAD = string.toLowerCase(Locale.ROOT);
    }

    static {
        aAG = nL.h("OQoKonq/", 1810520491);
        aAH = nL.h("m99tuIuejDEM+54jyBALdX28rvoW+SBLP2JRdtJG0wo=", -1631413614);
        aAI = nL.h("HzxkzPsSIWhHL2gECnMETe0O5gFIrgy8/zDw", -1729508563);
        aAJ = nL.h("yvDYJJ2hLMwOMI+wbSXZ4CN+lorgYcFxg73m", -1631021936);
        aAK = nL.h("Zk2s6iKAgy4gmOTe4XxiLA==", -519146756);
        aAL = nL.h("7AL9tKvNaBYRPJaxVbyTfX68ig2aCg==", 692783660);
        aAF = Pattern.compile(aAL);
    }
}

