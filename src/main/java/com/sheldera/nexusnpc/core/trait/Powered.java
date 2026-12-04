/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Creeper
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Creeper;

@TraitName(value="powered")
public class Powered
extends Trait {
    @Persist(value="")
    private boolean powered;
    private static final /* synthetic */ String $e$0;

    public Powered() {
        super($e$0);
    }

    public boolean isPowered() {
        return this.powered;
    }

    @Override
    public void onSpawn() {
        if (this.npc.jw() instanceof Creeper) {
            ((Creeper)this.npc.jw()).setPowered(this.powered);
        }
    }

    public void setPowered(boolean bl2) {
        this.powered = bl2;
        this.onSpawn();
    }

    static {
        $e$0 = nL.h("Fl7/g5ipjQ==", 612605356);
    }
}

