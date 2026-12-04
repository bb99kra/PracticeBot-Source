/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Enderman
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Enderman;

@TraitName(value="endermantrait")
public class EndermanTrait
extends Trait {
    @Persist(value="angry")
    private boolean angry;
    private static final /* synthetic */ String $e$0;

    public EndermanTrait() {
        super($e$0);
    }

    public boolean isAngry() {
        return this.angry;
    }

    @Override
    public void run() {
        if (this.npc.getCosmeticEntity() instanceof Enderman) {
            Enderman enderman = (Enderman)this.npc.getCosmeticEntity();
            lc.setEndermanAngry(enderman, this.angry);
        }
    }

    public boolean toggleAngry() {
        this.angry = !this.angry;
        return this.angry;
    }

    static {
        $e$0 = nL.h("qDPsccYYjy81Oec83g==", -619866612);
    }
}

