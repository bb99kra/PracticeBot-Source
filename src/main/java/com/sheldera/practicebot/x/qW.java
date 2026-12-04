/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.ud;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class qW {
    private final PracticeBotPlugin cMb;
    private final rl cMc;

    public qW(PracticeBotPlugin practiceBotPlugin) {
        this.cMb = practiceBotPlugin;
        this.cMc = new rl(practiceBotPlugin);
    }

    public void b(ud ud2, Player player, Player player2, nM nM2) {
        if (!this.cMb.Bf()) {
            return;
        }
        this.cMc.b(ud2, player, player2, nM2);
    }

    public void a(ud ud2, Player player, Player player2) {
        if (!this.cMb.Bf()) {
            return;
        }
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        this.cMc.a(ud2, player, player2, nM2 == null ? null : nM2.wQ());
    }

    public void b(ud ud2, Player player, Player player2) {
        if (!this.cMb.Bf()) {
            return;
        }
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        this.cMc.b(ud2, player, player2, nM2 == null ? null : nM2.wQ());
    }

    public void n0(Player player) {
        if (!this.cMb.Bf()) {
            return;
        }
        this.cMc.n0(player);
    }

    public void r(Player player, Player player2) {
        if (!this.cMb.Bf()) {
            return;
        }
        this.cMc.r(player, player2);
    }

    public float[] n1(Player player) {
        return this.cMc.n1(player);
    }

    public void o0(Player player) {
        this.cMc.o0(player);
    }

    public void o1(Player player) {
        this.cMc.o1(player);
    }

    public void ai(Location location) {
        if (!this.cMb.Bf()) {
            return;
        }
        this.cMc.ai(location);
    }

    public Location p0(Player player) {
        if (!this.cMb.Bf()) {
            return null;
        }
        return this.cMc.p0(player);
    }

    public Location c(Player player, UUID uUID) {
        if (!this.cMb.Bf()) {
            return null;
        }
        return this.cMc.c(player, uUID);
    }

    public boolean a(Location location, UUID uUID) {
        return this.cMb.Bf() && this.cMc.a(location, uUID);
    }

    public void HY() {
        this.cMc.HY();
    }

    public void r(Player player, nM nM2) {
        if (!this.cMb.Bf()) {
            return;
        }
        this.cMc.r(player, nM2);
    }

    public void s(Player player, nM nM2) {
        this.cMc.s(player, nM2);
    }

    public void al(UUID uUID) {
        this.cMc.al(uUID);
    }

    public void am(UUID uUID) {
        this.cMc.am(uUID);
    }
}

