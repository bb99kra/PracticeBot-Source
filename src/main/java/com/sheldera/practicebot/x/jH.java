/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jH
extends jO {
    @Persist
    public int exp;
    private static final /* synthetic */ String bsQ;
    private static final /* synthetic */ String bsR;

    public jH() {
    }

    public jH(int n2) {
        this.exp = n2;
    }

    @Override
    public String qF() {
        return this.exp == 1 ? this.exp + bsQ : this.exp + bsR;
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        if (!(entity instanceof Player)) {
            return 0;
        }
        return ((Player)entity).getLevel() / this.exp;
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        int n3 = this.exp * n2;
        return jQ.a(() -> true, () -> player.setLevel(player.getLevel() + n3), () -> player.setLevel(player.getLevel() - n3));
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        Player player = (Player)entity;
        int n3 = this.exp * n2;
        return jQ.a(() -> player.getLevel() >= n3, () -> player.setLevel(player.getLevel() - n3), () -> player.setLevel(player.getLevel() + n3));
    }

    static {
        bsQ = nL.h("xKWMRDM8", -2069087917);
        bsR = nL.h("+DUphL7M2A==", 2033481197);
    }
}

