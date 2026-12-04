/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Pig
 *  org.bukkit.entity.Steerable
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Steerable;

@TraitName(value="saddle")
public class Saddle
extends Trait {
    @Persist(value="")
    private boolean saddle;
    private boolean steerable;
    private static boolean SUPPORT_STEERABLE;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;
    private static final /* synthetic */ String $e$4;

    public Saddle() {
        super($e$0);
    }

    @Override
    public void onSpawn() {
        if (lp.g($e$1, $e$2).contains(this.npc.jw().getType())) {
            this.steerable = true;
            this.updateSaddleState();
        } else {
            this.steerable = false;
        }
    }

    public boolean toggle() {
        boolean bl2 = this.saddle = !this.saddle;
        if (this.steerable) {
            this.updateSaddleState();
        }
        return this.saddle;
    }

    public String toString() {
        return $e$3 + this.saddle + $e$4;
    }

    private void updateSaddleState() {
        if (SUPPORT_STEERABLE) {
            try {
                ((Steerable)this.npc.jw()).setSaddle(this.saddle);
            }
            catch (Throwable throwable) {
                SUPPORT_STEERABLE = false;
                ((Pig)this.npc.jw()).setSaddle(this.saddle);
            }
        } else {
            ((Pig)this.npc.jw()).setSaddle(this.saddle);
        }
    }

    public boolean useSaddle() {
        return this.saddle;
    }

    static {
        $e$0 = nL.h("m3MhQipL", 1014343160);
        $e$1 = nL.h("zbpf", -1970950017);
        $e$2 = nL.h("F6rZ8UKqBw==", 1018233744);
        $e$3 = nL.h("99wV5Rn1Pg==", -1857113065);
        $e$4 = nL.h("Qw==", -2028362466);
        SUPPORT_STEERABLE = true;
    }
}

