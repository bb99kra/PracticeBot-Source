/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.iU;
import com.sheldera.practicebot.x.lc;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iW
extends iU {
    private volatile float bpl;
    private volatile float bpm;
    private volatile float bpn;

    public iW(Entity entity) {
        super(entity);
    }

    @Override
    public void j(Function<Player, Boolean> function) {
        if (Math.abs(this.bpl - this.bodyYaw) + Math.abs(this.bpm - this.bpE) + Math.abs(this.pitch - this.bpn) > 1.0f) {
            lc.a(this.entity, Float.valueOf(this.bodyYaw), Float.valueOf(this.pitch), Float.valueOf(this.bpE), function);
        }
    }

    public void qD() {
        this.bpl = this.bodyYaw;
        this.bpm = this.bpE;
        this.bpn = this.pitch;
    }
}

