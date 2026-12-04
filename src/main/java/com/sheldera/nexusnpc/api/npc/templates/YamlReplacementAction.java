/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package com.sheldera.nexusnpc.api.npc.templates;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.YamlReplacementAction$Node;
import com.sheldera.nexusnpc.api.npc.templates.YamlReplacementAction$YRAPersister;
import com.sheldera.nexusnpc.api.persistence.DelegatePersistence;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Consumer;

public class YamlReplacementAction
implements Consumer<NPC> {
    final boolean aGK;
    final Map<String, Object> aGL;

    @DelegatePersistence(mC=YamlReplacementAction$YRAPersister.class)
    YamlReplacementAction(boolean bl2, Map<String, Object> map) {
        this.aGL = map;
        this.aGK = bl2;
    }

    public void ak(NPC nPC) {
        MemoryDataKey memoryDataKey = new MemoryDataKey();
        nPC.save(memoryDataKey);
        ArrayList arrayList = Lists.newArrayList((Object[])new YamlReplacementAction$Node[]{new YamlReplacementAction$Node("", this.aGL)});
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            YamlReplacementAction$Node yamlReplacementAction$Node = (YamlReplacementAction$Node)arrayList.get(i2);
            for (Map.Entry<String, Object> entry : yamlReplacementAction$Node.aGN.entrySet()) {
                String string;
                String string2 = string = yamlReplacementAction$Node.aGM.isEmpty() ? entry.getKey() : yamlReplacementAction$Node.aGM + '.' + entry.getKey();
                if (entry.getValue() instanceof Map) {
                    arrayList.add(new YamlReplacementAction$Node(string, (Map)entry.getValue()));
                    continue;
                }
                if (memoryDataKey.A(string) && !this.aGK) continue;
                memoryDataKey.g(string, entry.getValue());
            }
        }
        nPC.load(memoryDataKey);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.ak((NPC)object);
    }
}

