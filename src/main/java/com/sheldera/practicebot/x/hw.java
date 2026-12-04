/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.practicebot.x.hC;
import com.sheldera.practicebot.x.hu;
import com.sheldera.practicebot.x.hx;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.util.Vector;

class hw
implements hx {
    private PathStrategy biG;
    private final hx biH;
    final /* synthetic */ hu biI;
    private static final /* synthetic */ String biJ;

    public hw(hu hu2, hx hx2) {
        this.biI = hu2;
        this.biH = hx2;
    }

    @Override
    public Location getCurrentDestination() {
        return this.biG == null ? null : this.biG.getCurrentDestination();
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.biG != null ? this.biG.getPath() : this.biH.getPath();
    }

    @Override
    public void setPath() {
        Location location = this.biI.bix.iY().apply(this.biI.biy);
        if (location == null) {
            throw new IllegalStateException(biJ);
        }
        if (this.biI.bix.jj() > 0.0f && this.biI.biw.nr().distance(location) <= (double)this.biI.bix.jj()) {
            this.biG = new hC(this.biI.biw, this.biI.biy, this.biI.bix);
            return;
        }
        this.biG = null;
        this.biH.setPath();
    }

    @Override
    public void stop() {
        if (this.biG != null) {
            this.biG.stop();
        }
        this.biH.stop();
    }

    @Override
    public void update() {
        if (this.biG != null) {
            this.biG.update();
        } else {
            this.biH.update();
        }
    }

    static {
        biJ = nL.h("6zM1kKSTESLO8iRJx0emeQTSCrR82Qk103emOJY=", 1824196800);
    }
}

