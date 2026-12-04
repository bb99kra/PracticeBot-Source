/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Wither
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Wither;

@TraitName(value="withertrait")
public class WitherTrait
extends Trait {
    @Persist(value="arrowshield")
    private Boolean arrowShield;
    @Persist(value="charged")
    private Boolean invulnerable;
    @Persist(value="invulnerableticks")
    private Integer invulnerableTicks;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;

    public WitherTrait() {
        super($e$0);
    }

    public Boolean blocksArrows() {
        return this.arrowShield;
    }

    public Integer getInvulnerableTicks() {
        return this.invulnerableTicks;
    }

    public boolean isInvulnerable() {
        if (this.invulnerable != null) {
            return this.invulnerable;
        }
        if (this.invulnerableTicks != null) {
            return this.invulnerableTicks > 0;
        }
        return this.npc.nt();
    }

    @Override
    public void run() {
        if (!(this.npc.getCosmeticEntity() instanceof Wither)) {
            return;
        }
        Wither wither = (Wither)this.npc.getCosmeticEntity();
        if (this.invulnerable != null) {
            lc.a(wither, this.invulnerable != false ? 20 : 0);
        } else if (this.invulnerableTicks != null) {
            lc.a(wither, this.invulnerableTicks);
        } else {
            lc.a(wither, this.npc.nt() ? 20 : 0);
        }
        if (this.arrowShield != null) {
            this.npc.mU().a($e$1, this.arrowShield);
        } else {
            this.npc.mU().n0($e$1);
        }
    }

    public void setBlocksArrows(boolean bl2) {
        this.arrowShield = bl2;
    }

    public void setInvulnerable(boolean bl2) {
        this.invulnerable = bl2;
    }

    public void setInvulnerableTicks(int n2) {
        this.invulnerableTicks = n2;
    }

    static {
        $e$0 = nL.h("Sh8/vwwQx8FLw/M=", -1228880054);
        $e$1 = nL.h("huebrCeIqAcah3frU0rCyDImuA==", -1867100373);
    }
}

