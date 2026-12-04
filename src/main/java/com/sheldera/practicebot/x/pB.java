/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.oE;
import com.sheldera.practicebot.x.pR;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class pB {
    private final PracticeBotPlugin cEF;
    private final oE cEG;

    public pB(PracticeBotPlugin practiceBotPlugin) {
        this.cEF = practiceBotPlugin;
        pR pR2 = new pR(practiceBotPlugin);
        this.cEG = new oE(practiceBotPlugin, pR2);
    }

    public void h(Player player, nM nM2) {
        if (player == null || nM2 == null) {
            return;
        }
        this.cEF.BE().Cn().d(player, nM2);
    }

    public void i(Player player, nM nM2) {
        if (player == null) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 != null) {
            this.cEG.c(ud2.mY(), player);
        }
    }

    public void i(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null) {
            return;
        }
        this.cEG.g(ud2, player);
    }

    public void cw(int n2) {
        this.cEG.cw(n2);
    }

    public void b(ud ud2, Player player, UUID uUID, Location location, long l2) {
        this.cEG.b(ud2, player, uUID, location, l2);
    }

    public void shutdown() {
        this.cEG.Dh();
    }

    public void c(ud ud2, Player player, Player player2, nM nM2, long l2) {
        this.cEG.b(ud2, player, player2, nM2, l2);
    }
}

