/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.hQ;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class hS {
    private final hZ bmc;
    private boolean bmd;
    private hQ bme;
    private static final /* synthetic */ String bmf;

    public hS(hZ hZ2) {
        Objects.requireNonNull(hZ2);
        this.bmc = hZ2;
        this.bme = hQ.c(hZ2);
    }

    public hQ ql() {
        return this.bme;
    }

    public void ah(boolean bl2) {
        this.bme = hQ.a(this.bmc, bl2);
        this.bme.b(this.bmc);
    }

    public void v(Player player) {
        Objects.requireNonNull(player);
        if (this.bmd || player.hasMetadata(bmf)) {
            return;
        }
        this.bme.a(this.bmc);
        if (this.bmc.getBukkitEntity() instanceof Player && lc.sendTabListAdd(player, (Player)this.bmc.getBukkitEntity()) && this.bmc.getNPC().nx()) {
            NexusCoreAPI.in().a((Entity)player, () -> lc.a(player, (Player)this.bmc.getBukkitEntity()), (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
        }
    }

    static {
        bmf = nL.h("ccs/", -1777712428);
    }
}

