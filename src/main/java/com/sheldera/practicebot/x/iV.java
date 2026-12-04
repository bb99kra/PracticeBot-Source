/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.iW;
import com.sheldera.practicebot.x.iY;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iV {
    private volatile boolean bpi;
    private final iY bpj;
    public volatile iW bpk;

    public iV(iY iY2) {
        this.bpj = iY2;
    }

    public boolean ab(Player player) {
        return this.bpj.bpA.ab(player);
    }

    public void px() {
        this.bpi = true;
    }

    public float getBodyYaw() {
        return this.bpk.bodyYaw;
    }

    public float qz() {
        return this.bpk.bpE;
    }

    public float qA() {
        return this.bpk.pitch;
    }

    public iY qB() {
        return this.bpj;
    }

    public boolean isActive() {
        return !this.bpi && this.bpj.isActive();
    }

    public void qC() {
        if (this.bpk == null) {
            return;
        }
        this.bpk.qD();
    }

    public void k(Entity entity) {
        if (this.bpk == null) {
            this.bpk = new iW(entity);
        }
        this.bpj.a(this.bpk);
        if (!this.bpj.isActive()) {
            this.bpk = null;
        }
    }
}

