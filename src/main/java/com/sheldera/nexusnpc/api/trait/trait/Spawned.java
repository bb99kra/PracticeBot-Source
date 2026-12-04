/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;

@TraitName(value="spawned")
public class Spawned
extends Trait {
    @Persist(value="")
    private boolean shouldSpawn = true;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;

    public Spawned() {
        super($e$0);
    }

    public void setSpawned(boolean bl2) {
        this.shouldSpawn = bl2;
    }

    public boolean shouldSpawn() {
        return this.shouldSpawn;
    }

    public String toString() {
        return $e$1 + this.shouldSpawn + $e$2;
    }

    static {
        $e$0 = nL.h("yiqARkBQHQ==", 895285784);
        $e$1 = nL.h("gEF+QrelSqc=", -1217664012);
        $e$2 = nL.h("dA==", 335391333);
    }
}

