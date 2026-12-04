/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;

@TraitName(value="gravity")
public class Gravity
extends Trait {
    @Persist(value="enabled")
    private boolean nogravity;
    private static final /* synthetic */ String $e$0;

    public Gravity() {
        super($e$0);
    }

    private void applyImmediately() {
        if (this.nogravity && this.npc.jw() != null) {
            this.npc.jw().setVelocity(this.npc.jw().getVelocity().setY(0));
            lc.setNoGravity(this.npc.jw(), this.nogravity);
        }
    }

    public boolean hasGravity() {
        return !this.nogravity;
    }

    @Override
    public void onSpawn() {
        this.applyImmediately();
    }

    @Override
    public void run() {
        if (!this.npc.nv()) {
            return;
        }
        EntityPoseTrait entityPoseTrait = this.npc.n(EntityPoseTrait.class);
        if (entityPoseTrait != null && entityPoseTrait.isMovementLocked()) {
            lc.setNoGravity(this.npc.jw(), true);
            return;
        }
        lc.setNoGravity(this.npc.jw(), this.nogravity);
    }

    public void setHasGravity(boolean bl2) {
        this.nogravity = !bl2;
    }

    public boolean toggle() {
        this.nogravity = !this.nogravity;
        this.applyImmediately();
        return this.nogravity;
    }

    static {
        $e$0 = nL.h("F1aIjPYehA==", 1536615131);
    }
}

