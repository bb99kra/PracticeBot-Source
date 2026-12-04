/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.expr;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;
import org.bukkit.entity.Player;

public class ExpressionScope {
    private final Map<String, Object> aAO = new HashMap<String, Object>();
    private final Map<String, Object> aAP = new HashMap<String, Object>();
    private final Map<String, Supplier<?>> aAQ = new HashMap();
    private Memory memory;
    private NPC npc;
    private final ExpressionScope aAR;
    private Player OM;

    public ExpressionScope() {
        this.aAR = null;
    }

    public ExpressionScope(ExpressionScope expressionScope) {
        this.aAR = expressionScope;
    }

    public void a(String string, Supplier<?> supplier) {
        this.aAQ.put(string, supplier);
    }

    public ExpressionScope lQ() {
        return new ExpressionScope(this);
    }

    public Object l1(String string) {
        Object object = this.aAP.get(string);
        if (object != null) {
            return object;
        }
        object = this.aAO.get(string);
        if (object != null) {
            return object;
        }
        Supplier<?> supplier = this.aAQ.get(string);
        if (supplier != null) {
            object = supplier.get();
            this.aAO.put(string, object);
            return object;
        }
        if (this.aAR != null) {
            return this.aAR.l1(string);
        }
        return null;
    }

    public Memory getMemory() {
        if (this.memory != null) {
            return this.memory;
        }
        if (this.aAR != null) {
            return this.aAR.getMemory();
        }
        return null;
    }

    public NPC getNPC() {
        if (this.npc != null) {
            return this.npc;
        }
        if (this.aAR != null) {
            return this.aAR.getNPC();
        }
        return null;
    }

    public Player le() {
        if (this.OM != null) {
            return this.OM;
        }
        if (this.aAR != null) {
            return this.aAR.le();
        }
        return null;
    }

    public Supplier<?> m0(String string) {
        Supplier<?> supplier = this.aAQ.get(string);
        if (supplier != null) {
            return supplier;
        }
        if (this.aAR != null) {
            return this.aAR.m0(string);
        }
        return null;
    }

    public Iterable<String> lR() {
        HashSet hashSet = Sets.newHashSet(this.aAP.keySet());
        hashSet.addAll(this.aAQ.keySet());
        return hashSet;
    }

    public boolean has(String string) {
        if (this.aAP.containsKey(string) || this.aAQ.containsKey(string)) {
            return true;
        }
        return this.aAR != null && this.aAR.has(string);
    }

    public boolean m1(String string) {
        if (!this.aAQ.containsKey(string)) {
            return true;
        }
        return this.aAR != null && this.aAR.m1(string);
    }

    public void n0(String string) {
        this.aAP.remove(string);
        this.aAQ.remove(string);
        this.aAO.remove(string);
    }

    public void lS() {
        this.aAO.clear();
    }

    public void a(String string, Object object) {
        this.aAP.put(string, object);
    }

    public void a(Memory memory) {
        this.memory = memory;
    }

    public void ag(NPC nPC) {
        this.npc = nPC;
    }

    public void o(Player player) {
        this.OM = player;
    }

    public static ExpressionScope p(Player player) {
        ExpressionScope expressionScope = new ExpressionScope();
        expressionScope.o(player);
        return expressionScope;
    }
}

