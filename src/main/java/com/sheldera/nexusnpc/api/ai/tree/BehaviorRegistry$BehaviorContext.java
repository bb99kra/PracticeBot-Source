/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.HashMap;
import java.util.Map;

public class BehaviorRegistry$BehaviorContext {
    private String[] arS;
    private final ExpressionRegistry arT;
    private final Memory memory;
    private final NPC arU;
    private final ExpressionScope arV;
    private static final /* synthetic */ String arW;

    public BehaviorRegistry$BehaviorContext(NPC nPC, ExpressionScope expressionScope, ExpressionRegistry expressionRegistry, Memory memory) {
        this.arU = nPC;
        this.arV = expressionScope;
        this.arT = expressionRegistry;
        this.memory = memory;
    }

    public String a(int n2, String string, DataKey dataKey, String string2) {
        if (this.arS != null && n2 < this.arS.length) {
            return this.arS[n2];
        }
        if (dataKey != null) {
            return dataKey.getString(string, string2);
        }
        return string2;
    }

    public String[] jE() {
        return this.arS;
    }

    public ExpressionRegistry ig() {
        return this.arT;
    }

    public String a(Map<String, String> map, String ... stringArray) {
        for (String string : stringArray) {
            String string2 = map.get(string);
            if (string2 == null) continue;
            return string2;
        }
        return null;
    }

    public Memory getMemory() {
        return this.memory;
    }

    public NPC getNPC() {
        return this.arU;
    }

    public ExpressionScope jF() {
        return this.arV;
    }

    public Map<String, String> a(int n2, DataKey dataKey) {
        HashMap<String, String> hashMap;
        block4: {
            block3: {
                int n3;
                hashMap = new HashMap<String, String>();
                if (this.arS == null || this.arS.length < n2) break block3;
                for (n3 = 0; n3 < n2 && n3 < this.arS.length; ++n3) {
                    hashMap.put(String.valueOf(n3), this.arS[n3]);
                }
                for (n3 = n2; n3 < this.arS.length; ++n3) {
                    String string = this.arS[n3];
                    if (!string.contains(arW)) continue;
                    String[] stringArray = string.split(arW, 2);
                    hashMap.put(stringArray[0].toLowerCase(), stringArray[1]);
                }
                break block4;
            }
            if (dataKey == null) break block4;
            for (DataKey dataKey2 : dataKey.om()) {
                hashMap.put(dataKey2.name(), dataKey.getString(dataKey2.name()));
            }
        }
        return hashMap;
    }

    public void b(String[] stringArray) {
        this.arS = stringArray;
    }

    static {
        arW = nL.h("eg==", -1906739116);
    }
}

