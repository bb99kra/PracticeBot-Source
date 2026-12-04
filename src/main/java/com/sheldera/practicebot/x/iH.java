/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.practicebot.x.iI;
import com.sheldera.practicebot.x.iM;
import com.sheldera.practicebot.x.iN;
import org.joml.Vector3d;

public class iH {
    public double boE;
    public double boF;
    public boolean boG;
    public iI boH;
    public String text;
    public int ticks;
    final /* synthetic */ HologramTrait boI;

    public iH(HologramTrait hologramTrait, String string, boolean bl2, int n2, iI iI2) {
        this.boI = hologramTrait;
        if (HologramTrait.ITEM_MATCHER.matcher(string).find()) {
            this.boE = 0.21;
            this.boF = 0.07;
            iI2 = new iM();
        }
        this.boG = bl2;
        this.ticks = n2;
        this.boH = iI2;
        if (this.boH instanceof iN) {
            iN iN2 = (iN)this.boH;
            iN2.setViewRange(hologramTrait.viewRange);
            iN2.d(hologramTrait.registry);
        }
        this.setText(string);
    }

    public iH(HologramTrait hologramTrait, String string, iI iI2) {
        this(hologramTrait, string, false, -1, iI2);
    }

    public void qs() {
        this.boH.mV();
    }

    public void a(Vector3d vector3d) {
        this.boH.b(HologramTrait.access$000(this.boI), vector3d);
    }

    public void setText(String string) {
        String string2 = this.text = string == null ? "" : string;
        if (HologramTrait.ITEM_MATCHER.matcher(this.text).find() && !(this.boH instanceof iM)) {
            this.boH.mV();
            this.boE = 0.21;
            this.boF = 0.07;
            this.boH = new iM();
        }
        this.boH.k(HologramTrait.access$100(this.boI), string);
    }
}

