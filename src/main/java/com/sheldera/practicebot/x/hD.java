/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.CoalescedBehavior;
import com.sheldera.nexusnpc.api.ai.tree.IfElse;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.ai.tree.InverterDecorator;
import com.sheldera.nexusnpc.api.ai.tree.Loop;
import com.sheldera.nexusnpc.api.ai.tree.ParallelBehaviorWrapper;
import com.sheldera.nexusnpc.api.ai.tree.ParallelComposite;
import com.sheldera.nexusnpc.api.ai.tree.Selector;
import com.sheldera.nexusnpc.api.ai.tree.Sequence;
import com.sheldera.nexusnpc.api.ai.tree.TimeoutDecorator;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.hE;
import com.sheldera.practicebot.x.hF;
import com.sheldera.practicebot.x.hG;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

public class hD {
    private final BehaviorRegistry bjo;
    private static final Behavior bjp;
    private static final /* synthetic */ String bjq;
    private static final /* synthetic */ String bjr;
    private static final /* synthetic */ String bjs;
    private static final /* synthetic */ String bjt;
    private static final /* synthetic */ String bju;
    private static final /* synthetic */ String bjv;
    private static final /* synthetic */ String bjw;
    private static final /* synthetic */ String bjx;
    private static final /* synthetic */ String bjy;
    private static final /* synthetic */ String bjz;
    private static final /* synthetic */ String bjA;
    private static final /* synthetic */ String bjB;
    private static final /* synthetic */ String bjC;
    private static final /* synthetic */ String bjD;
    private static final /* synthetic */ String bjE;
    private static final /* synthetic */ String bjF;
    private static final /* synthetic */ String bjG;
    private static final /* synthetic */ String bjH;
    private static final /* synthetic */ String bjI;
    private static final /* synthetic */ String bjJ;

    public hD(BehaviorRegistry behaviorRegistry) {
        this.bjo = behaviorRegistry;
    }

    private List<Behavior> i(List<Behavior> list) {
        ArrayList<Behavior> arrayList = new ArrayList<Behavior>();
        ArrayList<Behavior> arrayList2 = new ArrayList<Behavior>();
        for (Behavior behavior : list) {
            if (behavior instanceof InstantBehavior) {
                arrayList2.add(behavior);
                continue;
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(arrayList2.size() == 1 ? (Behavior)arrayList2.get(0) : new CoalescedBehavior(arrayList2));
                arrayList2 = new ArrayList();
            }
            arrayList.add(behavior);
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(arrayList2.size() == 1 ? (Behavior)arrayList2.get(0) : new CoalescedBehavior(arrayList2));
        }
        return arrayList;
    }

    private Behavior a(String string, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        ExpressionRegistry expressionRegistry = this.bjo.ig();
        ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = expressionRegistry.k1(string);
        return new hE(this, expressionRegistry$ExpressionValue, behaviorRegistry$BehaviorContext, string);
    }

    private Behavior b(String string, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        ExpressionRegistry expressionRegistry = this.bjo.ig();
        ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = expressionRegistry.k1(string);
        return new hF(this, expressionRegistry$ExpressionValue, behaviorRegistry$BehaviorContext, string);
    }

    public Behavior a(DataKey dataKey, NPC nPC, ExpressionScope expressionScope, Memory memory) {
        expressionScope.a(memory);
        expressionScope.ag(nPC);
        BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext = new BehaviorRegistry$BehaviorContext(nPC, expressionScope, this.bjo.ig(), memory);
        return this.r(dataKey, behaviorRegistry$BehaviorContext);
    }

    private Supplier<Boolean> c(String string, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        ExpressionRegistry expressionRegistry = this.bjo.ig();
        if (expressionRegistry.k0(string)) {
            try {
                CompiledExpression compiledExpression = expressionRegistry.i1(string);
                return () -> compiledExpression.b(behaviorRegistry$BehaviorContext.jF());
            }
            catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                expressionEngine$ExpressionCompileException.printStackTrace();
                return () -> false;
            }
        }
        if (string.equalsIgnoreCase(bjq) || string.equals(bjr)) {
            return () -> true;
        }
        if (string.equalsIgnoreCase(bjs) || string.equals(bjt)) {
            return () -> false;
        }
        return () -> {
            Object object = behaviorRegistry$BehaviorContext.jF().l1(string);
            if (object instanceof Boolean) {
                return (Boolean)object;
            }
            if (object instanceof Number) {
                return ((Number)object).doubleValue() != 0.0;
            }
            return object != null;
        };
    }

    private Behavior b(String string, DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        if (string.startsWith(bju)) {
            String string2 = string.substring(8).trim();
            ExpressionRegistry expressionRegistry = this.bjo.ig();
            ExpressionRegistry$ExpressionValue expressionRegistry$ExpressionValue = expressionRegistry.k1(string2);
            int n2 = (int)expressionRegistry$ExpressionValue.c(behaviorRegistry$BehaviorContext.jF());
            List<Behavior> list = this.q(dataKey, behaviorRegistry$BehaviorContext);
            Behavior behavior = list.size() == 1 ? list.get(0) : Sequence.c(this.i(list));
            return new TimeoutDecorator(behavior, n2);
        }
        if (string.equalsIgnoreCase(bjv)) {
            List<Behavior> list = this.q(dataKey, behaviorRegistry$BehaviorContext);
            Behavior behavior = list.size() == 1 ? list.get(0) : Sequence.c(this.i(list));
            return new InverterDecorator(behavior);
        }
        if (string.startsWith(bjw)) {
            String string3 = string.substring(5).trim();
            Supplier<Boolean> supplier = this.c(string3, behaviorRegistry$BehaviorContext);
            List<Behavior> list = this.q(dataKey, behaviorRegistry$BehaviorContext);
            Behavior behavior = list.size() == 1 ? list.get(0) : Sequence.c(this.i(list));
            return Loop.a(behavior, supplier);
        }
        if (string.equalsIgnoreCase(bjx) || string.equalsIgnoreCase(bjy)) {
            List<Behavior> list = this.q(dataKey, behaviorRegistry$BehaviorContext);
            return Sequence.c(this.i(list));
        }
        if (string.equalsIgnoreCase(bjz) || string.equalsIgnoreCase(bjA)) {
            List<Behavior> list = this.q(dataKey, behaviorRegistry$BehaviorContext);
            return Selector.b(list).jM();
        }
        if (string.equalsIgnoreCase(bjB)) {
            ArrayList<Behavior> arrayList = new ArrayList<Behavior>();
            for (Behavior behavior : this.q(dataKey, behaviorRegistry$BehaviorContext)) {
                arrayList.add(new ParallelBehaviorWrapper(behavior));
            }
            return new ParallelComposite(arrayList);
        }
        if (string.equalsIgnoreCase(bjC) || string.toLowerCase().startsWith(bjD)) {
            String string4 = null;
            if (string.length() > 5) {
                string4 = string.substring(5).trim();
            }
            return this.a(dataKey, string4, behaviorRegistry$BehaviorContext);
        }
        return this.c(string, dataKey, behaviorRegistry$BehaviorContext);
    }

    private List<Behavior> q(DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        ArrayList<Behavior> arrayList = new ArrayList<Behavior>();
        DataKey dataKey2 = null;
        DataKey dataKey3 = null;
        Object object = dataKey.ok().iterator();
        while (object.hasNext()) {
            Behavior behavior;
            DataKey dataKey4 = object.next();
            if (dataKey4.oo()) {
                dataKey4 = dataKey4.om().iterator().next();
            }
            if (dataKey2 != null) {
                if (dataKey4.name().equals(bjE)) {
                    dataKey3 = dataKey4;
                }
                if ((behavior = this.a(dataKey2, dataKey3, behaviorRegistry$BehaviorContext)) != null) {
                    arrayList.add(behavior);
                }
                dataKey2 = null;
                dataKey3 = null;
                continue;
            }
            if (dataKey4.name().startsWith(bjF)) {
                dataKey2 = dataKey4;
                continue;
            }
            behavior = this.r(dataKey4, behaviorRegistry$BehaviorContext);
            if (behavior == null) continue;
            arrayList.add(behavior);
        }
        if (dataKey2 != null && (object = this.a(dataKey2, dataKey3, behaviorRegistry$BehaviorContext)) != null) {
            arrayList.add((Behavior)object);
        }
        return arrayList;
    }

    private Behavior a(DataKey dataKey, String string, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        ExpressionRegistry expressionRegistry = this.bjo.ig();
        ArrayList<CompiledExpression> arrayList = new ArrayList<CompiledExpression>();
        String string2 = string != null ? string : expressionRegistry.lO();
        ExpressionEngine expressionEngine = expressionRegistry.j1(string2);
        if (expressionEngine == null) {
            Messaging.f(bjG, string2);
            return bjp;
        }
        for (DataKey dataKey2 : dataKey.ok()) {
            String string3 = dataKey2.getString("");
            if (string3 == null || string3.isEmpty()) continue;
            try {
                arrayList.add(expressionEngine.i1(string3));
            }
            catch (ExpressionEngine$ExpressionCompileException expressionEngine$ExpressionCompileException) {
                expressionEngine$ExpressionCompileException.printStackTrace();
            }
        }
        return () -> {
            for (CompiledExpression compiledExpression : arrayList) {
                compiledExpression.a(behaviorRegistry$BehaviorContext.jF());
            }
            return BehaviorStatus.SUCCESS;
        };
    }

    /*
     * WARNING - void declaration
     */
    private Behavior a(DataKey dataKey, DataKey dataKey2, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        Behavior behavior;
        Object object;
        String string = dataKey.name().substring(3).trim();
        Supplier<Boolean> supplier = this.c(string, behaviorRegistry$BehaviorContext);
        if (dataKey.oo()) {
            object = new ArrayList();
            for (DataKey dataKey3 : dataKey.ok()) {
                void object2;
                Behavior behavior2;
                if (dataKey3.oo()) {
                    DataKey dataKey4 = dataKey3.om().iterator().next();
                }
                if ((behavior2 = this.r((DataKey)object2, behaviorRegistry$BehaviorContext)) == null) continue;
                object.add(behavior2);
            }
            behavior = object.size() == 1 ? (Behavior)object.get(0) : Sequence.c((Collection<Behavior>)object);
        } else {
            object = dataKey.getString("");
            behavior = this.c((String)object, null, behaviorRegistry$BehaviorContext);
        }
        object = null;
        if (dataKey2 != null) {
            if (dataKey2.oo()) {
                var8_7 = new ArrayList();
                for (DataKey dataKey5 : dataKey2.ok()) {
                    void var10_16;
                    Behavior behavior3;
                    if (dataKey5.oo()) {
                        DataKey dataKey6 = dataKey5.om().iterator().next();
                    }
                    if ((behavior3 = this.r((DataKey)var10_16, behaviorRegistry$BehaviorContext)) == null) continue;
                    var8_7.add(behavior3);
                }
                object = var8_7.size() == 1 ? (Behavior)var8_7.get(0) : Sequence.c((Collection<Behavior>)var8_7);
            } else {
                var8_7 = dataKey2.getString("");
                if (var8_7 != null && !((String)var8_7).isEmpty()) {
                    object = this.c((String)var8_7, null, behaviorRegistry$BehaviorContext);
                }
            }
        }
        return IfElse.a(supplier, behavior, (Behavior)object);
    }

    private String[] aH(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = false;
        char c2 = '\u0000';
        boolean bl3 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c3 = string.charAt(i2);
            if (bl3) {
                stringBuilder.append(c3);
                bl3 = false;
                continue;
            }
            if (c3 == '\\') {
                bl3 = true;
                continue;
            }
            if (!(bl2 || c3 != '\"' && c3 != '\'' && c3 != '`')) {
                bl2 = true;
                c2 = c3;
                if (c3 != '`') continue;
                stringBuilder.append(c3);
                continue;
            }
            if (bl2 && c3 == c2) {
                bl2 = false;
                c2 = '\u0000';
                if (c3 != '`') continue;
                stringBuilder.append(c3);
                continue;
            }
            if (!bl2 && Character.isWhitespace(c3)) {
                if (stringBuilder.length() <= 0) continue;
                arrayList.add(stringBuilder.toString());
                stringBuilder = new StringBuilder();
                continue;
            }
            stringBuilder.append(c3);
        }
        if (stringBuilder.length() > 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList.toArray(new String[0]);
    }

    private Behavior c(String string, DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        String[] stringArray;
        if (string == null || string.isEmpty()) {
            return bjp;
        }
        if (string.startsWith(bjH)) {
            return this.a(string.substring(1), behaviorRegistry$BehaviorContext);
        }
        if (string.startsWith(bjI)) {
            return this.b(string, behaviorRegistry$BehaviorContext);
        }
        String[] stringArray2 = this.aH(string);
        String string2 = stringArray2[0];
        if (stringArray2.length > 1) {
            stringArray = new String[stringArray2.length - 1];
            System.arraycopy(stringArray2, 1, stringArray, 0, stringArray2.length - 1);
            behaviorRegistry$BehaviorContext.b(stringArray);
        } else {
            behaviorRegistry$BehaviorContext.b(null);
        }
        stringArray = this.bjo.a(string2, dataKey, behaviorRegistry$BehaviorContext);
        if (stringArray == null) {
            Messaging.f(bjJ, string2);
            return bjp;
        }
        return stringArray;
    }

    private Behavior r(DataKey dataKey, BehaviorRegistry$BehaviorContext behaviorRegistry$BehaviorContext) {
        if (dataKey.oo()) {
            DataKey dataKey2 = null;
            DataKey dataKey3 = null;
            for (DataKey dataKey4 : dataKey.om()) {
                String string = dataKey4.name();
                if (string.startsWith(bjF)) {
                    dataKey2 = dataKey4;
                    continue;
                }
                if (!string.equals(bjE)) continue;
                dataKey3 = dataKey4;
            }
            if (dataKey2 != null) {
                return this.a(dataKey2, dataKey3, behaviorRegistry$BehaviorContext);
            }
            return this.b(dataKey.name(), dataKey, behaviorRegistry$BehaviorContext);
        }
        String string = dataKey.getString("");
        if (string != null && !string.isEmpty()) {
            return this.c(string, null, behaviorRegistry$BehaviorContext);
        }
        return this.c(dataKey.name(), dataKey, behaviorRegistry$BehaviorContext);
    }

    static {
        bjq = nL.h("sWdpFQ==", -1367927125);
        bjr = nL.h("hg==", -1212775929);
        bjs = nL.h("AwfHbbw=", -1543339009);
        bjt = nL.h("Hg==", 2102020080);
        bju = nL.h("aLWMAroTTpA=", -1997920726);
        bjv = nL.h("Uox6gzSH", -1933299865);
        bjw = nL.h("fxHvsHE=", 2135798495);
        bjx = nL.h("L7DUGIJDS04=", -1893050226);
        bjy = nL.h("2DeW", -75964498);
        bjz = nL.h("DiWlszo1", 392976870);
        bjA = nL.h("VSZwhvh/d40=", 689052053);
        bjB = nL.h("PuaEpdmE/kM=", 300826980);
        bjC = nL.h("qK07Uw==", 1064067983);
        bjD = nL.h("sFir7Cs=", -72993853);
        bjE = nL.h("964cCg==", 1477535197);
        bjF = nL.h("PHDR", -1372684146);
        bjG = nL.h("mn7+Xcvgv59ZhU5L2WkUqFyMpm1px7sh915A", -252416041);
        bjH = nL.h("Wg==", 931979257);
        bjI = nL.h("Eg==", 803842573);
        bjJ = nL.h("m2HcfbPXOAa3x4s7zDDgZQ==", 1665574501);
        bjp = new hG();
    }
}

