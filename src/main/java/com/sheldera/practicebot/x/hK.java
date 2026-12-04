/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 *  team.unnamed.mocha.MochaEngine
 *  team.unnamed.mocha.runtime.MochaFunction
 *  team.unnamed.mocha.runtime.value.Function
 *  team.unnamed.mocha.runtime.value.StringValue
 *  team.unnamed.mocha.runtime.value.Value
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.practicebot.x.hH;
import com.sheldera.practicebot.x.hJ;
import com.sheldera.practicebot.x.hL;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.function.Supplier;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import team.unnamed.mocha.MochaEngine;
import team.unnamed.mocha.runtime.MochaFunction;
import team.unnamed.mocha.runtime.value.Function;
import team.unnamed.mocha.runtime.value.StringValue;
import team.unnamed.mocha.runtime.value.Value;

class hK
implements CompiledExpression {
    private final MochaEngine<?> bkv;
    private final MochaFunction bkw;
    private static final /* synthetic */ String bkx;
    private static final /* synthetic */ String bky;
    private static final /* synthetic */ String bkz;
    private static final /* synthetic */ String bkA;
    private static final /* synthetic */ String bkB;
    private static final /* synthetic */ String bkC;
    private static final /* synthetic */ String bkD;
    private static final /* synthetic */ String bkE;

    hK(MochaFunction mochaFunction, MochaEngine<?> mochaEngine) {
        this.bkw = mochaFunction;
        this.bkv = mochaEngine;
    }

    private void a(MochaEngine<?> mochaEngine, ExpressionScope expressionScope) {
        Memory memory = expressionScope.getMemory();
        NPC nPC = expressionScope.getNPC();
        mochaEngine.scope().set(bkx, (Value)hH.b(memory));
        mochaEngine.scope().set(bky, (Value)hH.c(memory));
        if (nPC != null) {
            mochaEngine.scope().set(bkz, (Value)hH.au(nPC));
        }
        mochaEngine.scope().set(bkA, (Value)hH.pX());
        mochaEngine.scope().set(bkB, (Value)((Function)(executionContext, arguments) -> {
            if (arguments.length() < 1) {
                return StringValue.of((String)"");
            }
            String string = arguments.next().eval().getAsString();
            Player player = expressionScope.le();
            return new hL(Placeholders.a(string, (OfflinePlayer)player));
        }));
    }

    private void b(MochaEngine<?> mochaEngine, ExpressionScope expressionScope) {
        HashMap hashMap = new HashMap();
        for (String string : expressionScope.lR()) {
            Supplier<?> supplier;
            String[] stringArray = string.split(bkC, 2);
            if (stringArray.length == 1) {
                if (expressionScope.m1(string)) {
                    supplier = expressionScope.l1(string);
                    if (supplier == null) continue;
                    mochaEngine.scope().set(string, hH.am(supplier));
                    continue;
                }
                supplier = expressionScope.m0(string);
                if (supplier == null) continue;
                mochaEngine.scope().set(string, (Value)((Function)(executionContext, arguments) -> hH.am(supplier.get())));
                continue;
            }
            supplier = stringArray[0];
            String string2 = stringArray[1];
            hJ hJ2 = (hJ)hashMap.get(supplier);
            if (hJ2 == null) {
                hJ2 = new hJ();
                hashMap.put(supplier, hJ2);
                mochaEngine.scope().set(supplier, (Value)hJ2);
            }
            this.a(hJ2, string2, expressionScope, string);
        }
    }

    @Override
    public Object a(ExpressionScope expressionScope) {
        this.b(this.bkv, expressionScope);
        this.a(this.bkv, expressionScope);
        try {
            return this.bkw.evaluate();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0.0;
        }
    }

    @Override
    public boolean b(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        if (object instanceof Boolean) {
            return (Boolean)object;
        }
        if (object instanceof Number) {
            return ((Number)object).doubleValue() != 0.0;
        }
        return object != null;
    }

    @Override
    public double c(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        if (object instanceof Number) {
            return ((Number)object).doubleValue();
        }
        if (object instanceof Boolean) {
            return (Boolean)object != false ? 1.0 : 0.0;
        }
        return 0.0;
    }

    @Override
    public String d(ExpressionScope expressionScope) {
        Object object = this.a(expressionScope);
        return object == null ? "" : object.toString();
    }

    private void a(hJ hJ2, String string, ExpressionScope expressionScope, String string2) {
        String[] stringArray = string.split(bkC, 2);
        String string3 = stringArray[0];
        if (stringArray.length == 1) {
            if (expressionScope.m1(string2)) {
                Object object = expressionScope.l1(string2);
                if (object != null) {
                    hJ2.b(string3, hH.am(object));
                }
            } else {
                Supplier<?> supplier = expressionScope.m0(string2);
                if (supplier != null) {
                    hJ2.b(string3, supplier);
                }
            }
        } else {
            hJ hJ3;
            Value value = hJ2.aI(string3);
            if (value instanceof hJ) {
                hJ3 = (hJ)value;
            } else {
                hJ3 = new hJ();
                hJ2.b(string3, (Value)hJ3);
            }
            this.a(hJ3, stringArray[1], expressionScope, string2);
        }
    }

    public String toString() {
        return bkD + this.bkw + bkE;
    }

    static {
        bkx = nL.h("cFO/aQ==", -992431757);
        bky = nL.h("ymNP", -918094472);
        bkz = nL.h("CPM5", -1772623747);
        bkA = nL.h("hazEuA==", 1730061494);
        bkB = nL.h("meJ1Sg==", 923782217);
        bkC = nL.h("fFI=", 1203622110);
        bkD = nL.h("zRYlw82rru2Nw5FvLwj/6dux4tXYxUpAxRjO2DSHgYl/VFU=", 305139159);
        bkE = nL.h("QQ==", 1850935439);
    }
}

