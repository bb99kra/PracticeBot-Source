/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Bat
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;

@TraitName(value="battrait")
public class BatTrait
extends Trait {
    @Persist
    private boolean awake;
    private static final /* synthetic */ String $e$0;

    public BatTrait() {
        super($e$0);
    }

    public boolean isAwake() {
        return this.awake;
    }

    @Override
    public void run() {
        Entity entity = this.npc.getCosmeticEntity();
        if (!(entity instanceof Bat)) {
            return;
        }
        ((Bat)entity).setAwake(this.awake);
    }

    public void setAwake(boolean bl2) {
        this.awake = bl2;
    }

    static {
        $e$0 = nL.h("s65PYRM2LVc=", 1182584519);
    }
}

