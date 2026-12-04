/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Doubles
 *  team.unnamed.mocha.runtime.value.Value
 */
package com.sheldera.practicebot.x;

import com.google.common.primitives.Doubles;
import com.sheldera.practicebot.x.nL;
import team.unnamed.mocha.runtime.value.Value;

class hL
implements Value {
    private Double bkF;
    private final String bkG;
    private static final /* synthetic */ String bkH;

    hL(String string) {
        this.bkG = string;
    }

    public boolean pY() {
        try {
            return Double.parseDouble(this.bkG) != 0.0;
        }
        catch (NumberFormatException numberFormatException) {
            return bkH.equalsIgnoreCase(this.bkG.trim()) || !this.bkG.isEmpty();
        }
    }

    public double pZ() {
        if (this.bkF == null) {
            this.bkF = Doubles.tryParse((String)this.bkG.trim());
        }
        return this.bkF;
    }

    public String qa() {
        return this.bkG;
    }

    static {
        bkH = nL.h("m4YlfQ==", 337594330);
    }
}

