/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.practicebot.x.gh;
import com.sheldera.practicebot.x.jO;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.ja;
import com.sheldera.practicebot.x.jj;
import com.sheldera.practicebot.x.kZ;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jR
extends jO {
    @Persist
    public String shopName;
    private static final /* synthetic */ String btG;
    private static final /* synthetic */ String btH;

    public jR() {
    }

    public jR(String string) {
        this.shopName = string;
    }

    @Override
    public String qF() {
        ja ja2 = ((gh)NexusCoreAPI.im()).pd().getShop(this.shopName);
        if (ja2 == null) {
            return btG;
        }
        return btH + ja2.jx();
    }

    @Override
    public int a(Entity entity, kZ kZ2) {
        return -1;
    }

    @Override
    public jQ a(jj jj2, Entity entity, kZ kZ2, int n2) {
        return this.b(null, entity, kZ2, n2);
    }

    @Override
    public jQ b(jj jj2, Entity entity, kZ kZ2, int n2) {
        if (!(entity instanceof Player)) {
            return jQ.rz();
        }
        ja ja2 = ((gh)NexusCoreAPI.im()).pd().getShop(this.shopName);
        Player player = (Player)entity;
        return jQ.a(() -> ja2.ac(player), () -> {
            player.closeInventory();
            NexusCoreAPI.in().a((Entity)player, () -> ja2.display(player), 2L);
        }, () -> {});
    }

    static {
        btG = nL.h("9IExGX5svhOsAtTs1o1KwcLM/T8DhDpCsOg9", -1525053522);
        btH = nL.h("m7vrG+U=", 1062520981);
    }
}

