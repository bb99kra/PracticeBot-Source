/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;

@TraitName(value="sneak")
public class SneakTrait
extends Trait {
    @Persist
    private boolean sneaking;
    private static final /* synthetic */ String $e$0;

    public SneakTrait() {
        super($e$0);
    }

    private void apply() {
        if (this.npc.nv()) {
            lc.setSneaking(this.npc.jw(), this.sneaking);
        }
    }

    public boolean isSneaking() {
        return this.sneaking;
    }

    @Override
    public void onAttach() {
        this.apply();
    }

    @Override
    public void onSpawn() {
        this.apply();
    }

    public void setSneaking(boolean bl2) {
        this.sneaking = bl2;
        this.apply();
    }

    static {
        $e$0 = nL.h("BIwlGGI=", -1612146805);
    }
}

