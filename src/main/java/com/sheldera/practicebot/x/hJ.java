/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  team.unnamed.mocha.runtime.value.NumberValue
 *  team.unnamed.mocha.runtime.value.ObjectProperty
 *  team.unnamed.mocha.runtime.value.ObjectValue
 *  team.unnamed.mocha.runtime.value.Value
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.hH;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import team.unnamed.mocha.runtime.value.NumberValue;
import team.unnamed.mocha.runtime.value.ObjectProperty;
import team.unnamed.mocha.runtime.value.ObjectValue;
import team.unnamed.mocha.runtime.value.Value;

class hJ
implements ObjectValue {
    private final Map<String, Value> bkq = new HashMap<String, Value>();
    private final Map<String, Supplier<?>> bkr = new HashMap();
    private static final /* synthetic */ String bks;
    private static final /* synthetic */ String bkt;
    private static final /* synthetic */ String bku;

    hJ() {
    }

    public Value aI(String string) {
        Value value = this.bkq.get(string);
        if (value != null) {
            return value;
        }
        Supplier<?> supplier = this.bkr.get(string);
        if (supplier != null) {
            Object obj = supplier.get();
            return hH.am(obj);
        }
        return NumberValue.zero();
    }

    public ObjectProperty aJ(String string) {
        return ObjectProperty.property((Value)this.aI(string), (boolean)false);
    }

    public boolean a(String string, Value value) {
        this.bkr.remove(string);
        this.bkq.put(string, value);
        return true;
    }

    public void b(String string, Value value) {
        this.bkq.put(string, value);
    }

    public void b(String string, Supplier<?> supplier) {
        this.bkr.put(string, supplier);
    }

    public String toString() {
        return bks + this.bkq + bkt + this.bkr + bku;
    }

    static {
        bks = nL.h("B3hzqKvyQ4+OTJwoDbEiv+9qgiQu6Yc6vL4SeLgbTba2vHA=", -835568152);
        bkt = nL.h("z9z784j6ENstPl3pZY3jvL0=", -136940657);
        bku = nL.h("lw==", -1952631148);
    }
}

