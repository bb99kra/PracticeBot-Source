/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pD;
import com.sheldera.practicebot.x.pE;
import com.sheldera.practicebot.x.pF;
import com.sheldera.practicebot.x.pG;
import com.sheldera.practicebot.x.pH;
import com.sheldera.practicebot.x.pJ;
import com.sheldera.practicebot.x.pK;
import com.sheldera.practicebot.x.pO;
import java.util.Objects;

public final class pC {
    private pC() {
    }

    public static pE a(pK pK2, pG pG2) {
        Objects.requireNonNull(pG2, "frame");
        if (pK2 == null) {
            if (pG2.Fv()) {
                return new pE(pF.HOLD, null, pD.SURVIVAL_OVERRIDE, pJ.DISENGAGE_HEAL);
            }
            if (pG2.Fu() == null) {
                return new pE(pF.HOLD, null, pD.NONE, pJ.NONE);
            }
            return new pE(pF.START, pG2.Fu(), pD.NONE, pJ.NONE);
        }
        if (pG2.Fv()) {
            return new pE(pF.YIELD_SURVIVAL, pK2.EC(), pD.SURVIVAL_OVERRIDE, pC.a(pK2, true));
        }
        if (pG2.FA()) {
            return new pE(pF.COMPLETE, pK2.EC(), pD.NONE, pJ.NONE);
        }
        pD pD2 = pC.b(pK2, pG2);
        if (pD2 != pD.NONE) {
            if (!pK2.FJ()) {
                return new pE(pF.CANCEL, null, pD2, pJ.NONE);
            }
            return new pE(pF.RECOVER, pK2.EC(), pD2, pC.a(pK2, false));
        }
        return new pE(pF.CONTINUE, pK2.EC(), pD.NONE, pJ.NONE);
    }

    public static long t(long l2, long l3) {
        if (l2 < 0L || l3 < 1L) {
            throw new IllegalArgumentException("invalid sequence duration");
        }
        return l2 > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l2 + l3;
    }

    private static pD b(pK pK2, pG pG2) {
        if (pG2.FB() > pK2.FM()) {
            return pD.DEADLINE_EXPIRED;
        }
        if (pG2.Fz()) {
            return pD.TECHNICAL_FAILURE;
        }
        if (!pG2.Fx()) {
            return pD.RESOURCE_INVALIDATED;
        }
        if (!pG2.Fy()) {
            return pD.TERRAIN_INVALIDATED;
        }
        if (!pG2.Fw()) {
            return pD.TARGET_WINDOW_LOST;
        }
        return pD.NONE;
    }

    private static pJ a(pK pK2, boolean bl2) {
        pH pH2 = pK2.FN();
        if (pH2.FF()) {
            return pJ.EVADE_OWN_CART;
        }
        if (pH2.FG()) {
            return pJ.STABILIZE_PEARL_LANDING;
        }
        if (pK2.EC() == pO.XBOW && pH2.FI()) {
            return pJ.RELOAD_XBOW;
        }
        if (bl2) {
            return pJ.DISENGAGE_HEAL;
        }
        return pJ.REACQUIRE_SPACING;
    }
}

