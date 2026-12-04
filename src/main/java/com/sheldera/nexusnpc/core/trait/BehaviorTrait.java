/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.expr.Memory;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.TraitTemplateParser;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.YamlStorage;
import com.sheldera.practicebot.x.hD;
import com.sheldera.practicebot.x.hM;
import com.sheldera.practicebot.x.ih;
import com.sheldera.practicebot.x.ii;
import com.sheldera.practicebot.x.nL;
import java.io.File;
import java.util.Map;

@TraitName(value="behavior")
public class BehaviorTrait
extends Trait {
    private Memory memory;
    private Behavior root;
    private Map<String, Object> yamlCache;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public BehaviorTrait() {
        super($e$0);
    }

    public boolean applyBehaviorsFromFile(File file) {
        YamlStorage yamlStorage = new YamlStorage(file);
        if (!yamlStorage.oJ()) {
            return false;
        }
        this.applyBehaviorsFromKey(yamlStorage.Y(""));
        return true;
    }

    public void applyBehaviorsFromKey(DataKey dataKey) {
        if (this.root != null) {
            this.npc.mW().b(this.root);
            this.root = null;
        }
        MemoryDataKey memoryDataKey = new MemoryDataKey();
        Map<String, Object> map = dataKey.on();
        ((DataKey)memoryDataKey).b($e$1, map);
        this.yamlCache = map;
        this.load(memoryDataKey);
    }

    public Memory getMemory() {
        return this.memory;
    }

    @Override
    public void load(DataKey dataKey) {
        if (dataKey.A($e$1)) {
            this.parse(dataKey.z1($e$1));
        }
        if (dataKey.A($e$2)) {
            if (this.memory == null) {
                this.memory = new Memory();
            }
            this.memory.a(dataKey.z1($e$2));
        }
    }

    @Override
    public void onDespawn() {
        if (this.root != null) {
            this.npc.mW().b(this.root);
            this.root = null;
        }
    }

    private void parse(DataKey dataKey) {
        if (!dataKey.oo()) {
            return;
        }
        if (this.memory == null) {
            this.memory = new Memory();
        }
        ExpressionScope expressionScope = hM.av(this.npc);
        hD hD2 = new hD(NexusCoreAPI.ib());
        Behavior behavior = hD2.a(dataKey.om().iterator().next(), this.npc, expressionScope, this.memory);
        if (behavior == null) {
            return;
        }
        this.root = new ii(behavior, expressionScope);
        this.npc.mW().a(this.root);
    }

    @Override
    public void save(DataKey dataKey) {
        if (this.memory != null) {
            this.memory.b(dataKey.z1($e$2));
        }
        if (this.yamlCache != null) {
            dataKey.b($e$1, this.yamlCache);
            this.yamlCache = null;
        }
    }

    public static TraitTemplateParser createTemplateParser() {
        return new ih();
    }

    static {
        $e$0 = nL.h("iv9Sih4z4b4=", 1804965213);
        $e$1 = nL.h("TItHBw==", -1121837848);
        $e$2 = nL.h("Lvsp2fY6", -317391691);
    }
}

